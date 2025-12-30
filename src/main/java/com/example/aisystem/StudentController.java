package com.example.aisystem;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.util.UUID;

public class StudentController {

    private final MainView view;
    private final ObservableList<Student> studentData;

    public StudentController(MainView view) {
        this.view = view;
        this.studentData = FXCollections.observableArrayList();

        // 初始化一些模拟数据
        studentData.add(new Student("1001", "张三", "计算机科学", "zhang@example.com"));
        studentData.add(new Student("1002", "李四", "软件工程", "li@example.com"));

        // 绑定数据源
        view.getTable().setItems(studentData);

        // 绑定事件监听
        attachEvents();
    }

    private void attachEvents() {
        // 1. 添加按钮事件
        view.getBtnAdd().setOnAction(e -> handleAddStudent());

        // 2. 删除按钮事件
        view.getBtnDelete().setOnAction(e -> handleDeleteStudent());
    }

    private void handleAddStudent() {
        String name = view.getInputName();
        String major = view.getInputMajor();
        String email = view.getInputEmail();

        if (name.isEmpty() || major.isEmpty()) {
            showAlert("输入错误", "姓名和专业不能为空！");
            return;
        }

        // 模拟生成 ID
        String newId = String.valueOf(1000 + studentData.size() + 1);
        Student newStudent = new Student(newId, name, major, email);

        studentData.add(newStudent);
        view.clearInputs();
        System.out.println("成功添加学生: " + name);
    }

    private void handleDeleteStudent() {
        Student selected = view.getTable().getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("操作提示", "请先在表格中选择一名学生。");
            return;
        }
        studentData.remove(selected);
        System.out.println("删除学生: " + selected.getName());
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}