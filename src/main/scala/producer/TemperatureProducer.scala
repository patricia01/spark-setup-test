package producer

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.scala.DefaultScalaModule
import org.apache.kafka.clients.producer.{KafkaProducer, ProducerRecord}

import java.time.Instant
import java.util.Properties
import scala.util.Random

/**
 * Productor de temperaturas por ciudad.
 * Genera lecturas cada 500ms. A los 30s sube la temperatura
 * de Madrid a valores de alerta (> 38°C).
 *
 * Ejecutar:
 *   mvn exec:exec -Dexec.mainClass="producer.TemperatureProducer"
 */
object TemperatureProducer extends App {

  val TOPIC = "temperatures"

  val mapper = new ObjectMapper()
  mapper.registerModule(DefaultScalaModule)

  val props = new Properties()
  props.put("bootstrap.servers", "localhost:9092")
  props.put("key.serializer",   "org.apache.kafka.common.serialization.StringSerializer")
  props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")

  val producer = new KafkaProducer[String, String](props)
  val rnd      = new Random()

  val cities = Seq("Madrid", "Barcelona", "Valencia", "Sevilla", "Bilbao")

  var msgCount  = 0
  var heatWave  = false

  println(
    """
      |╔══════════════════════════════════════════════╗
      |║   SPARK SETUP TEST — TEMPERATURE PRODUCER   ║
      |║   t+30s → OLA DE CALOR en Madrid            ║
      |║   Ctrl+C para detener                       ║
      |╚══════════════════════════════════════════════╝
      |""".stripMargin)

  sys.addShutdownHook { producer.close() }

  while (true) {
    msgCount += 1

    if (msgCount == 60 && !heatWave) {
      heatWave = true
      println("\n🌡️  OLA DE CALOR — Madrid superando 38°C...\n")
    }

    cities.foreach { city =>
      val temp = city match {
        case "Madrid" if heatWave => 38 + rnd.nextInt(6)   // 38-43°C
        case "Sevilla"            => 30 + rnd.nextInt(10)  // siempre caliente
        case _                    => 18 + rnd.nextInt(15)  // normal
      }

      val msg = Map(
        "city"      -> city,
        "tempC"     -> temp,
        "timestamp" -> Instant.now().toEpochMilli
      )

      val json   = mapper.writeValueAsString(msg)
      val record = new ProducerRecord[String, String](TOPIC, city, json)
      producer.send(record)
    }

    val madridTemp = if (heatWave) s"Madrid: ${38 + rnd.nextInt(6)}°C 🔥" else "Madrid: normal"
    println(s"[msg $msgCount] $madridTemp")

    Thread.sleep(500)
  }
}
