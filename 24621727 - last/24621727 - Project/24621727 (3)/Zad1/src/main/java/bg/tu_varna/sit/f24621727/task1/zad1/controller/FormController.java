package bg.tu_varna.sit.f24621727.task1.zad1.controller;

import bg.tu_varna.sit.f24621727.task1.zad1.Book;
import bg.tu_varna.sit.f24621727.task1.zad1.Genre;
import bg.tu_varna.sit.f24621727.task1.zad1.DB.BookDAO;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.net.URL;
import java.util.ResourceBundle;

public class FormController implements Initializable {

    @FXML
    private TextField titleField, authorField;
    @FXML
    private TextArea descriptionArea;
    @FXML
    private ComboBox<Genre> genreBox;
    @FXML
    private RadioButton hardCover, softCover;
    @FXML
    private ToggleGroup coverGroup;
    @FXML
    private CheckBox availableCheck;

    private BookDAO bookDAO = new BookDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        genreBox.getItems().setAll(Genre.values());

        if (BookController.selectedBook != null) {
            Book b = BookController.selectedBook;
            titleField.setText(b.getTitle());
            authorField.setText(b.getAuthor());
            descriptionArea.setText(b.getDescription());
            genreBox.setValue(b.getGenre());
            availableCheck.setSelected(b.isAvailable());

            if ("Твърда".equals(b.getCover())) {
                hardCover.setSelected(true);
            } else {
                softCover.setSelected(true);
            }
        }
    }

    @FXML
    private void handleSave() {
        if (titleField.getText().isEmpty() || genreBox.getValue() == null || coverGroup.getSelectedToggle() == null) {
            new Alert(Alert.AlertType.ERROR, "Моля, попълнете всички полета!").showAndWait();
            return;
        }

        String title = titleField.getText();
        String author = authorField.getText();
        Genre genre = genreBox.getValue();
        String cover = ((RadioButton) coverGroup.getSelectedToggle()).getText();
        boolean available = availableCheck.isSelected();
        String description = descriptionArea.getText();

        if (BookController.selectedBook == null) {
            Book newBook = new Book(title, author, genre, cover, available, description);
            bookDAO.save(newBook);
            BookController.booksData.add(newBook);
        } else {
            Book b = BookController.selectedBook;
            b.setTitle(title);
            b.setAuthor(author);
            b.setGenre(genre);
            b.setCover(cover);
            b.setAvailable(available);
            b.setDescription(description);

            bookDAO.update(b);
        }
        close();
    }

    @FXML
    private void close() {
        Stage stage = (Stage) titleField.getScene().getWindow();
        stage.close();
    }
}