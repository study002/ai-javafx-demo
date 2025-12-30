package com.example.aisystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * 这是一个由 AI 辅助生成的 View 层代码。
 * 对应报告中的 Prompt: "使用 BorderPane，左侧 VBox 放置按钮，中间 TableView 展示数据"
 */
public class MainView extends BorderPane {

    private TableView<Student> table;
    private Button btnAdd;
    private Button btnDelete;

    // 输入框组件（为了简单起见，放在主界面下方）
    private TextField txtName;
    private TextField txtMajor;
    private TextField txtEmail;

    public MainView() {
        initUI();
    }

    private void initUI() {
        // --- Top: 标题 ---
        Label titleLabel = new Label("AI 辅助设计的学生管理系统");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        HBox topBox = new HBox(titleLabel);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(15));
        this.setTop(topBox);

        // --- Left: 功能按钮区 ---
        VBox leftMenu = new VBox(15);
        leftMenu.setPadding(new Insets(20));
        leftMenu.setStyle("-fx-background-color: #f0f0f0;");
        leftMenu.setPrefWidth(150);

        btnAdd = new Button("添加学生");
        btnDelete = new Button("删除选中");

        // 让按钮宽度填满
        btnAdd.setMaxWidth(Double.MAX_VALUE);
        btnDelete.setMaxWidth(Double.MAX_VALUE);

        leftMenu.getChildren().addAll(new Label("操作菜单"), btnAdd, btnDelete);
        this.setLeft(leftMenu);

        // --- Center: 数据表格 ---
        table = new TableView<>();
        // 注意：这里的 PropertyValueFactory 必须匹配 Student 类的字段名
        TableColumn<Student, String> colId = new TableColumn<>("学号");
        colId.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));

        TableColumn<Student, String> colName = new TableColumn<>("姓名");
        colName.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));

        TableColumn<Student, String> colMajor = new TableColumn<>("专业");
        colMajor.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getMajor()));

        TableColumn<Student, String> colEmail = new TableColumn<>("邮箱");
        colEmail.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));

        table.getColumns().addAll(colId, colName, colMajor, colEmail);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // 列宽自适应

        this.setCenter(table);

        // --- Bottom: 简易录入区 (AI 建议增加的部分) ---
        HBox bottomBox = new HBox(10);
        bottomBox.setPadding(new Insets(10));
        bottomBox.setAlignment(Pos.CENTER_LEFT);

        txtName = new TextField(); txtName.setPromptText("姓名");
        txtMajor = new TextField(); txtMajor.setPromptText("专业");
        txtEmail = new TextField(); txtEmail.setPromptText("邮箱");

        bottomBox.getChildren().addAll(new Label("新学生信息:"), txtName, txtMajor, txtEmail);
        this.setBottom(bottomBox);
    }

    // --- Getters 供 Controller 调用 ---
    public TableView<Student> getTable() { return table; }
    public Button getBtnAdd() { return btnAdd; }
    public Button getBtnDelete() { return btnDelete; }
    public String getInputName() { return txtName.getText(); }
    public String getInputMajor() { return txtMajor.getText(); }
    public String getInputEmail() { return txtEmail.getText(); }

    public void clearInputs() {
        txtName.clear();
        txtMajor.clear();
        txtEmail.clear();
    }
}