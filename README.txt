== App Java + Firebase CRUD ==

REQUISITOS
----------
- Java 11+
- Maven 3.6+
- Proyecto Firebase con Firestore habilitado
- serviceAccountKey.json descargado desde Firebase Console

CONFIGURAR CREDENCIAL (obligatorio antes de ejecutar)
------------------------------------------------------
Windows PowerShell:
  $env:GOOGLE_APPLICATION_CREDENTIALS = "C:\ruta\completa\a\serviceAccountKey.json"

Windows CMD:
  set GOOGLE_APPLICATION_CREDENTIALS=C:\ruta\completa\a\serviceAccountKey.json

COMPILAR
--------
  mvn clean package

EJECUTAR
--------
  java -cp "target/proyecto-firebase.jar;target/lib/*" com.proyecto.Main

CSV DE PRUEBA
-------------
  src/main/resources/datos.csv
  Columnas: nombre,apellido,email,telefono,ciudad
  La primera fila es el encabezado (se omite).

ESTRUCTURA .ZIP DE ENTREGA
---------------------------
  src/
  pom.xml
  datos.csv
  README.txt
  NO incluir: serviceAccountKey.json, carpeta target/
