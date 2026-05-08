package gerenciamentoLibraries.controllers.auth;
import gerenciamentoLibraries.data.RepositoryUser;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.stage.Stage;
import org.springframework.context.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;
import javafx.scene.control.TextField;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component

public class LoginSceneController {

    @Autowired
    private RepositoryUser repositoryUser;

    @Autowired
    private ApplicationContext springContext;

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    public void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();

        boolean autorizado = repositoryUser.findByUsernameAndPassword(username, password).isPresent();

        if (autorizado) {
            System.out.println("Login efetuado!");
            trocarParaTelaPrincipal();
        } else {
            System.out.println("Acesso Negado: Usuário ou senha incorretos.");

        }
    }

    private void trocarParaTelaPrincipal() {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/telaAberturaLibrary.fxml"));
            loader.setControllerFactory(springContext::getBean);
            Parent root = loader.load();


            Stage stage;
            if (txtUsername.getScene() != null) {
                stage = (Stage) txtUsername.getScene().getWindow();
            } else {

                stage = (Stage) txtPassword.getScene().getWindow();
            }

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Biblioteca Portugal - Dashboard");
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erro ao carregar a tela principal.");
        }
    }


}
