module com.example.di_helpndoc_littledumbduck {
    requires javafx.controls;
    requires javafx.fxml;

    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;

    opens com.example.di_helpndoc_littledumbduck to javafx.fxml;
    exports com.example.di_helpndoc_littledumbduck;
    exports com.example.di_helpndoc_littledumbduck.model;
}
