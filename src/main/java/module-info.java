module com.ccasais.jfxfinal {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.ccasais.jfxfinal to javafx.fxml;
    exports com.ccasais.jfxfinal;
}