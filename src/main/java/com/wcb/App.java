package com.wcb;
import com.wcb.models.ViewsModel;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage){
        ViewsModel.getInstance().getViewsFactory().showView("fxml/login.fxml", "Login");
    }

    public static void main(String[] args) {
        launch();
    }
}