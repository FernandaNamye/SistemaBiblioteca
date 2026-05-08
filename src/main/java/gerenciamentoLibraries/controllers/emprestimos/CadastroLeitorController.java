package gerenciamentoLibraries.controllers.emprestimos;

import gerenciamentoLibraries.data.RepositoryLeitor;
import gerenciamentoLibraries.domain.CadastroLeitor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class CadastroLeitorController {

    @Autowired
    private RepositoryLeitor repositoryLeitor;

    @FXML
    private TextField txtNomeLeitor;

    @FXML
    private TextField txtTelefone;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtDataCadastro;

    @FXML
    public void initialize() {

        String dataHoje = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        txtDataCadastro.setText(dataHoje);

        System.out.println("Tela de Cadastro de Leitor inicializada.");
    }

    @FXML
    void salvarLeitor(ActionEvent event) {

        String nome = txtNomeLeitor.getText();
        String telefone = txtTelefone.getText();
        String email = txtEmail.getText();
        String data = txtDataCadastro.getText();



        if (nome.isEmpty() || email.isEmpty()) {
            exibirAlerta("Campos Obrigatórios", "Por favor, preencha o Nome e o E-mail.", Alert.AlertType.WARNING);
            return;
        }

        CadastroLeitor novoLeitor = new CadastroLeitor();
        novoLeitor.setNome(nome);
        novoLeitor.setTelefone(telefone);
        novoLeitor.setEmail(email);
        novoLeitor.setDataCadastro(data);

        repositoryLeitor.save(novoLeitor);

        try {

            System.out.println("Leitor cadastrado: " + nome);


            exibirAlerta("Sucesso", "O leitor " + nome + " foi cadastrado com sucesso!", Alert.AlertType.INFORMATION);
            limparCampos();

        } catch (Exception e) {
            exibirAlerta("Erro", "Ocorreu um erro ao salvar: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void limparCampos() {
        txtNomeLeitor.clear();
        txtTelefone.clear();
        txtEmail.clear();

    }

    private void exibirAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}