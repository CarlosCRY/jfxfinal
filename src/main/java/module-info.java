module com.ccasais.jfxfinal {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ccasais.jfxfinal to javafx.fxml;
    exports com.ccasais.jfxfinal;
}