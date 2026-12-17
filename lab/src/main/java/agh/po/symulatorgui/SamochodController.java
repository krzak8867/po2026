package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class SamochodController implements SamochodListener {

    private ObservableList<Samochód> samochody = FXCollections.observableArrayList();
    private Samochód samochod;

    // Sekcja Samochód
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField carWeightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // Sekcja Skrzynia Biegów
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private TextField gearsCountTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // Sekcja Silnik
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private TextField maxRpmTextField;
    @FXML private Button accelerateButton;
    @FXML private Button decelerateButton;

    // Sekcja Sprzęgło
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    // Góra i Mapa
    @FXML private ComboBox<Samochód> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private AnchorPane mapPane;
    @FXML private VBox carIconBox;
    @FXML private ImageView carImageView;
    @FXML private Label carMapLabel;

    @Override
    public void update() {
        Platform.runLater(this::refresh);
    }

    private void ustawAktywny(Samochód nowy) {
        if (samochod != null) {
            samochod.removeListener(this);
        }
        samochod = nowy;
        if (samochod != null) {
            samochod.addListener(this);
        }
        refresh();
    }

    @FXML
    public void initialize() {
        // Samochód 1: Dodge Challenger
        Sprzęgło sprzeglo1 = new Sprzęgło("Mopar", "Heavy-Duty", 2500.0, 18.5);
        SkrzyniaBiegów skrzynia1 = new SkrzyniaBiegów("ZF", "TorqueFlite 8HP90", 18000.0, 87.0, 8, sprzeglo1);
        Silnik silnik1 = new Silnik("Chrysler / Stellantis", "6.2L HEMI V8", 65000.0, 290.0, 6500);
        Samochód dodge = new Samochód("KR 1025HP", "Dodge Challenger SRT Demon 170", 330, silnik1, skrzynia1, new Pozycja(0, 0));

        // Samochód 2: Ford Mustang
        Sprzęgło sprzeglo2 = new Sprzęgło("Tremec", "Twin-Disc", 3200.0, 16.0);
        SkrzyniaBiegów skrzynia2 = new SkrzyniaBiegów("Tremec", "TR-9070 DCT", 21000.0, 82.0, 7, sprzeglo2);
        Silnik silnik2 = new Silnik("Ford Performance", "5.2L Predator V8", 58000.0, 275.0, 7500);
        Samochód mustang = new Samochód("KR 760HP", "Ford Mustang Shelby GT500", 315, silnik2, skrzynia2, new Pozycja(120, 80));

        samochody.addAll(dodge, mustang);

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event -> ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());

        // Obsługa kliknięcia na mapie - ustawienie celu jazdy
        mapPane.setOnMouseClicked(event -> {
            if (samochod != null) {
                Pozycja cel = new Pozycja(event.getX(), event.getY());
                samochod.jedzDo(cel);
            }
        });
    }

    private void refresh() {
        if (samochod == null) {
            modelTextField.clear();
            registrationTextField.clear();
            carWeightTextField.clear();
            speedTextField.clear();
            maxSpeedTextField.clear();
            gearboxNameTextField.clear();
            gearboxPriceTextField.clear();
            gearboxWeightTextField.clear();
            gearTextField.clear();
            gearsCountTextField.clear();
            engineNameTextField.clear();
            enginePriceTextField.clear();
            engineWeightTextField.clear();
            rpmTextField.clear();
            maxRpmTextField.clear();
            clutchNameTextField.clear();
            clutchPriceTextField.clear();
            clutchWeightTextField.clear();
            clutchStateTextField.clear();
            carMapLabel.setText("Brak auta");
            carIconBox.setVisible(false);
            return;
        }

        carIconBox.setVisible(true);

        // 1. Sekcja Samochód
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNrRej());
        carWeightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.format("%.1f", samochod.getAktPredkosc()));
        maxSpeedTextField.setText(String.valueOf(samochod.getPredkoscMax()));

        // 2. Sekcja Skrzynia Biegów
        SkrzyniaBiegów sb = samochod.getSkrzyniaBiegów();
        gearboxNameTextField.setText(sb.getProducent() + " " + sb.getModel());
        gearboxPriceTextField.setText(String.valueOf(sb.getCena()));
        gearboxWeightTextField.setText(String.valueOf(sb.getWaga()));
        gearTextField.setText(String.valueOf(sb.getAktualnyBieg()));
        gearsCountTextField.setText(String.valueOf(sb.getIloscBiegow()));

        // 3. Sekcja Silnik
        Silnik s = samochod.getSilnik();
        engineNameTextField.setText(s.getProducent() + " " + s.getModel());
        enginePriceTextField.setText(String.valueOf(s.getCena()));
        engineWeightTextField.setText(String.valueOf(s.getWaga()));
        rpmTextField.setText(String.valueOf(s.getObroty()));
        maxRpmTextField.setText(String.valueOf(s.getMaxObroty()));

        // 4. Sekcja Sprzęgło
        Sprzęgło sp = sb.getSprzęgło();
        clutchNameTextField.setText(sp.getProducent() + " " + sp.getModel());
        clutchPriceTextField.setText(String.valueOf(sp.getCena()));
        clutchWeightTextField.setText(String.valueOf(sp.getWaga()));
        clutchStateTextField.setText(sp.isStanSprzęgła() ? "Wciśnięte" : "Zwolnione");

        // 5. Mapa i podpis pod ikoną
        carMapLabel.setText(samochod.getModel());
        carIconBox.setTranslateX(samochod.getAktPozycja().getX());
        carIconBox.setTranslateY(samochod.getAktPozycja().getY());
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onRemoveCarButton() {
        if (samochod != null) {
            samochody.remove(samochod);
            if (!samochody.isEmpty()) {
                carComboBox.getSelectionModel().selectFirst();
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
            } else {
                ustawAktywny(null);
            }
        }
    }

    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.włącz();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wyłącz();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onAccelerateButton() {
        if (samochod == null) return;
        samochod.zwiekszObroty(500);
    }

    @FXML
    private void onDecelerateButton() {
        if (samochod == null) return;
        samochod.zmniejszObroty(500);
    }

    @FXML
    private void onPressClutchButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onReleaseClutchButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochód nowy) {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);
    }

    public boolean czyRejestracjaIstnieje(String nrRej) {
        for (Samochód s : samochody) {
            if (s.getNrRej().equalsIgnoreCase(nrRej)) {
                return true;
            }
        }
        return false;
    }
}