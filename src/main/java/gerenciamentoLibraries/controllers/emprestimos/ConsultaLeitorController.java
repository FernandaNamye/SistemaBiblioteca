package gerenciamentoLibraries.controllers.emprestimos;

import gerenciamentoLibraries.data.RepositoryLeitor;
import gerenciamentoLibraries.domain.CadastroLeitor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ConsultaLeitorController {

    @Autowired
    private RepositoryLeitor repositoryLeitor;

    @FXML
    private TableView<CadastroLeitor> tabelaLeitores;

    @FXML
    private TableColumn<CadastroLeitor, Long> colId;
    @FXML
    private TableColumn<CadastroLeitor, String> colNome;
    @FXML
    private TableColumn<CadastroLeitor, String> colTelefone;
    @FXML
    private TableColumn<CadastroLeitor, String> colEmail;
    @FXML
    private TableColumn<CadastroLeitor, LocalDateTime> colData;

    private ObservableList<CadastroLeitor> listaLeitores = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colData.setCellValueFactory(new PropertyValueFactory<>("dataCadastro"));

        atualizarTabela();
    }

    public void atualizarTabela() {
        if (repositoryLeitor != null) {
            listaLeitores.clear();
            List<CadastroLeitor> todos = repositoryLeitor.findAll();
            listaLeitores.addAll(todos);
            tabelaLeitores.setItems(listaLeitores);
        }
    }
}
