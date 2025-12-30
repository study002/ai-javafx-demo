package com.example.aisystem;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // 1. 创建 View
        MainView mainView = new MainView();

        // 2. 创建 Controller (Logic 绑定到 View)
        new StudentController(mainView);

        // 3. 构建 Scene
        Scene scene = new Scene(mainView, 800, 600);

        // 4. 展示 Stage
        stage.setTitle("AI 辅助程序设计实验 - 学生管理系统");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}