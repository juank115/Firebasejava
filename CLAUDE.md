# proyecto-firebase

App Java + Firebase con CRUD sobre Firestore. Carga datos desde CSV. Frontend web Apple-style.

## Estructura

```
proyecto-firebase/
├── src/main/java/com/proyecto/
│   ├── Main.java            ← menú consola (opciones 1-6)
│   ├── CSVReader.java       ← parseo + validación de CSV con OpenCSV
│   ├── FirebaseService.java ← init Firebase Admin SDK + CRUD Firestore
│   └── Registro.java        ← POJO (nombre, apellido, email, telefono, ciudad)
├── src/main/resources/
│   └── datos.csv            ← CSV de prueba (5 registros)
├── web/
│   └── index.html           ← frontend web con Firebase JS SDK
├── serviceAccountKey.json   ← NO subir al repo (está en .gitignore)
├── run.ps1                  ← script de ejecución con encoding correcto
├── pom.xml                  ← Maven: Java 17, firebase-admin 9.2.0, opencsv 5.9
└── CLAUDE.md
```

## Compilar y ejecutar

```powershell
# Compilar
$env:PATH = "$env:USERPROFILE\apache-maven-3.9.6\bin;" + $env:PATH
mvn clean package

# Ejecutar backend (consola)
set GOOGLE_APPLICATION_CREDENTIALS=C:\ruta\a\serviceAccountKey.json
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "target/proyecto-firebase.jar;target/lib/*" com.proyecto.Main

# O usar el script
.\run.ps1
```

## Frontend web

```powershell
cd web
python -m http.server 8080
# Abrir http://localhost:8080
```

Firebase config en `web/index.html` — proyecto `proyectocloud-u2`.

## Credenciales

- Backend Java: `serviceAccountKey.json` → cargado desde `GOOGLE_APPLICATION_CREDENTIALS`
- Frontend web: config pública en `web/index.html` (apiKey, appId, etc.)
- Colección Firestore: `registros`

## Seguridad

- `serviceAccountKey.json` en `.gitignore` — nunca subir
- Validación de entrada en `CSVReader.java` y `Main.java`
- Firestore Rules: `allow read, write: if request.auth != null`
- Frontend usa Firebase Anonymous Auth
