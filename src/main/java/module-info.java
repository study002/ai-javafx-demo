module com.example.aisystem {
    // 需要 JavaFX 控件库
    requires javafx.controls;

    // 需要 Lombok (static 表示编译时需要，运行时不需要)
    requires static lombok;

    // 开放权限：允许 JavaFX 画图时访问你的代码，允许表格读取你的 Student 类
    opens com.example.aisystem to javafx.graphics, javafx.base;
}