import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    private GenericHibernate genericHibernate = new GenericHibernate(MainApp.entityManagerFactory);

    @FXML
    private TableView<Irasas> irasaiTableView;
    @FXML
    private TableColumn<Irasas, Integer> idCol;
    @FXML
    private TableColumn<Irasas, String> pavadinimasCol;
    @FXML
    private TableColumn<Irasas, String> kategorijaCol;
    @FXML
    private TableColumn<Irasas, String> dataCol;
    @FXML
    private TableColumn<Irasas, Double> sumaCol;
    @FXML
    private TableColumn<Irasas, String> tipasCol;

    @FXML
    private void naujasLangas(String text, String window){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource(window));
            Parent root = loader.load();

            Stage newStage = new Stage();
            newStage.setTitle(text);
            newStage.setScene(new Scene(root));

            newStage.show();
        }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    public void perkrauti(){
        irasaiTableView.getItems().clear();
        irasai = genericHibernate.getAllUser(Irasas.class, Session.getCurrentUser());
        irasaiTableView.getItems().setAll(irasai);
        skaiciuotiSumas();
    }

    private void klaida(String text){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Klaida");
        alert.setHeaderText("Įvyko klaida");
        alert.setContentText(text);
        alert.showAndWait();
    }

    @FXML
    private void prideti() {
        String text = "Pridėti naują įrašą";
        String window = "edit.fxml";
        naujasLangas(text, window);
    }
    @FXML
    private void pakeisti() throws IOException {
        Irasas selected = irasaiTableView.getSelectionModel().getSelectedItem();
        if(selected == null){
            klaida("Pasirinkite įrašą!");
        }
        else{
            String text = "Redaguoti įrašą";
            String window = "edit.fxml";

            FXMLLoader loader = new FXMLLoader(getClass().getResource("edit.fxml"));
            Parent root = loader.load();

            TransactionController controller = loader.getController();
            controller.editTransaction(selected);

            Stage newStage = new Stage();
            newStage.setTitle(text);
            newStage.setScene(new Scene(root));
            newStage.setOnHidden(event -> perkrauti());

            newStage.show();
        }
    }
    @FXML
    private void istrinti(){
        Irasas selected = irasaiTableView.getSelectionModel().getSelectedItem();
        if(selected == null) {
            klaida("Pasirinkite įrašą!");
        }
        else{
            genericHibernate.delete(selected);
            perkrauti();
        }

    }

    @FXML
    private void grizti(){
        Stage stage;
        stage = (Stage) irasaiTableView.getScene().getWindow();
        stage.close();

        String text = "Prisijungti";
        String window = "login.fxml";
        naujasLangas(text, window);
    }

    @FXML
    private Label pajamosLabel;
    @FXML
    private Label islaidosLabel;
    @FXML
    private Label skirtumasLabel;

    private void skaiciuotiSumas(){
        double pajamos = 0;
        double islaidos = 0;
        double skirtumas = 0;
        LocalDate today = LocalDate.now();

        for(Irasas irasas : irasai){
            try {
                if (LocalDate.parse(irasas.getData()).isAfter(today)) {
                    continue;
                }
            } catch (RuntimeException exception) {
                // Keep entries with an unrecognized date in the totals.
            }

            if(irasas.getTipas() == IrasoTipas.PAJAMOS){
                pajamos += irasas.getSuma();
            }
            else if(irasas.getTipas() == IrasoTipas.ISLAIDOS){
                islaidos += irasas.getSuma();
            }
        }

        skirtumas = pajamos - islaidos;

        pajamosLabel.setText(String.format("%.2f €", pajamos));
        islaidosLabel.setText(String.format("%.2f €", islaidos));
        skirtumasLabel.setText(String.format("%.2f €", skirtumas));
    }

    private List<Irasas> irasai;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        irasaiTableView.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.windowProperty().addListener((windowObservable, oldWindow, newWindow) -> {
                    if (newWindow instanceof Stage mainStage) {
                        mainStage.setOnCloseRequest(event -> Platform.exit());
                    }
                });
            }
        });

        idCol.setCellValueFactory(new PropertyValueFactory<Irasas, Integer>("id"));
        pavadinimasCol.setCellValueFactory(new PropertyValueFactory<Irasas, String>("pavadinimas"));
        dataCol.setCellValueFactory(new PropertyValueFactory<Irasas, String>("data"));
        kategorijaCol.setCellValueFactory(new PropertyValueFactory<Irasas, String>("kategorija"));
        sumaCol.setCellValueFactory(new PropertyValueFactory<Irasas, Double>("suma"));
        tipasCol.setCellValueFactory(new PropertyValueFactory<Irasas, String>("tipas"));

        irasaiTableView.setRowFactory(table -> new TableRow<>() {
            @Override
            protected void updateItem(Irasas irasas, boolean empty) {
                super.updateItem(irasas, empty);
                if (empty || irasas == null) {
                    setStyle("");
                    return;
                }

                try {
                    boolean future = LocalDate.parse(irasas.getData()).isAfter(LocalDate.now());
                    setStyle(future
                            ? "-fx-background-color: #e0e0e0; -fx-text-background-color: #808080;"
                            : "");
                } catch (RuntimeException exception) {
                    setStyle("");
                }
            }
        });

        irasai = genericHibernate.getAllUser(Irasas.class, Session.getCurrentUser());
        irasaiTableView.getItems().setAll(irasai);
        skaiciuotiSumas();
    }


}
