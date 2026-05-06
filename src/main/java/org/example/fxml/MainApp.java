package org.example.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * Clase principal de la aplicación JavaFX.
 * Extiende Application, que es el punto de entrada de toda app JavaFX.
 */
public class MainApp extends Application {

    // Constantes para no hardcodear valores por el código
    private static final String TITULO_APP    = "Mi Aplicación JavaFX";
    private static final double ANCHO_VENTANA = 800;
    private static final double ALTO_VENTANA  = 600;
    private static final String FXML_PRINCIPAL = "main-view.fxml";

    /**
     * Punto de entrada REAL de JavaFX.
     * Se llama automáticamente después de launch().
     * Aquí se construye la ventana principal (Stage).
     *
     * @param stage El escenario (ventana) principal que nos proporciona JavaFX.
     */
    @Override
    public void start(Stage stage) {
        try {
            // 1. Localizamos el archivo FXML como resource del classpath
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));

            // 2. Cargamos el FXML con FXMLLoader
            //    Esto también instancia e inicializa el controlador asociado
            Scene scene = new Scene(fxmlLoader.load(), ANCHO_VENTANA, ALTO_VENTANA);

            // 3. (Opcional) Añadimos una hoja de estilos CSS externa
            URL cssUrl = getClass().getResource("src/main/resources/styles.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }

            // 6¡4. Configuramos el Stage (la ventana) y lo mostramos
            stage.setTitle(TITULO_APP);
            stage.setScene(scene);
            stage.setResizable(true);      // Permite redimensionar la ventana
            stage.centerOnScreen();        // La centra en el monitor
            stage.show();                  // ¡La hace visible!

        } catch (IOException e) {
            // Error al leer/parsear el archivo FXML
            System.err.println("ERROR al cargar el FXML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Método llamado ANTES de start().
     * Útil para inicializar recursos: conexión a BD, cargar configuración, etc.
     */
    @Override
    public void init() {
        System.out.println("Aplicación iniciando...");
        // Aquí podrías inicializar, por ejemplo:
        // - Conexión a base de datos
        // - Cargar un fichero de propiedades
        // - Preparar un servicio singleton
    }

    /**
     * Método llamado al CERRAR la aplicación.
     * Ideal para liberar recursos: cerrar conexiones, guardar estado, etc.
     */
    @Override
    public void stop() {
        System.out.println("Aplicación cerrando. Liberando recursos...");
        // Aquí podrías:
        // - Cerrar conexión a BD
        // - Guardar preferencias del usuario
        // - Detener hilos en segundo plano
    }

    /**
     * Punto de entrada del programa (main).
     * En JavaFX, main() simplemente llama a launch(),
     * que es quien arranca el ciclo de vida de la aplicación.
     *
     * @param args Argumentos de línea de comandos (raramente usados en JavaFX).
     */
    public static void main(String[] args) {
        launch(args);
    }
}
