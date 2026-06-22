package streaming

import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._
import org.apache.spark.sql.streaming.{OutputMode, Trigger}
import org.apache.spark.sql.types._

import java.util.concurrent.TimeUnit

/**
 * Pipeline de alertas de temperatura — ultra simple.
 * Lee temperaturas de Kafka y muestra alertas cuando
 * alguna ciudad supera los 38°C.
 *
 * Ejecutar:
 *   mvn compile exec:exec -Dexec.mainClass="streaming.TemperaturePipeline"
 */
object TemperaturePipeline extends App {

  val spark = SparkSession.builder()
    .appName("TemperaturePipeline")
    .master("local[*]")
    .config("spark.sql.shuffle.partitions", "4")
    .getOrCreate()

  spark.sparkContext.setLogLevel("WARN")
  import spark.implicits._

  println(
    """
      |╔══════════════════════════════════════════════╗
      |║   SPARK SETUP TEST — TEMPERATURE PIPELINE   ║
      |║   Alertas cuando temp > 38°C               ║
      |╚══════════════════════════════════════════════╝
      |""".stripMargin)

  // Schema del mensaje JSON
  val schema = StructType(Seq(
    StructField("city",      StringType,  nullable = false),
    StructField("tempC",     IntegerType, nullable = false),
    StructField("timestamp", LongType,    nullable = false)
  ))

  // Leer desde Kafka
  val rawStream = spark.readStream
    .format("kafka")
    .option("kafka.bootstrap.servers", "localhost:9092")
    .option("subscribe",               "temperatures")
    .option("startingOffsets",         "latest")
    .option("failOnDataLoss",          "false")
    .load()

  // Parsear JSON
  val temperatures = rawStream
    .selectExpr("CAST(value AS STRING) as json_str")
    .select(from_json($"json_str", schema).as("t"))
    .select("t.*")
    .withColumn("eventTime", (col("timestamp") / 1000).cast(TimestampType))

  // Filtrar alertas: ciudades con temperatura > 38°C
  val alerts = temperatures
    .filter(col("tempC") > 38)

  // Mostrar en consola
  val query = alerts.writeStream
    .outputMode(OutputMode.Append())
    .trigger(Trigger.ProcessingTime(5, TimeUnit.SECONDS))
    .foreachBatch { (batchDF: org.apache.spark.sql.DataFrame, batchId: Long) =>
      if (!batchDF.isEmpty) {
        println(s"\n🚨 [Batch $batchId] ALERTA DE TEMPERATURA:")
        batchDF.collect().foreach { row =>
          val city = row.getAs[String]("city")
          val temp = row.getAs[Int]("tempC")
          println(s"   🌡️  $city → ${temp}°C  ← SUPERA EL UMBRAL DE 38°C")
        }
      } else {
        println(s"[Batch $batchId] Sin alertas — temperaturas normales ✅")
      }
    }
    .start()

  query.awaitTermination()
}
