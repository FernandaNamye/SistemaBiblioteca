package gerenciamentoLibraries.controllers.acervo;

import gerenciamentoLibraries.controllers.telaAbertura.TelaAberturaController;
import gerenciamentoLibraries.data.RepositoryAcervo;
import gerenciamentoLibraries.domain.Acervo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConsultaAcervoController {

    @Autowired
    private RepositoryAcervo repositoryAcervo;

    @Autowired
    @Lazy
    private TelaAberturaController telaAberturaController;

    @FXML private TableView<Acervo> tabelaAcervo;
    @FXML private TableColumn<Acervo, String> colNomeObra;
    @FXML private TableColumn<Acervo, String> colNomeAutor;
    @FXML private TableColumn<Acervo, String> colEditora;
    @FXML private TableColumn<Acervo, String> colIsbn;
    @FXML private TableColumn<Acervo, String> colGenero;
    @FXML private TableColumn<Acervo, String> colIdioma;

    @FXML private TextField txtBusca;

    @FXML
    public void initialize() {
        colNomeObra.setCellValueFactory(new PropertyValueFactory<>("nomeObra"));
        colNomeAutor.setCellValueFactory(new PropertyValueFactory<>("nomeAutor"));
        colEditora.setCellValueFactory(new PropertyValueFactory<>("editora"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("registro"));
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));
        colIdioma.setCellValueFactory(new PropertyValueFactory<>("idioma"));

        atualizarTabela();
    }

    private void atualizarTabela() {
        List<Acervo> lista = repositoryAcervo.findAll();
        ObservableList<Acervo> dados = FXCollections.observableArrayList(lista);
        tabelaAcervo.setItems(dados);
    }





    @FXML
    void handleInicio(ActionEvent event) {
        telaAberturaController.trocarView("/telaAberturaLibrary.fxml");
    }

    @FXML
    void handleConsultar(ActionEvent event) {

        System.out.println("Já estamos na consulta de acervo.");
    }

    @FXML
    void handleEmprestimos(ActionEvent event) {
        telaAberturaController.trocarView("/consultarEmprestimos.fxml");
    }

    @FXML
    void handleNovaObra(ActionEvent event) {
        telaAberturaController.trocarView("/TelaprincipalLibrary.fxml");
    }



    @FXML
    void handleBuscar(ActionEvent event) {
        String termo = txtBusca.getText();

        if (termo == null || termo.isBlank()) {
            atualizarTabela();
        } else {

            List<Acervo> filtrados = repositoryAcervo.findByNomeObraContainingIgnoreCaseOrRegistroContainingIgnoreCaseOrNomeAutorContainingIgnoreCase(
                    termo, termo, termo
            );

            tabelaAcervo.setItems(FXCollections.observableArrayList(filtrados));
        }
    }
    @FXML
    void handleExcluir(ActionEvent event) {
        Acervo selecionado = tabelaAcervo.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            repositoryAcervo.delete(selecionado);
            tabelaAcervo.getItems().remove(selecionado);
            System.out.println("Obra excluída: " + selecionado.getNomeObra());
        } else {
            System.out.println("Nenhuma obra selecionada para excluir.");
        }
    }
}