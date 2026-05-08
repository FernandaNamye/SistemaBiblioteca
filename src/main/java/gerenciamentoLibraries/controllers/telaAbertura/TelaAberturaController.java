package gerenciamentoLibraries.controllers.telaAbertura;

import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.util.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;



@Component
public class TelaAberturaController {

    @Autowired
    private ApplicationContext springContext;

    @FXML
    private BorderPane rootPane;

    private Node dashboardOriginal;
    @FXML private ImageView ursinhoView;

    @FXML
    public void initialize() {

        Platform.runLater(() -> {
            this.dashboardOriginal = rootPane.getCenter();
            System.out.println("Dashboard inicial salvo com sucesso.");
        });

        TranslateTransition transition = new TranslateTransition(Duration.seconds(2), ursinhoView);
        transition.setByY(-30);
        transition.setCycleCount(Animation.INDEFINITE);
        transition.setAutoReverse(true);
        transition.play();
    }


    public void trocarView(String fxml) {
        try {

            if (fxml == null || fxml.isEmpty()) {
                if (dashboardOriginal != null) {
                    rootPane.setCenter(dashboardOriginal);
                }
                return;
            }


            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            loader.setControllerFactory(springContext::getBean);
            Node novoConteudo = loader.load();


            rootPane.setCenter(novoConteudo);

        } catch (Exception e) {
            System.err.println("Erro ao carregar a view: " + fxml);
            e.printStackTrace();
        }
    }



    @FXML
    void handleInicio(ActionEvent event) {

        trocarView(null);
    }

    @FXML
    void adicionarObra(ActionEvent event) {
        trocarView("/TelaprincipalLibrary.fxml");
    }

    @FXML
    void mostrarAcervo(ActionEvent event) {
        trocarView("/telaConsulta.fxml");
    }

    @FXML
    void handleEmprestimos(ActionEvent event) {
        trocarView("/consultarEmprestimos.fxml");
    }

    @FXML
    void handleEmprestarObra(ActionEvent event) {
        trocarView("/telaEmpréstimoCadastro.fxml");
    }

    @FXML
    void handleCadastrarLeitores(ActionEvent event) {
        trocarView("/telaCadastroLeitor.fxml");

        System.out.println("Navegação para Cadastro de Leitores...");
    }

    @FXML
    void sairSistema(ActionEvent event) {
        System.exit(0);
    }
}