package bg.tu_varna.sit.f24621727.task1.zad1;

import bg.tu_varna.sit.f24621727.task1.zad1.DB.DatabaseInitializer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BookApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        DatabaseInitializer.initDatabase();

        FXMLLoader fxmlLoader = new FXMLLoader(BookApplication.class.getResource("book-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}