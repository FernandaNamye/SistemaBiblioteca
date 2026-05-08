package gerenciamentoLibraries.controllers.acervo;

import gerenciamentoLibraries.controllers.telaAbertura.TelaAberturaController;
import gerenciamentoLibraries.data.RepositoryAcervo;
import gerenciamentoLibraries.domain.Acervo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TelaprincipalLibraryController {

    @Autowired
    private RepositoryAcervo repositoryAcervo;
    @Autowired
    @Lazy
    private TelaAberturaController telaAberturaController;


    @FXML
    private TextField txtNomeObra;

    @FXML
    private TextField txtIdioma;

    @FXML
    private TextField txtNomeAutor;

    @FXML
    private TextField txtGenero;

    @FXML
    private TextField txtEditora;

    @FXML
    private TextField txtDataCriacao;

    @FXML
    private TextField txtIsbn;

    @FXML
    private TextField txtDataAtualizacao;

    @FXML
    private TextArea txtSinopse;

    @FXML
    private Button btnSalvar;

    @FXML
    public void initialize() {
        System.out.println("Formulário de Nova Obra pronto para uso.");
    }

    @FXML
    void salvarObra(ActionEvent event) {

        String nome = txtNomeObra.getText();
        String autor = txtNomeAutor.getText();
        String isbn = txtIsbn.getText();
        String idioma = txtIdioma.getText();
        String genero = txtGenero.getText();
        String editora = txtEditora.getText();
        String sinopse = txtSinopse.getText();


        if (nome == null || nome.isEmpty() || autor == null || autor.isEmpty()) {
            System.out.println("Erro: Nome e Autor são obrigatórios!");
            return;
        }

        try {

            Acervo novaObra = new Acervo();
            novaObra.setNomeObra(nome);
            novaObra.setNomeAutor(autor);
            novaObra.setRegistro(isbn);
            novaObra.setIdioma(idioma);
            novaObra.setGenero(genero);
            novaObra.setEditora(editora);
            novaObra.setSinopse(sinopse);


            novaObra.setDataCriacao(LocalDateTime.now());
            novaObra.setStatusItem(Acervo.StatusItem.DISPONIVEL);


            repositoryAcervo.save(novaObra);

            System.out.println("Sucesso: Obra '" + nome + "' salva no banco de acervo!");


            limparCampos();

        } catch (Exception e) {
            System.err.println("Erro ao salvar no banco de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void excluirObra(ActionEvent event) {
        System.out.println("Botão excluir clicado!");
    }

    private void limparCampos() {

        if (txtNomeObra != null) txtNomeObra.clear();
        if (txtNomeAutor != null) txtNomeAutor.clear();
        if (txtIdioma != null) txtIdioma.clear();
        if (txtGenero != null) txtGenero.clear();
        if (txtEditora != null) txtEditora.clear();
        if (txtDataCriacao != null) txtDataCriacao.clear();
        if (txtIsbn != null) txtIsbn.clear();
        if (txtDataAtualizacao != null) txtDataAtualizacao.clear();
        if (txtSinopse != null) txtSinopse.clear();

        System.out.println("Campos limpos com sucesso.");
    }
}