# 🛠️ Guía de instalación y prueba de entorno
## Máster en Ingeniería de Datos — EOI

Este repositorio contiene un mini proyecto de prueba para verificar que tu entorno está correctamente configurado **antes de la sesión práctica del jueves 25**.

El pipeline es sencillo: simula temperaturas de ciudades españolas y lanza alertas cuando Madrid supera los 38°C. Si ves las alertas en pantalla, todo está funcionando correctamente.

---

## Requisitos

| Herramienta | Versión mínima | Para qué se usa |
|---|---|---|
| Java JDK | **17** (no 21, no 26) | Ejecutar Spark |
| Maven | 3.8+ | Compilar y ejecutar el proyecto |
| Docker Desktop | cualquiera | Levantar Kafka en local |
| IntelliJ IDEA | 2023+ | Editar el código en la práctica |
| Plugin Scala | 2023+ | Soporte Scala en IntelliJ |

---

# 🍎 Instalación en macOS

## 1. Instalar Homebrew (si no lo tienes)

Abre Terminal (`Cmd + Espacio` → "Terminal") y ejecuta:

```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

Verifica:
```bash
brew --version
# Homebrew 4.x.x
```

---

## 2. Instalar Java 17

```bash
brew install openjdk@17
```

Añadir Java 17 al PATH (para que Maven lo use siempre):
```bash
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc
echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
```

Verificar:
```bash
java -version
# openjdk version "17.x.x"

mvn -version
# Java version: 17.x.x  ← debe ser 17, no otra cosa
```

> ⚠️ **Importante:** Si tienes varias versiones de Java instaladas (por ejemplo Java 21 o Java 26), Maven puede coger la incorrecta. El comando `mvn -version` debe mostrar Java 17. Si no es así, repite el paso de `export JAVA_HOME`.

---

## 3. Instalar Maven

```bash
brew install maven
```

Verificar:
```bash
mvn -version
# Apache Maven 3.x.x
```

---

## 4. Instalar Docker Desktop

1. Descarga Docker Desktop desde **https://www.docker.com/products/docker-desktop**
2. Arrastra la aplicación a `/Applications`
3. Ábrela y acepta los permisos
4. Verifica que el icono de la ballena aparece en la barra superior

```bash
docker --version
# Docker version 24.x.x
docker-compose --version
# Docker Compose version 2.x.x
```

---

## 5. Instalar IntelliJ IDEA

1. Descarga la **Community Edition** (gratuita) desde **https://www.jetbrains.com/idea/download**
2. Instala la aplicación
3. Al abrirlo por primera vez: `Plugins` → buscar **"Scala"** → Install → Restart

---

## 6. Clonar el repositorio y verificar el proyecto

```bash
git clone https://github.com/<tu-usuario>/spark-setup-test.git
cd spark-setup-test
```

Abrir en IntelliJ:
- `File → Open` → selecciona la carpeta `spark-setup-test`
- IntelliJ detecta el `pom.xml` automáticamente
- Acepta la opción **"Open as Maven Project"**
- Espera a que descargue las dependencias (**3-5 minutos** la primera vez)

---

## 7. Prueba de ejecución en macOS

Sigue los pasos del apartado **"Prueba de ejecución"** al final de este documento.

---

---

# 🪟 Instalación en Windows

> Todos los comandos de esta sección se ejecutan en **PowerShell** (no CMD).
> Ábrelo con: `Windows + X` → **Windows PowerShell** (o Terminal si tienes Windows 11)

---

## 1. Instalar Winget (si no lo tienes)

En Windows 10/11 moderno ya viene instalado. Verifica:
```powershell
winget --version
```

Si no está disponible, descárgalo desde **https://aka.ms/getwinget**

---

## 2. Instalar Java 17

```powershell
winget install Microsoft.OpenJDK.17
```

Verifica (cierra y vuelve a abrir PowerShell):
```powershell
java -version
# openjdk version "17.x.x"
```

Configurar JAVA_HOME manualmente (necesario para Maven):

1. Busca **"Variables de entorno"** en el menú Inicio
2. Haz clic en **"Editar las variables de entorno del sistema"**
3. Haz clic en **"Variables de entorno..."**
4. En **"Variables del sistema"** → **"Nueva"**:
   - Nombre: `JAVA_HOME`
   - Valor: `C:\Program Files\Microsoft\jdk-17.x.x.x-hotspot`
   - *(ajusta la versión exacta según lo que se instaló)*
5. En la variable `Path` → **"Editar"** → **"Nuevo"** → `%JAVA_HOME%\bin`
6. Acepta todo y cierra
7. Abre una **nueva** ventana de PowerShell y verifica:

```powershell
java -version
# openjdk version "17.x.x"
echo $env:JAVA_HOME
# C:\Program Files\Microsoft\jdk-17.x.x.x-hotspot
```

---

## 3. Instalar Maven

1. Descarga Maven desde **https://maven.apache.org/download.cgi**
   → elige `apache-maven-3.x.x-bin.zip`
2. Descomprime en `C:\maven` (crea la carpeta si no existe)
3. Añade Maven al PATH:
   - Variables de entorno → Variables del sistema → `Path` → Editar → Nuevo
   - Añade: `C:\maven\apache-maven-3.x.x\bin`
4. Abre una **nueva** ventana de PowerShell y verifica:

```powershell
mvn -version
# Apache Maven 3.x.x
# Java version: 17.x.x  ← debe ser 17
```

---

## 4. Instalar Docker Desktop en Windows

> Docker en Windows requiere **WSL2** (Windows Subsystem for Linux 2).

### 4a. Activar WSL2

En PowerShell **como Administrador** (`Windows + X` → PowerShell como administrador):

```powershell
wsl --install
```

Reinicia el ordenador cuando lo pida.

Verifica:
```powershell
wsl --version
# WSL version: 2.x.x
```

### 4b. Instalar Docker Desktop

1. Descarga desde **https://www.docker.com/products/docker-desktop**
2. Ejecuta el instalador
3. En la pantalla de opciones: asegúrate de que **"Use WSL2 instead of Hyper-V"** está marcado
4. Instala y reinicia
5. Abre Docker Desktop → acepta los términos

Verifica en PowerShell:
```powershell
docker --version
docker-compose --version
```

> ⚠️ **Si Docker no arranca:** asegúrate de que la virtualización está activada en la BIOS. La mayoría de portátiles modernos la tienen activada por defecto.

---

## 5. Instalar Winutils (obligatorio en Windows para Spark)

Spark necesita Winutils para funcionar en Windows. Sin esto, el pipeline falla al arrancar.

1. Descarga `winutils.exe` de **https://github.com/cdarlint/winutils**
   → carpeta `hadoop-3.3.5/bin/winutils.exe`
2. Crea la carpeta `C:\hadoop\bin`
3. Copia `winutils.exe` dentro de `C:\hadoop\bin`
4. Añade las variables de entorno:
   - `HADOOP_HOME` = `C:\hadoop`
   - Añade `%HADOOP_HOME%\bin` al `Path`
5. Verifica en una nueva PowerShell:

```powershell
echo $env:HADOOP_HOME
# C:\hadoop
ls C:\hadoop\bin
# winutils.exe
```

---

## 6. Instalar IntelliJ IDEA

1. Descarga la **Community Edition** desde **https://www.jetbrains.com/idea/download**
2. Ejecuta el instalador
3. Marca la casilla **"Add to PATH"** durante la instalación
4. Al abrir IntelliJ: `Plugins` → buscar **"Scala"** → Install → Restart IDE

---

## 7. Clonar el repositorio

En PowerShell:
```powershell
git clone https://github.com/<tu-usuario>/spark-setup-test.git
cd spark-setup-test
```

> Si no tienes Git: `winget install Git.Git`

Abrir en IntelliJ:
- `File → Open` → selecciona la carpeta `spark-setup-test`
- Acepta **"Open as Maven Project"**
- Espera a que descargue las dependencias (**3-5 minutos**)

---

---

# ✅ Prueba de ejecución (macOS y Windows)

Una vez completada la instalación en tu sistema, sigue estos pasos para verificar que todo funciona.

---

## Paso 1 — Levantar Kafka

**macOS / Linux:**
```bash
cd docker/
docker-compose up -d
```

**Windows (PowerShell):**
```powershell
cd docker
docker-compose up -d
```

Espera ~30 segundos. Verifica que los tres contenedores están en marcha:
```bash
docker-compose ps
```

Deberías ver tres líneas con estado `Up` o `healthy`:
```
zookeeper   ... Up
kafka       ... Up
kafka-ui    ... Up
```

Abre en el navegador: **http://localhost:8080**
Deberías ver la Kafka UI. Si la ves, Kafka está funcionando ✅

---

## Paso 2 — Compilar el proyecto
Desde el directorio spark-setup-test:

**macOS:**
```bash
mvn compile
```

**Windows:**
```powershell
mvn compile
```

La primera vez tarda 3-5 minutos descargando dependencias. Busca al final:
```
[INFO] BUILD SUCCESS
```

Si ves `BUILD FAILURE`, revisa el apartado de troubleshooting al final.

---

## Paso 3 — Arrancar el productor

Abre una **nueva terminal / PowerShell** y ejecuta:

**macOS:**
```bash
mvn exec:exec -Dexec.mainClass="producer.TemperatureProducer"
```

**Windows:**
```powershell
mvn exec:exec "-Dexec.mainClass=producer.TemperatureProducer"
```

Deberías ver mensajes cada medio segundo:
```
[msg 1] Madrid: normal
[msg 2] Madrid: normal
...
🌡️  OLA DE CALOR — Madrid superando 38°C...
[msg 61] Madrid: 41°C 🔥
```

Deja esta terminal abierta y continúa al paso siguiente.

---

## Paso 4 — Arrancar el pipeline

Abre **otra terminal / PowerShell** nueva y ejecuta:

**macOS:**
```bash
mvn exec:exec -Dexec.mainClass="streaming.TemperaturePipeline"
```

**Windows:**
```powershell
mvn exec:exec "-Dexec.mainClass=streaming.TemperaturePipeline"
```

Los primeros 30 segundos verás:
```
[Batch 1] Sin alertas — temperaturas normales ✅
[Batch 2] Sin alertas — temperaturas normales ✅
```

A partir del segundo 30, cuando el productor active la ola de calor:
```
🚨 [Batch 7] ALERTA DE TEMPERATURA:
   🌡️  Madrid → 41°C  ← SUPERA EL UMBRAL DE 38°C
   🌡️  Madrid → 39°C  ← SUPERA EL UMBRAL DE 38°C
```

**Si ves estas alertas → tu entorno está correctamente configurado ✅**

Para parar ambos procesos: `Ctrl + C` en cada terminal.

---

## Paso 5 — Parar Kafka

```bash
cd docker/
docker-compose down
```

---

# 🔧 Troubleshooting

## Error: `java.lang.Error: Enabling a Security Manager is not supported`

**Causa:** Maven está usando Java 21 o Java 26 en lugar de Java 17.

**macOS:**
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
mvn -version   # debe mostrar Java 17
```

Para que sea permanente:
```bash
echo 'export JAVA_HOME=$(/usr/libexec/java_home -v 17)' >> ~/.zshrc
source ~/.zshrc
```

**Windows:** Revisa que `JAVA_HOME` apunta a la carpeta de Java 17 (no 21, no 26).

---

## Error: `Connection refused localhost:9092`

**Causa:** Kafka no está corriendo.

```bash
cd docker/
docker-compose up -d
# Espera 30 segundos
docker-compose ps   # verificar que kafka está "healthy"
```

---

## Error: `ClassNotFoundException: streaming.TemperaturePipeline`

**Causa:** El proyecto no está compilado.

```bash
mvn compile exec:exec -Dexec.mainClass="streaming.TemperaturePipeline"
```

Siempre incluye `compile` antes de `exec:exec`.

---

## Error en Windows: `Could not find or load main class`

**Causa:** Las comillas en Windows PowerShell.

Usa comillas dobles externas:
```powershell
mvn exec:exec "-Dexec.mainClass=streaming.TemperaturePipeline"
```

---

## Error en Windows: `NullPointerException` al arrancar Spark

**Causa:** Winutils no está instalado o `HADOOP_HOME` no está configurado.

Verifica:
```powershell
echo $env:HADOOP_HOME        # debe mostrar C:\hadoop
ls C:\hadoop\bin\winutils.exe  # debe existir
```

Si no existe, vuelve al Paso 5 de la instalación en Windows.

---

## Docker no arranca en Windows

**Causa más común:** WSL2 no está activado o la virtualización está desactivada en BIOS.

1. Comprueba WSL2: `wsl --status`
2. Si no está instalado: `wsl --install` (requiere reinicio)
3. Si WSL2 está instalado pero Docker no arranca, revisa en la BIOS que la virtualización (VT-x / AMD-V) esté activada

---

## IntelliJ no reconoce el código Scala

**Causa:** El plugin de Scala no está instalado.

`File → Settings (o Preferences en Mac) → Plugins → buscar "Scala" → Install → Restart IDE`

---

## Maven tarda mucho la primera vez

Es normal. La primera vez descarga ~500MB de dependencias (Spark, Kafka, Scala...). Con buena conexión tarda 3-5 minutos. Las siguientes compilaciones son instantáneas.

---

# 📋 Checklist final

Antes de la sesión práctica, comprueba que tienes todo listo:

```
□ java -version  → muestra "17.x.x"
□ mvn -version   → muestra "Java version: 17.x.x"
□ docker --version → funciona
□ http://localhost:8080 → muestra Kafka UI (con docker-compose up -d)
□ mvn compile    → BUILD SUCCESS
□ El productor muestra mensajes en consola
□ El pipeline muestra alertas de temperatura al cabo de 30s
□ IntelliJ abre el proyecto sin errores de compilación
```

Si todos los puntos están marcados, estás listo para la práctica. 🎉

---

## ¿Problemas?

Escribe a tu profesor antes de la sesión con:
1. Tu sistema operativo y versión
2. El comando exacto que ejecutaste
3. El error completo que aparece en pantalla
