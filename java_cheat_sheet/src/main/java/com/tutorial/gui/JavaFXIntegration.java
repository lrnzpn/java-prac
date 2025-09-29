package com.tutorial.gui;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 * This class demonstrates JavaFX for modern GUI development.
 * It covers creating windows, adding components, and handling events.
 * 
 * Note: To run this class, you need to have JavaFX installed and configured.
 * For Java 11+, you need to add JavaFX modules to your module path.
 */
public class JavaFXIntegration extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage) {
        // Set up the primary stage (window)
        primaryStage.setTitle("JavaFX Demo");
        
        // Create a tab pane to demonstrate different features
        TabPane tabPane = new TabPane();
        
        // Add tabs
        tabPane.getTabs().add(createBasicControlsTab());
        tabPane.getTabs().add(createLayoutsTab());
        tabPane.getTabs().add(createEventsTab());
        tabPane.getTabs().add(createStylingTab());
        
        // Create the scene
        Scene scene = new Scene(tabPane, 800, 600);
        
        // Set the scene and show the stage
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    /**
     * Creates a tab demonstrating basic JavaFX controls
     */
    private Tab createBasicControlsTab() {
        Tab tab = new Tab("Basic Controls");
        tab.setClosable(false);
        
        // Create a grid pane for organizing controls
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);
        
        // Labels
        Label titleLabel = new Label("JavaFX Basic Controls");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        grid.add(titleLabel, 0, 0, 2, 1);
        
        // Text fields
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        grid.add(nameLabel, 0, 1);
        grid.add(nameField, 1, 1);
        
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        grid.add(emailLabel, 0, 2);
        grid.add(emailField, 1, 2);
        
        // Password field
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        grid.add(passwordLabel, 0, 3);
        grid.add(passwordField, 1, 3);
        
        // Checkbox
        CheckBox subscribeCheckbox = new CheckBox("Subscribe to newsletter");
        grid.add(subscribeCheckbox, 0, 4, 2, 1);
        
        // Radio buttons
        Label genderLabel = new Label("Gender:");
        grid.add(genderLabel, 0, 5);
        
        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton maleRadio = new RadioButton("Male");
        maleRadio.setToggleGroup(genderGroup);
        RadioButton femaleRadio = new RadioButton("Female");
        femaleRadio.setToggleGroup(genderGroup);
        RadioButton otherRadio = new RadioButton("Other");
        otherRadio.setToggleGroup(genderGroup);
        
        HBox radioBox = new HBox(10, maleRadio, femaleRadio, otherRadio);
        grid.add(radioBox, 1, 5);
        
        // ComboBox (dropdown)
        Label countryLabel = new Label("Country:");
        ComboBox<String> countryComboBox = new ComboBox<>();
        countryComboBox.getItems().addAll("USA", "Canada", "UK", "Australia", "Germany", "Japan");
        countryComboBox.setPromptText("Select a country");
        grid.add(countryLabel, 0, 6);
        grid.add(countryComboBox, 1, 6);
        
        // Slider
        Label ageLabel = new Label("Age:");
        Slider ageSlider = new Slider(0, 100, 25);
        ageSlider.setShowTickLabels(true);
        ageSlider.setShowTickMarks(true);
        ageSlider.setMajorTickUnit(25);
        ageSlider.setMinorTickCount(5);
        ageSlider.setBlockIncrement(5);
        grid.add(ageLabel, 0, 7);
        grid.add(ageSlider, 1, 7);
        
        // DatePicker
        Label birthDateLabel = new Label("Birth Date:");
        DatePicker birthDatePicker = new DatePicker();
        grid.add(birthDateLabel, 0, 8);
        grid.add(birthDatePicker, 1, 8);
        
        // TextArea
        Label commentsLabel = new Label("Comments:");
        TextArea commentsArea = new TextArea();
        commentsArea.setPrefRowCount(3);
        grid.add(commentsLabel, 0, 9);
        grid.add(commentsArea, 1, 9);
        
        // Buttons
        Button submitButton = new Button("Submit");
        Button clearButton = new Button("Clear");
        HBox buttonBox = new HBox(10, submitButton, clearButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        grid.add(buttonBox, 1, 10);
        
        // Set the content of the tab
        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);
        tab.setContent(scrollPane);
        
        return tab;
    }
    
    /**
     * Creates a tab demonstrating JavaFX layouts
     */
    private Tab createLayoutsTab() {
        Tab tab = new Tab("Layouts");
        tab.setClosable(false);
        
        // Create a tab pane for different layouts
        TabPane layoutsTabPane = new TabPane();
        
        // 1. HBox Layout
        Tab hboxTab = new Tab("HBox");
        HBox hbox = new HBox(10); // 10px spacing
        hbox.setPadding(new Insets(15));
        hbox.setStyle("-fx-background-color: #f0f0f0;");
        
        for (int i = 1; i <= 5; i++) {
            Button button = new Button("Button " + i);
            hbox.getChildren().add(button);
        }
        
        hboxTab.setContent(hbox);
        layoutsTabPane.getTabs().add(hboxTab);
        
        // 2. VBox Layout
        Tab vboxTab = new Tab("VBox");
        VBox vbox = new VBox(10); // 10px spacing
        vbox.setPadding(new Insets(15));
        vbox.setStyle("-fx-background-color: #f0f0f0;");
        
        for (int i = 1; i <= 5; i++) {
            Button button = new Button("Button " + i);
            vbox.getChildren().add(button);
        }
        
        vboxTab.setContent(vbox);
        layoutsTabPane.getTabs().add(vboxTab);
        
        // 3. BorderPane Layout
        Tab borderPaneTab = new Tab("BorderPane");
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(15));
        borderPane.setStyle("-fx-background-color: #f0f0f0;");
        
        borderPane.setTop(new Button("Top"));
        borderPane.setBottom(new Button("Bottom"));
        borderPane.setLeft(new Button("Left"));
        borderPane.setRight(new Button("Right"));
        borderPane.setCenter(new Button("Center"));
        
        // Set alignment and margins
        BorderPane.setAlignment(borderPane.getTop(), Pos.CENTER);
        BorderPane.setAlignment(borderPane.getBottom(), Pos.CENTER);
        BorderPane.setMargin(borderPane.getTop(), new Insets(0, 0, 10, 0));
        BorderPane.setMargin(borderPane.getBottom(), new Insets(10, 0, 0, 0));
        BorderPane.setMargin(borderPane.getLeft(), new Insets(0, 10, 0, 0));
        BorderPane.setMargin(borderPane.getRight(), new Insets(0, 0, 0, 10));
        
        borderPaneTab.setContent(borderPane);
        layoutsTabPane.getTabs().add(borderPaneTab);
        
        // 4. GridPane Layout
        Tab gridPaneTab = new Tab("GridPane");
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(15));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setStyle("-fx-background-color: #f0f0f0;");
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Button button = new Button("Button " + (i * 3 + j + 1));
                gridPane.add(button, j, i);
            }
        }
        
        gridPaneTab.setContent(gridPane);
        layoutsTabPane.getTabs().add(gridPaneTab);
        
        // 5. FlowPane Layout
        Tab flowPaneTab = new Tab("FlowPane");
        FlowPane flowPane = new FlowPane();
        flowPane.setPadding(new Insets(15));
        flowPane.setHgap(10);
        flowPane.setVgap(10);
        flowPane.setStyle("-fx-background-color: #f0f0f0;");
        
        for (int i = 1; i <= 15; i++) {
            Button button = new Button("Button " + i);
            flowPane.getChildren().add(button);
        }
        
        flowPaneTab.setContent(flowPane);
        layoutsTabPane.getTabs().add(flowPaneTab);
        
        // 6. StackPane Layout
        Tab stackPaneTab = new Tab("StackPane");
        StackPane stackPane = new StackPane();
        stackPane.setPadding(new Insets(15));
        stackPane.setStyle("-fx-background-color: #f0f0f0;");
        
        // Add rectangles of different sizes and colors
        for (int i = 0; i < 5; i++) {
            javafx.scene.shape.Rectangle rect = new javafx.scene.shape.Rectangle(
                    300 - i * 50, 200 - i * 30);
            rect.setFill(Color.rgb(50 + i * 40, 50 + i * 10, 150 - i * 20, 0.7));
            stackPane.getChildren().add(rect);
        }
        
        // Add a label on top
        Label stackLabel = new Label("Stacked Elements");
        stackLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        stackLabel.setTextFill(Color.WHITE);
        stackPane.getChildren().add(stackLabel);
        
        stackPaneTab.setContent(stackPane);
        layoutsTabPane.getTabs().add(stackPaneTab);
        
        // Set the content of the main tab
        tab.setContent(layoutsTabPane);
        
        return tab;
    }
    
    /**
     * Creates a tab demonstrating JavaFX event handling
     */
    private Tab createEventsTab() {
        Tab tab = new Tab("Events");
        tab.setClosable(false);
        
        // Create a VBox as the main container
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("JavaFX Event Handling");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        vbox.getChildren().add(titleLabel);
        
        // 1. Button Click Event
        HBox buttonEventBox = new HBox(10);
        Button clickMeButton = new Button("Click Me");
        Label buttonResultLabel = new Label("Button not clicked yet");
        
        // Add event handler
        clickMeButton.setOnAction(event -> {
            buttonResultLabel.setText("Button clicked at " + java.time.LocalTime.now());
        });
        
        buttonEventBox.getChildren().addAll(clickMeButton, buttonResultLabel);
        vbox.getChildren().add(createSectionBox("Button Click Event", buttonEventBox));
        
        // 2. Text Input Events
        HBox textEventBox = new HBox(10);
        TextField textField = new TextField();
        Label textResultLabel = new Label("No text entered");
        
        // Add event handlers
        textField.setOnKeyReleased(event -> {
            textResultLabel.setText("Current text: " + textField.getText());
        });
        
        textField.setOnAction(event -> {
            textResultLabel.setText("You submitted: " + textField.getText());
        });
        
        textEventBox.getChildren().addAll(new Label("Enter text:"), textField, textResultLabel);
        vbox.getChildren().add(createSectionBox("Text Input Events", textEventBox));
        
        // 3. Mouse Events
        Pane mouseEventPane = new Pane();
        mouseEventPane.setPrefSize(300, 150);
        mouseEventPane.setStyle("-fx-background-color: #e0e0e0;");
        Label mousePositionLabel = new Label("Move mouse over the area");
        
        // Add event handlers
        mouseEventPane.setOnMouseMoved(event -> {
            mousePositionLabel.setText(
                    String.format("Mouse position: (%.1f, %.1f)", event.getX(), event.getY()));
        });
        
        mouseEventPane.setOnMouseClicked(event -> {
            String clickType = event.getClickCount() == 1 ? "Single" : "Double";
            String button = event.getButton().toString();
            mousePositionLabel.setText(
                    String.format("%s %s-click at (%.1f, %.1f)", 
                            clickType, button, event.getX(), event.getY()));
        });
        
        VBox mouseEventBox = new VBox(10, mouseEventPane, mousePositionLabel);
        vbox.getChildren().add(createSectionBox("Mouse Events", mouseEventBox));
        
        // 4. Checkbox and Radio Button Events
        VBox selectionEventBox = new VBox(10);
        
        // Checkbox
        CheckBox checkbox = new CheckBox("Enable feature");
        Label checkboxResultLabel = new Label("Feature is disabled");
        
        checkbox.setOnAction(event -> {
            checkboxResultLabel.setText("Feature is " + 
                    (checkbox.isSelected() ? "enabled" : "disabled"));
        });
        
        // Radio buttons
        ToggleGroup toggleGroup = new ToggleGroup();
        RadioButton option1 = new RadioButton("Option 1");
        option1.setToggleGroup(toggleGroup);
        RadioButton option2 = new RadioButton("Option 2");
        option2.setToggleGroup(toggleGroup);
        RadioButton option3 = new RadioButton("Option 3");
        option3.setToggleGroup(toggleGroup);
        
        Label radioResultLabel = new Label("No option selected");
        
        toggleGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                RadioButton selected = (RadioButton) newValue;
                radioResultLabel.setText("Selected: " + selected.getText());
            } else {
                radioResultLabel.setText("No option selected");
            }
        });
        
        HBox radioBox = new HBox(10, option1, option2, option3);
        
        selectionEventBox.getChildren().addAll(
                checkbox, checkboxResultLabel,
                new Label("Select an option:"), radioBox, radioResultLabel);
        
        vbox.getChildren().add(createSectionBox("Selection Events", selectionEventBox));
        
        // Set the content of the tab
        ScrollPane scrollPane = new ScrollPane(vbox);
        scrollPane.setFitToWidth(true);
        tab.setContent(scrollPane);
        
        return tab;
    }
    
    /**
     * Creates a tab demonstrating JavaFX styling
     */
    private Tab createStylingTab() {
        Tab tab = new Tab("Styling");
        tab.setClosable(false);
        
        // Create a VBox as the main container
        VBox vbox = new VBox(20);
        vbox.setPadding(new Insets(20));
        
        // Title
        Label titleLabel = new Label("JavaFX Styling");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        vbox.getChildren().add(titleLabel);
        
        // 1. Inline Styling
        Button inlineStyledButton = new Button("Inline Styled Button");
        inlineStyledButton.setStyle(
                "-fx-background-color: #4CAF50; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 14px; " +
                "-fx-padding: 10px 20px; " +
                "-fx-border-radius: 5px;");
        
        vbox.getChildren().add(createSectionBox("Inline Styling", inlineStyledButton));
        
        // 2. Using CSS Classes
        VBox cssClassBox = new VBox(10);
        
        Button primaryButton = new Button("Primary Button");
        primaryButton.getStyleClass().add("primary-button");
        
        Button secondaryButton = new Button("Secondary Button");
        secondaryButton.getStyleClass().add("secondary-button");
        
        Button dangerButton = new Button("Danger Button");
        dangerButton.getStyleClass().add("danger-button");
        
        // Add CSS to the scene
        String css = 
                ".primary-button { " +
                "    -fx-background-color: #2196F3; " +
                "    -fx-text-fill: white; " +
                "    -fx-font-size: 14px; " +
                "    -fx-padding: 8px 16px; " +
                "    -fx-border-radius: 4px; " +
                "} " +
                ".secondary-button { " +
                "    -fx-background-color: #9E9E9E; " +
                "    -fx-text-fill: white; " +
                "    -fx-font-size: 14px; " +
                "    -fx-padding: 8px 16px; " +
                "    -fx-border-radius: 4px; " +
                "} " +
                ".danger-button { " +
                "    -fx-background-color: #F44336; " +
                "    -fx-text-fill: white; " +
                "    -fx-font-size: 14px; " +
                "    -fx-padding: 8px 16px; " +
                "    -fx-border-radius: 4px; " +
                "} ";
        
        cssClassBox.getChildren().addAll(
                new Label("Buttons styled with CSS classes:"),
                primaryButton, secondaryButton, dangerButton);
        
        vbox.getChildren().add(createSectionBox("CSS Classes", cssClassBox));
        
        // 3. Programmatic Styling
        VBox programmaticBox = new VBox(10);
        
        Button programButton = new Button("Styled Programmatically");
        programButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        programButton.setTextFill(Color.WHITE);
        programButton.setBackground(new Background(
                new BackgroundFill(Color.DARKBLUE, new CornerRadii(5), Insets.EMPTY)));
        programButton.setPadding(new Insets(10, 20, 10, 20));
        
        Label styledLabel = new Label("This label is styled programmatically");
        styledLabel.setFont(Font.font("Verdana", FontWeight.NORMAL, 16));
        styledLabel.setTextFill(Color.DARKRED);
        styledLabel.setBackground(new Background(
                new BackgroundFill(Color.LIGHTYELLOW, CornerRadii.EMPTY, Insets.EMPTY)));
        styledLabel.setPadding(new Insets(5, 10, 5, 10));
        styledLabel.setBorder(new Border(new BorderStroke(
                Color.DARKRED, BorderStrokeStyle.DASHED, CornerRadii.EMPTY, BorderWidths.DEFAULT)));
        
        programmaticBox.getChildren().addAll(programButton, styledLabel);
        
        vbox.getChildren().add(createSectionBox("Programmatic Styling", programmaticBox));
        
        // Set the content of the tab
        ScrollPane scrollPane = new ScrollPane(vbox);
        scrollPane.setFitToWidth(true);
        
        // Apply the CSS to the scroll pane
        scrollPane.getStylesheets().add(
                "data:text/css," + css.replace(" ", "%20"));
        
        tab.setContent(scrollPane);
        
        return tab;
    }
    
    /**
     * Helper method to create a section box with a title
     */
    private VBox createSectionBox(String title, javafx.scene.Node content) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #f8f8f8; -fx-border-color: #ddd; -fx-border-radius: 5;");
        
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        
        box.getChildren().addAll(titleLabel, content);
        return box;
    }
}
