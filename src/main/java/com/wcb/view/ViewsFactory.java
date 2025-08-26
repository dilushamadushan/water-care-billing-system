package com.wcb.view;

import com.wcb.App;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewsFactory {

        public void showView(String viewPath, String title) {
            try {
                FXMLLoader loader = new FXMLLoader(App.class.getResource(viewPath));
                Scene scene = new Scene(loader.load());

                Stage stage = new Stage();
                stage.setTitle(title);
                stage.setScene(scene);
                stage.show();

            } catch (IOException e) {
                System.err.println("Error loading view: " + viewPath);
                e.printStackTrace();
            }
        }
}
