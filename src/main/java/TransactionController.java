import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TransactionController {
    private GenericHibernate genericHibernate = new GenericHibernate(MainApp.entityManagerFactory);

    @FXML
    private TextField nameField;
    @FXML
    private ComboBox<String> typeComboBox;
    @FXML
    private DatePicker datePicker;
    @FXML
    private TextField amountField;
    @FXML
    private ComboBox<String> categoryComboBox;
    @FXML
    private Button saveButton;
    @FXML
    private ComboBox<String> periodComboBox;

    private Boolean create = true;
    private Irasas selected;

    @FXML
    private Irasas transaction(){
        String name = nameField.getText();
        IrasoTipas type = IrasoTipas.valueOf(typeComboBox.getValue());
        String date = String.valueOf(datePicker.getValue());
        Double amount = Double.valueOf(amountField.getText());
        String category = categoryComboBox.getValue();

        selected.setPavadinimas(name);
        selected.setKategorija(category);
        selected.setSuma(amount);
        //selected.setData(date);
        selected.setTipas(type);
        selected.setUser(Session.getCurrentUser());

        return selected;
    }

    private void klaida(String text){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Klaida");
        alert.setHeaderText("Įvyko klaida");
        alert.setContentText(text);
        alert.showAndWait();
    }

    @FXML
    private void close(){
        Stage stage;
        stage = (Stage) nameField.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void saveTransaction(){
        if (nameField.getText() == null || nameField.getText().trim().isEmpty()) {
            klaida("Įveskite pavadinimą!");
            nameField.requestFocus();
            return;
        }
        if (typeComboBox.getValue() == null) {
            klaida("Pasirinkite tipą!");
            typeComboBox.requestFocus();
            return;
        }
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            if (!Double.isFinite(amount)) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException | NullPointerException exception) {
            klaida("Įveskite tinkamą sumą!");
            amountField.requestFocus();
            return;
        }

        if(create){
            if("Kartą per mėn.".equals(periodComboBox.getValue())){
                LocalDate endDate = datePicker.getValue();

                if(endDate == null){
                    klaida("Pasirinkite pabaigos datą!");
                }
                else{
                    List<LocalDate> dates = generateDates(LocalDate.now(),endDate);

                    if (dates.isEmpty()){
                        klaida("Pabaigos data negali būti ankstesnė už pradžios datą!");
                    }
                    else {
                        for (LocalDate date : dates) {
                            selected = new Irasas();
                            selected.setData(String.valueOf(date));
                            Irasas irasas = transaction();
                            genericHibernate.create(irasas);
                        }
                        close();
                    }
                }
            }
            else{
                selected = new Irasas();
                selected.setData(String.valueOf(LocalDate.now()));
                Irasas irasas = transaction();
                genericHibernate.create(irasas);
                close();
            }
        }
        else{
            Irasas irasas = transaction();
            genericHibernate.update(irasas);
            close();
        }
    }

    @FXML
    void editTransaction(Irasas transaction){
        create = false;
        periodComboBox.setDisable(true);

        selected = transaction;
        //System.out.println(selected.getPavadinimas());

        nameField.setText(selected.getPavadinimas());
        amountField.setText(String.valueOf(selected.getSuma()));
        categoryComboBox.setValue(selected.getKategorija());
        typeComboBox.setValue(String.valueOf(selected.getTipas()));
        datePicker.setValue(LocalDate.parse(selected.getData()));
    }

    static List<LocalDate> generateDates(LocalDate startDate, LocalDate endDate){
        List<LocalDate> dates = new ArrayList<>();

        for (int month = 0; ; month++) {
            LocalDate date = startDate.plusMonths(month);
            if (date.isAfter(endDate)) {
                break;
            }
            dates.add(date);
        }

        System.out.println(dates);
        return dates;
    }

    @FXML
    private void initialize(){
        typeComboBox.getItems().addAll("PAJAMOS", "ISLAIDOS");
        periodComboBox.getItems().addAll("Vienkartinis", "Kartą per mėn.");
        periodComboBox.setValue("Vienkartinis");

        periodComboBox.valueProperty().addListener((obs, oldValue, newValue) ->{
            boolean monthly = "Kartą per mėn.".equals(newValue);

            datePicker.setDisable(!monthly);

            if(!monthly){
                datePicker.setValue(null);
            }
        });

    }
}
