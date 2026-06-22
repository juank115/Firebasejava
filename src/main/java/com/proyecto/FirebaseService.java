package com.proyecto;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class FirebaseService {

    private static final String COLECCION = "registros";
    private Firestore db;

    /**
     * Inicializa Firebase desde la variable de entorno GOOGLE_APPLICATION_CREDENTIALS.
     * Esa variable debe apuntar a la ruta absoluta del serviceAccountKey.json.
     */
    public void inicializar() throws IOException {
        String credPath = System.getenv("GOOGLE_APPLICATION_CREDENTIALS");
        if (credPath == null || credPath.isBlank()) {
            throw new IllegalStateException(
                "Variable de entorno GOOGLE_APPLICATION_CREDENTIALS no definida.\n" +
                "Definila así (Windows PowerShell):\n" +
                "  $env:GOOGLE_APPLICATION_CREDENTIALS = \"C:\\ruta\\a\\serviceAccountKey.json\"\n" +
                "O en cmd:\n" +
                "  set GOOGLE_APPLICATION_CREDENTIALS=C:\\ruta\\a\\serviceAccountKey.json"
            );
        }

        if (FirebaseApp.getApps().isEmpty()) {
            FileInputStream serviceAccount = new FileInputStream(credPath);
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();
            FirebaseApp.initializeApp(options);
        }

        db = FirestoreClient.getFirestore();
        System.out.println("  Firebase inicializado correctamente.");
    }

    // ─────────────────────────────────────────
    // CREATE — carga lista de registros
    // ─────────────────────────────────────────
    public void cargarRegistros(List<Registro> registros) throws ExecutionException, InterruptedException {
        System.out.printf("  Cargando %d registro(s)...%n", registros.size());
        for (Registro r : registros) {
            DocumentReference ref = db.collection(COLECCION).document();
            ref.set(r.toMap()).get();
            System.out.println("  + ID generado: " + ref.getId());
        }
        System.out.println("  Carga completa.");
    }

    // ─────────────────────────────────────────
    // READ — buscar por campo=valor
    // ─────────────────────────────────────────
    public List<Registro> buscarPorCampo(String campo, String valor)
            throws ExecutionException, InterruptedException {

        QuerySnapshot snap = db.collection(COLECCION)
                .whereEqualTo(campo, valor)
                .get().get();

        List<Registro> resultados = new ArrayList<>();
        for (QueryDocumentSnapshot doc : snap.getDocuments()) {
            Registro r = documentToRegistro(doc);
            resultados.add(r);
        }
        return resultados;
    }

    // READ — listar todos
    public List<Registro> listarTodos() throws ExecutionException, InterruptedException {
        QuerySnapshot snap = db.collection(COLECCION).get().get();
        List<Registro> lista = new ArrayList<>();
        for (QueryDocumentSnapshot doc : snap.getDocuments()) {
            lista.add(documentToRegistro(doc));
        }
        return lista;
    }

    // ─────────────────────────────────────────
    // UPDATE — editar campos de un documento
    // ─────────────────────────────────────────
    public void editarRegistro(String id, Map<String, Object> cambios)
            throws ExecutionException, InterruptedException {

        DocumentReference ref = db.collection(COLECCION).document(id);
        DocumentSnapshot snap = ref.get().get();
        if (!snap.exists()) {
            System.out.println("  Registro con ID '" + id + "' no encontrado.");
            return;
        }
        ref.update(cambios).get();
        System.out.println("  Registro actualizado: " + id);
    }

    // ─────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────
    public void eliminarRegistro(String id) throws ExecutionException, InterruptedException {
        DocumentReference ref = db.collection(COLECCION).document(id);
        DocumentSnapshot snap = ref.get().get();
        if (!snap.exists()) {
            System.out.println("  Registro con ID '" + id + "' no encontrado.");
            return;
        }
        ref.delete().get();
        System.out.println("  Registro eliminado: " + id);
    }

    // ─────────────────────────────────────────
    // Helpers
    // ─────────────────────────────────────────
    private Registro documentToRegistro(QueryDocumentSnapshot doc) {
        Registro r = new Registro();
        r.setId(doc.getId());
        r.setNombre(doc.getString("nombre"));
        r.setApellido(doc.getString("apellido"));
        r.setEmail(doc.getString("email"));
        r.setTelefono(doc.getString("telefono"));
        r.setCiudad(doc.getString("ciudad"));
        return r;
    }
}
