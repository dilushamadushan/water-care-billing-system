module com.wcb {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.wcb.fxml to javafx.fxml;
    exports com.wcb;
    exports com.wcb.controller;
    opens com.wcb.controller to javafx.fxml;
}