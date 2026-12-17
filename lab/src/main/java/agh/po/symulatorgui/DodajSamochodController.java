package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {

    private SamochodController mainController;

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6, 7, 8);
        gearsComboBox.getSelectionModel().select(Integer.valueOf(6));
    }

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        String nrRej = registrationTextField.getText().trim();

        if (model.isEmpty()) {
            pokazBlad("Podaj model samochodu!");
            return;
        }
        if (nrRej.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny!");
            return;
        }
        if (mainController.czyRejestracjaIstnieje(nrRej)) {
            pokazBlad("Samochód o numerze rejestracyjnym \"" + nrRej + "\" już istnieje!");
            return;
        }

        int predkoscMax;
        try {
            predkoscMax = Integer.parseInt(maxSpeedTextField.getText().trim());
            if (predkoscMax <= 0) {
                pokazBlad("Prędkość maksymalna musi być większa od 0!");
                return;
            }
        } catch (NumberFormatException e) {
            pokazBlad("Prędkość maksymalna musi być liczbą całkowitą!");
            return;
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        int iloscBiegow = gearsComboBox.getValue();
        Sprzęgło sprzeglo = new Sprzęgło("Standard", "Clutch", 2000.0, 15.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("Standard", "Gearbox", 10000.0, 70.0, iloscBiegow, sprzeglo);

        Samochód nowy = new Samochód(nrRej, model, predkoscMax, silnik, skrzynia, new Pozycja(0, 0));
        mainController.dodajSamochod(nowy);

        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    @FXML
    private void onCancelButton() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd walidacji");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}