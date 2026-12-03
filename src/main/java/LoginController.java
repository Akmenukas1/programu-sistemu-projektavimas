import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    @FXML
    private Button userButton;

    @FXML
    private void loadMain() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));
        Parent root = loader.load();

        Stage newStage = new Stage();
        newStage.setTitle("Sistema");
        newStage.setScene(new Scene(root));

        newStage.show();

        Stage loginStage = (Stage) userButton.getScene().getWindow();
        loginStage.close();
    }

    @FXML
    private void user1() throws IOException {
        User user1 = new User();
        user1.setId(1);
        Session.setCurrentUser(user1);
        loadMain();
    }
    @FXML
    private void user2() throws IOException {
        User user2 = new User();
        user2.setId(2);
        Session.setCurrentUser(user2);
        loadMain();
    }


}
