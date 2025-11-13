package Dhiraj;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;

public class TravelReimbursementTracker extends Application {

    public static class Reimbursement {
        private final SimpleStringProperty employeeName;
        private final SimpleStringProperty purpose;
        private final SimpleStringProperty date;
        private final SimpleStringProperty amount;
        private final SimpleStringProperty status;

        public Reimbursement(String employeeName, String purpose, String date, String amount) {
            this.employeeName = new SimpleStringProperty(employeeName);
            this.purpose = new SimpleStringProperty(purpose);
            this.date = new SimpleStringProperty(date);
            this.amount = new SimpleStringProperty(amount);
            this.status = new SimpleStringProperty("Pending");
        }

        public String getEmployeeName() { return employeeName.get(); }
        public String getPurpose() { return purpose.get(); }
        public String getDate() { return date.get(); }
        public String getAmount() { return amount.get(); }
        public String getStatus() { return status.get(); }

        public void setStatus(String status) { this.status.set(status); }
    }

    private final ObservableList<Reimbursement> reimbursements = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        // Table setup
        TableView<Reimbursement> table = new TableView<>(reimbursements);

        TableColumn<Reimbursement, String> nameCol = new TableColumn<>("Employee Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("employeeName"));

        TableColumn<Reimbursement, String> purposeCol = new TableColumn<>("Purpose");
        purposeCol.setCellValueFactory(new PropertyValueFactory<>("purpose"));

        TableColumn<Reimbursement, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        TableColumn<Reimbursement, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        TableColumn<Reimbursement, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(nameCol, purposeCol, dateCol, amountCol, statusCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Input fields
        TextField nameField = new TextField();
        nameField.setPromptText("Employee Name");

        TextField purposeField = new TextField();
        purposeField.setPromptText("Travel Purpose");

        DatePicker datePicker = new DatePicker(LocalDate.now());

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");

        Button submitBtn = new Button("Submit");
        submitBtn.setOnAction(e -> {
            if (nameField.getText().isEmpty() || purposeField.getText().isEmpty() || amountField.getText().isEmpty()) {
                new Alert(Alert.AlertType.ERROR, "Please fill all fields!").show();
                return;
            }
            reimbursements.add(new Reimbursement(
                    nameField.getText(),
                    purposeField.getText(),
                    datePicker.getValue().toString(),
                    amountField.getText()
            ));
            nameField.clear();
            purposeField.clear();
            amountField.clear();
        });

        Button approveBtn = new Button("Approve");
        approveBtn.setOnAction(e -> {
            Reimbursement selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus("Approved");
                table.refresh();
            }
        });

        Button rejectBtn = new Button("Reject");
        rejectBtn.setOnAction(e -> {
            Reimbursement selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selected.setStatus("Rejected");
                table.refresh();
            }
        });

        // Layout setup
        HBox inputBox = new HBox(10, nameField, purposeField, datePicker, amountField, submitBtn);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setPadding(new Insets(10));

        HBox buttonBox = new HBox(10, approveBtn, rejectBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        VBox root = new VBox(10, inputBox, table, buttonBox);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 950, 500);
        stage.setTitle("Travel Reimbursement Tracker");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
