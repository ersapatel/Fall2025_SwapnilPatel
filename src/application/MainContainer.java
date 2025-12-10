package application;

import java.math.BigDecimal;
import java.time.LocalDate;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MainContainer extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            BorderPane root = new BorderPane();
            GridPane form = buildForm();
            root.setCenter(form);

            Scene scene = new Scene(root, 900, 650);
            primaryStage.setTitle("Employment Application Form");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private GridPane buildForm() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        int row = 0;

        // Form
        Label lblTitle = new Label("Employment Application");
        lblTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        grid.add(lblTitle, 0, row, 4, 1);
        GridPane.setHalignment(lblTitle, HPos.CENTER);
        row++;

        // logo
        ImageView logoView = new ImageView();
        try {
            Image logo = new Image(getClass().getResourceAsStream("sp.png"));
            logoView.setImage(logo);
            logoView.setFitHeight(80);
            logoView.setPreserveRatio(true);
        } catch (Exception e) {
            System.out.println("Company image not found. Place sp.png in the application package.");
        }
        grid.add(logoView, 0, row, 4, 1);
        GridPane.setHalignment(logoView, HPos.CENTER);
        row++;

        // Personal Information
        Label lblPersonal = new Label("Personal Information");
        lblPersonal.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        grid.add(lblPersonal, 0, row, 4, 1);
        row++;

        // fields
        Label lblFullName = new Label("Full Name:");
        TextField txtFullName = new TextField();

        Label lblContact = new Label("Contact Number:");
        TextField txtContact = new TextField();

        Label lblAddress = new Label("Current Address:");
        TextField txtAddress = new TextField();

        Label lblEmail = new Label("Email:");
        TextField txtEmail = new TextField();

        Label lblGender = new Label("Gender:");
        RadioButton rbMale = new RadioButton("Male");
        RadioButton rbFemale = new RadioButton("Female");
        RadioButton rbOther = new RadioButton("Other");

        ToggleGroup genderGroup = new ToggleGroup();
        rbMale.setToggleGroup(genderGroup);
        rbFemale.setToggleGroup(genderGroup);
        rbOther.setToggleGroup(genderGroup);

        rbMale.setUserData("Male");
        rbFemale.setUserData("Female");
        rbOther.setUserData("Other");

        HBox genderBox = new HBox(10, rbMale, rbFemale, rbOther);

        grid.add(lblFullName, 0, row);
        grid.add(txtFullName, 1, row++);
        grid.add(lblContact, 0, row);
        grid.add(txtContact, 1, row++);
        grid.add(lblAddress, 0, row);
        grid.add(txtAddress, 1, row++);
        grid.add(lblEmail, 0, row);
        grid.add(txtEmail, 1, row++);
        grid.add(lblGender, 0, row);
        grid.add(genderBox, 1, row++);
        
        // Employment Eligibility
        Label lblEligibility = new Label("Employment Eligibility");
        lblEligibility.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
        grid.add(lblEligibility, 0, row, 4, 1);
        row++;

        // fields
        Label lblEducation = new Label("Highest Education:");
        ComboBox<String> cmbEducation = new ComboBox<>();
        cmbEducation.getItems().addAll("Masters", "Bachelors", "College Diploma");

        Label lblApplicationDate = new Label("Application Date:");
        DatePicker dpApplicationDate = new DatePicker();

        Label lblDateAvailable = new Label("Date Available:");
        DatePicker dpDateAvailable = new DatePicker();

        Label lblDesiredPosition = new Label("Desired Position:");
        TextField txtDesiredPosition = new TextField();

        Label lblAuthorized = new Label("Legally authorized to work in this country?");
        RadioButton rbAuthYes = new RadioButton("Yes");
        RadioButton rbAuthNo = new RadioButton("No");
        ToggleGroup tgAuthorized = new ToggleGroup();
        rbAuthYes.setToggleGroup(tgAuthorized);
        rbAuthNo.setToggleGroup(tgAuthorized);
        rbAuthYes.setUserData("Yes");
        rbAuthNo.setUserData("No");
        HBox authBox = new HBox(10, rbAuthYes, rbAuthNo);

        Label lblRelatives = new Label("Do you have relatives in our company?");
        RadioButton rbRelYes = new RadioButton("Yes");
        RadioButton rbRelNo = new RadioButton("No");
        ToggleGroup tgRelatives = new ToggleGroup();
        rbRelYes.setToggleGroup(tgRelatives);
        rbRelNo.setToggleGroup(tgRelatives);
        rbRelYes.setUserData("Yes");
        rbRelNo.setUserData("No");
        HBox relativesBox = new HBox(10, rbRelYes, rbRelNo);

        Label lblSalary = new Label("Expected Salary:");
        TextField txtSalary = new TextField();

        grid.add(lblEducation, 0, row);
        grid.add(cmbEducation, 1, row++);
        grid.add(lblApplicationDate, 0, row);
        grid.add(dpApplicationDate, 1, row++);
        grid.add(lblDateAvailable, 0, row);
        grid.add(dpDateAvailable, 1, row++);
        grid.add(lblDesiredPosition, 0, row);
        grid.add(txtDesiredPosition, 1, row++);
        grid.add(lblAuthorized, 0, row);
        grid.add(authBox, 1, row++);
        grid.add(lblRelatives, 0, row);
        grid.add(relativesBox, 1, row++);
        grid.add(lblSalary, 0, row);
        grid.add(txtSalary, 1, row++);

        // Submit
        Button btnSubmit = new Button("Submit");
        Label lblStatus = new Label();
        lblStatus.setTextFill(Color.RED);

        grid.add(btnSubmit, 0, row);
        grid.add(lblStatus, 1, row);

        btnSubmit.setOnAction(e -> {
            lblStatus.setTextFill(Color.RED);
            StringBuilder errors = new StringBuilder();

            String fullName = txtFullName.getText().trim();
            String contact = txtContact.getText().trim();
            String address = txtAddress.getText().trim();
            String email = txtEmail.getText().trim();
            String education = cmbEducation.getValue();
            LocalDate appDate = dpApplicationDate.getValue();
            LocalDate dateAvailable = dpDateAvailable.getValue();
            String desiredPosition = txtDesiredPosition.getText().trim();
            String salaryText = txtSalary.getText().trim();

            //  validation
            if (!fullName.matches("[A-Za-z ]{1,50}")) {
                errors.append("Full Name must be 1-50 alphabetic characters (letters and spaces only).\n");
            }

            if (!contact.matches("\\d{10}")) {
                errors.append("Contact Number must be exactly 10 digits.\n");
            }

            if (address.isEmpty()) {
                errors.append("Current Address is required.\n");
            }

            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                errors.append("Please enter a valid Email address.\n");
            }

            if (genderGroup.getSelectedToggle() == null) {
                errors.append("Please select a Gender.\n");
            }

            if (education == null ||
                    !(education.equals("Masters") ||
                      education.equals("Bachelors") ||
                      education.equals("College Diploma"))) {
                errors.append("Please select a valid Highest Education.\n");
            }

            if (appDate == null) {
                errors.append("Please select a valid Application Date.\n");
            }

            if (dateAvailable == null) {
                errors.append("Please select a valid Date Available.\n");
            }

            if (desiredPosition.isEmpty()) {
                errors.append("Desired Position is required.\n");
            }

            if (tgAuthorized.getSelectedToggle() == null) {
                errors.append("Please answer if you are legally authorized to work in this country.\n");
            }

            if (tgRelatives.getSelectedToggle() == null) {
                errors.append("Please answer if you have relatives in our company.\n");
            }

            if (!salaryText.matches("\\d{1,8}\\.\\d{2}")) {
                errors.append("Salary must be in format ########.## (max 8 digits before decimal, 2 after).\n");
            }

            if (errors.length() > 0) {
                lblStatus.setText(errors.toString());
                return;
            }

            BigDecimal salary = new BigDecimal(salaryText);
            String gender = genderGroup.getSelectedToggle().getUserData().toString();
            String authorized = tgAuthorized.getSelectedToggle().getUserData().toString();
            String relatives = tgRelatives.getSelectedToggle().getUserData().toString();

            boolean saved = DBHelper.saveApplication(
                    fullName,
                    contact,
                    address,
                    email,
                    gender,
                    education,
                    appDate,
                    dateAvailable,
                    desiredPosition,
                    authorized,
                    relatives,
                    salary
            );

            if (saved) {
                lblStatus.setTextFill(Color.GREEN);
                lblStatus.setText("Application submitted successfully!");

                // Clear form
                txtFullName.clear();
                txtContact.clear();
                txtAddress.clear();
                txtEmail.clear();
                genderGroup.selectToggle(null);
                cmbEducation.getSelectionModel().clearSelection();
                dpApplicationDate.setValue(null);
                dpDateAvailable.setValue(null);
                txtDesiredPosition.clear();
                tgAuthorized.selectToggle(null);
                tgRelatives.selectToggle(null);
                txtSalary.clear();
            } else {
                lblStatus.setTextFill(Color.RED);
                lblStatus.setText("Error saving application. Check console/log for details.");
            }
        });

        return grid;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
