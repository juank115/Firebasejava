# 🔥 Firebase Java CRUD

<p align="center">
  <img src="https://img.shields.io/badge/Java-24-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
  <img src="https://img.shields.io/badge/Firebase-FFCA28?style=for-the-badge&logo=firebase&logoColor=black"/>
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white"/>
  <img src="https://img.shields.io/badge/Firestore-4285F4?style=for-the-badge&logo=google-cloud&logoColor=white"/>
</p>

<p align="center">
  Aplicación Java con CRUD completo sobre <strong>Cloud Firestore</strong>, carga de datos desde CSV y frontend web con diseño Apple-style.
</p>

---

## ✨ Características

- **CRUD completo** — Crear, leer, actualizar y eliminar registros en Firestore
- **Carga CSV** — Parseo y validación de archivos CSV con OpenCSV
- **Menú de consola** — Interfaz interactiva por terminal
- **Frontend web** — UI Apple-style con Firebase JS SDK (sin servidor backend)
- **Autenticación anónima** — Firebase Anonymous Auth para acceso seguro desde browser
- **Validación de entrada** — Sanitización de campos, validación de email y formato

---

## 🛠 Stack tecnológico

| Capa | Tecnología |
|---|---|
| Lenguaje | Java 24 |
| Build | Apache Maven 3.9 |
| Base de datos | Cloud Firestore |
| SDK backend | Firebase Admin SDK 9.2.0 |
| Parseo CSV | OpenCSV 5.9 |
| SDK frontend | Firebase JS SDK 10.12 |

---

## 📁 Estructura del proyecto

```
proyecto-firebase/
├── src/main/java/com/proyecto/
│   ├── Main.java                 ← Menú de consola (opciones 1–6)
│   ├── CSVReader.java            ← Parseo y validación de CSV
│   ├── FirebaseService.java      ← Conexión y operaciones CRUD
│   └── Registro.java             ← Modelo de datos (POJO)
├── src/main/resources/
│   └── datos.csv                 ← Dataset de prueba
├── web/
│   └── index.html                ← Frontend web completo
├── .gitignore
├── CLAUDE.md
├── run.ps1                       ← Script de ejecución (Windows)
└── pom.xml
```

---

## ⚙️ Requisitos

- Java 11+
- Apache Maven 3.6+
- Proyecto Firebase con Firestore habilitado
- `serviceAccountKey.json` descargado desde Firebase Console

---

## 🚀 Instalación y uso

### 1. Clonar el repositorio

```bash
git clone https://github.com/juank115/Firebasejava.git
cd Firebasejava
```

### 2. Configurar credenciales

Descargá tu clave desde **Firebase Console → Project Settings → Service accounts → Generate new private key** y guardala como `serviceAccountKey.json` en la raíz del proyecto.

```powershell
# Windows PowerShell
$env:GOOGLE_APPLICATION_CREDENTIALS = "C:\ruta\al\serviceAccountKey.json"
```

> ⚠️ Nunca subas `serviceAccountKey.json` al repositorio. Ya está en `.gitignore`.

### 3. Compilar

```powershell
mvn clean package
```

### 4. Ejecutar (backend consola)

```powershell
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 `
     -cp "target/proyecto-firebase.jar;target/lib/*" `
     com.proyecto.Main
```

O simplemente:

```powershell
.\run.ps1
```

### 5. Menú de opciones

```
--- Menú ---
1. Cargar CSV a Firestore
2. Buscar por campo
3. Editar registro
4. Eliminar registro
5. Listar todos
6. Salir
```

---

## 🌐 Frontend Web

```powershell
cd web
python -m http.server 8080
```

Abrí `http://localhost:8080` en el browser.

**Funcionalidades del frontend:**
- Visualización de todos los registros en tabla
- Agregar registros manualmente
- Carga masiva desde archivo CSV
- Búsqueda por campo
- Edición inline con modal
- Eliminación con confirmación

---

## 🔒 Seguridad

| Riesgo | Mitigación |
|---|---|
| Clave de servicio expuesta | `.gitignore` + variable de entorno + rotación |
| CSV malformado | Validación de tipo, formato y caracteres de control |
| Acceso indebido | Firestore Security Rules + mínimo privilegio |

**Firestore Security Rules aplicadas:**

```js
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /{document=**} {
      allow read, write: if request.auth != null;
    }
  }
}
```

---

## 📄 Licencia

Proyecto académico — uso educativo.
