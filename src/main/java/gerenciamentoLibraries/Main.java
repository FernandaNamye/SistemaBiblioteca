package gerenciamentoLibraries;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@SpringBootApplication(scanBasePackages = "gerenciamentoLibraries")
public class Main extends Application {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() {

        springContext = new SpringApplicationBuilder(Main.class)
                .web(org.springframework.boot.WebApplicationType.NONE)
                .run();
    }

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));


        loader.setControllerFactory(springContext::getBean);

        Parent root = loader.load();
        Scene scene = new Scene(root);

        stage.setTitle("Namye's Library System - Login");
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/imagens/Logo2.0.png")));
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {

        springContext.close();
    }


    public static void main(String[] args) {


        Application.launch(Main.class, args);
    }
}