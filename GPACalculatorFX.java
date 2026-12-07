import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import java.util.ArrayList;

public class GPACalculatorFX extends Application {

    private ArrayList<String> classNames = new ArrayList<>();
    private ArrayList<Integer> creditHours = new ArrayList<>();
    private ArrayList<String> letterGrades = new ArrayList<>();

    private TextField nameInput = new TextField();
    private TextField creditInput = new TextField();
    private ComboBox<String> gradeInput = new ComboBox<>();

    private ListView<String> classList = new ListView<>();

    private Label gpaLabel = new Label("Semester GPA: --");
    private Label creditsLabel = new Label("Total credits: 0");
    private Label messageLabel = new Label("");

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Label title = new Label("Sophia's GPA Calculator!");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #4D1979;");

        Label subtitle = new Label("Calculate your semester GPA");

        nameInput.setPromptText("Class name");
        creditInput.setPromptText("Credit hours");

        gradeInput.getItems().addAll(
            "A", "A-", "B+", "B", "B-",
            "C+", "C", "C-", "D+", "D", "D-", "F"
        );

        gradeInput.setPromptText("Letter grade");

        Button addButton = new Button("Add Class");
        Button removeButton = new Button("Remove Class");
        Button calculateButton = new Button("Calculate GPA");
        Button resetButton = new Button("Reset Program");
        Button exitButton = new Button("Exit");

        addButton.setOnAction(e -> addClass());
        removeButton.setOnAction(e -> removeClass());
        calculateButton.setOnAction(e -> displayResults());
        resetButton.setOnAction(e -> resetProgram());
        exitButton.setOnAction(e -> stage.close());

        String buttonStyle =
            "-fx-background-color: #4D1979;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 8px;" +
            "-fx-padding: 10px;";

        addButton.setStyle(buttonStyle);
        removeButton.setStyle(buttonStyle);
        calculateButton.setStyle(buttonStyle);
        resetButton.setStyle(buttonStyle);
        exitButton.setStyle(buttonStyle);

        gpaLabel.setStyle(
            "-fx-font-size: 28px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #4D1979;"
        );

        creditsLabel.setStyle("-fx-font-size: 16px;");

        nameInput.setMaxWidth(Double.MAX_VALUE);
        creditInput.setMaxWidth(Double.MAX_VALUE);
        gradeInput.setMaxWidth(Double.MAX_VALUE);

        addButton.setMaxWidth(Double.MAX_VALUE);
        calculateButton.setMaxWidth(Double.MAX_VALUE);

        HBox buttons = new HBox(
            10, removeButton, resetButton, exitButton
        );

        buttons.setAlignment(Pos.CENTER);

        Label classesTitle = new Label("Your Classes");
        classesTitle.setStyle(
            "-fx-font-size: 18px; -fx-font-weight: bold;"
        );

        classList.setPrefHeight(160);
        messageLabel.setWrapText(true);

        VBox layout = new VBox(
            12,
            title,
            subtitle,
            new Label("Class Name"),
            nameInput,
            new Label("Credit Hours"),
            creditInput,
            new Label("Letter Grade"),
            gradeInput,
            addButton,
            classesTitle,
            classList,
            buttons,
            calculateButton,
            gpaLabel,
            creditsLabel,
            messageLabel
        );

        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_CENTER);

        layout.setStyle(
            "-fx-background-color: #F3EDF9;" +
            "-fx-font-family: Arial;"
        );

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 500, 760);

        stage.setTitle("Sophia's GPA Calculator");
        stage.setScene(scene);
        stage.show();
    }

    private void addClass() {

        String name = nameInput.getText().trim();
        String grade = gradeInput.getValue();
        int credits;

        if (name.isEmpty()) {
            messageLabel.setText("Class name cannot be empty.");
            return;
        }

        try {
            credits = Integer.parseInt(
                creditInput.getText().trim()
            );
        } catch (NumberFormatException e) {
            messageLabel.setText("Please enter a whole number.");
            return;
        }

        if (credits <= 0) {
            messageLabel.setText("Credit hours must be positive.");
            return;
        }

        if (grade == null || convertGrade(grade) == -1) {
            messageLabel.setText("Please select a valid grade.");
            return;
        }

        classNames.add(name);
        creditHours.add(credits);
        letterGrades.add(grade);

        displayClasses();
        clearResults();

        messageLabel.setText(
            name + " has been successfully added."
        );

        nameInput.clear();
        creditInput.clear();
        gradeInput.getSelectionModel().clearSelection();
    }

    private void removeClass() {

        int index = classList.getSelectionModel().getSelectedIndex();

        if (index < 0) {
            messageLabel.setText("Please select a class to remove.");
            return;
        }

        String removedClass = classNames.get(index);

        classNames.remove(index);
        creditHours.remove(index);
        letterGrades.remove(index);

        displayClasses();
        clearResults();

        messageLabel.setText(
            removedClass + " has been removed."
        );
    }

    private void displayClasses() {

        classList.getItems().clear();

        for (int i = 0; i < classNames.size(); i++) {

            classList.getItems().add(
                (i + 1) + ". " + classNames.get(i)
                + " | Credits: " + creditHours.get(i)
                + " | Grade: " + letterGrades.get(i)
            );
        }
    }

    private double calculateGPA() {

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 0; i < classNames.size(); i++) {

            double gradePoints = convertGrade(letterGrades.get(i));
            int credits = creditHours.get(i);

            totalPoints += gradePoints * credits;
            totalCredits += credits;
        }

        if (totalCredits == 0) {
            return 0;
        }

        return totalPoints / totalCredits;
    }

    private int calculateTotalCredits() {

        int totalCredits = 0;

        for (int credits : creditHours) {
            totalCredits += credits;
        }

        return totalCredits;
    }

    private void displayResults() {

        if (classNames.isEmpty()) {
            messageLabel.setText(
                "Add classes before calculating GPA."
            );
            return;
        }

        gpaLabel.setText(
            String.format("Semester GPA: %.2f", calculateGPA())
        );

        creditsLabel.setText(
            "Total credits: " + calculateTotalCredits()
        );

        messageLabel.setText(
            "Total classes: " + classNames.size()
        );
    }

    private void clearResults() {
        gpaLabel.setText("Semester GPA: --");
        creditsLabel.setText(
            "Total credits: " + calculateTotalCredits()
        );
    }

    private void resetProgram() {

        classNames.clear();
        creditHours.clear();
        letterGrades.clear();

        classList.getItems().clear();

        nameInput.clear();
        creditInput.clear();
        gradeInput.getSelectionModel().clearSelection();

        clearResults();

        messageLabel.setText("Program has reset.");
    }

    private double convertGrade(String grade) {

        return switch (grade) {
            case "A" -> 4.0;
            case "A-" -> 3.7;
            case "B+" -> 3.3;
            case "B" -> 3.0;
            case "B-" -> 2.7;
            case "C+" -> 2.3;
            case "C" -> 2.0;
            case "C-" -> 1.7;
            case "D+" -> 1.3;
            case "D" -> 1.0;
            case "D-" -> 0.7;
            case "F" -> 0.0;
            default -> -1;
        };
    }
}
