$env:GOOGLE_APPLICATION_CREDENTIALS = "$PSScriptRoot\serviceAccountKey.json"
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp "target/proyecto-firebase.jar;target/lib/*" com.proyecto.Main
