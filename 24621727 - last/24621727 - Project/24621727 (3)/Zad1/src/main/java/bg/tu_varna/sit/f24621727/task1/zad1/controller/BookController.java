package bg.tu_varna.sit.f24621727.task1.zad1.controller;

import bg.tu_varna.sit.f24621727.task1.zad1.Book;
import bg.tu_varna.sit.f24621727.task1.zad1.Genre;
import bg.tu_varna.sit.f24621727.task1.zad1.DB.BookDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

public class BookController implements Initializable {

    public static ObservableList<Book> booksData = FXCollections.observableArrayList();
    public static Book selectedBook;
    private BookDAO bookDAO = new BookDAO();

    @FXML
    private TableView<Book> tableView;
    @FXML
    private TableColumn<Book, String> titleCol, authorCol, descCol, coverCol;
    @FXML
    private TableColumn<Book, Boolean> availableCol;
    @FXML
    private TableColumn<Book, Genre> genreCol;
    @FXML
    private Label summaryLabel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        coverCol.setCellValueFactory(new PropertyValueFactory<>("cover"));
        availableCol.setCellValueFactory(new PropertyValueFactory<>("available"));

        loadDataFromDatabase();

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                summaryLabel.setText("Резюме: " + newVal.getDescription());
            } else {
                summaryLabel.setText("Избери книга");
            }
        });
    }

    private void loadDataFromDatabase() {
        booksData.clear();
        booksData.addAll(bookDAO.findAll());
        tableView.setItems(booksData);
    }

    private void openWindow(String fxmlName, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/bg/tu_varna/sit/f24621727/task1/zad1/" + fxmlName));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            tableView.refresh();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML void handleNewBook() {
        selectedBook = null;
        openWindow("bookform-view.fxml", "Нова книга");
    }

    @FXML void handleEditBook() {
        selectedBook = tableView.getSelectionModel().getSelectedItem();
        if (selectedBook != null) {
            openWindow("bookform-view.fxml", "Редактиране на книга");
        } else {
            new Alert(Alert.AlertType.WARNING, "Изберете книга от таблицата").showAndWait();
        }
    }

    @FXML void handleDeleteBook() {
        Book selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Изтрива се: " + selected.getTitle() + "", ButtonType.YES, ButtonType.NO);
            alert.showAndWait();

            if (alert.getResult() == ButtonType.YES) {
                bookDAO.delete(selected.getId());
                booksData.remove(selected);
            }
        }
    }

    @FXML void handleAbout() {
        openWindow("about-view.fxml", "За автора");
    }

    @FXML void handleExit() {
        System.exit(0);
    }
}