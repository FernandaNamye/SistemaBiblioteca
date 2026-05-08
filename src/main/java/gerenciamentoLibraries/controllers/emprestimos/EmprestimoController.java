package gerenciamentoLibraries.controllers.emprestimos;

import gerenciamentoLibraries.controllers.telaAbertura.TelaAberturaController;
import gerenciamentoLibraries.data.RepositoryEmprestimo;
import gerenciamentoLibraries.domain.Emprestimo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmprestimoController {

    @Autowired
    private RepositoryEmprestimo repositoryEmprestimo;

    @Autowired
    @Lazy
    private TelaAberturaController telaAberturaController;

    @FXML private TableView<Emprestimo> tabelaEmprestimos;
    @FXML private TableColumn<Emprestimo, Integer> colLivro;
    @FXML private TableColumn<Emprestimo, String> colUsuario;
    @FXML private TableColumn<Emprestimo, String> colData;
    @FXML private TableColumn<Emprestimo, String> colStatus;
    @FXML private TextField txtBusca;

    private ObservableList<Emprestimo> listaEmprestimos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colLivro.setCellValueFactory(new PropertyValueFactory<>("idLivro"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("nomeLeitor"));
        colData.setCellValueFactory(new PropertyValueFactory<>("dataEmprestimo"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("statusItem"));

        atualizarTabela();
    }

    public void atualizarTabela() {
        try {
            List<Emprestimo> lista = repositoryEmprestimo.findAll();
            listaEmprestimos.setAll(lista);
            tabelaEmprestimos.setItems(listaEmprestimos);
            tabelaEmprestimos.refresh();
        } catch (Exception e) {
            System.err.println("Erro ao carregar dados do banco: " + e.getMessage());
        }
    }

    @FXML
    void handleBuscar(ActionEvent event) {
        String termo = txtBusca.getText().toLowerCase().trim();

        if (termo.isEmpty()) {
            tabelaEmprestimos.setItems(listaEmprestimos);
            return;
        }

        ObservableList<Emprestimo> filtrados = FXCollections.observableArrayList();
        for (Emprestimo e : listaEmprestimos) {

            String nomeLeitor = e.getNomeLeitor().toLowerCase();
            String status = (e.getStatusItem() != null) ? e.getStatusItem().toString().toLowerCase() : "";
            String idLivro = String.valueOf(e.getIdLivro());

            if (idLivro.contains(termo) || nomeLeitor.contains(termo) || status.contains(termo)) {
                filtrados.add(e);
            }
        }
        tabelaEmprestimos.setItems(filtrados);
    }

    @FXML
    void handleConcluirDevolucao(ActionEvent event) {
        Emprestimo selecionado = tabelaEmprestimos.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            selecionado.setStatusItem(Emprestimo.StatusItem.DEVOLVIDO);
            repositoryEmprestimo.save(selecionado);
            atualizarTabela();
        }
    }

    @FXML
    void handleCancelarEmprestimo(ActionEvent event) {
        Emprestimo selecionado = tabelaEmprestimos.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            repositoryEmprestimo.delete(selecionado);
            atualizarTabela();
        }
    }

    @FXML
    void handleRenovarPrazo(ActionEvent event) {
        Emprestimo selecionado = tabelaEmprestimos.getSelectionModel().getSelectedItem();

        if (selecionado != null) {
            try {

                selecionado.setStatusItem(Emprestimo.StatusItem.RENOVADO);

                if (selecionado.getDataPrevista() != null) {
                    selecionado.setDataPrevista(selecionado.getDataPrevista().plusDays(7));
                }


                repositoryEmprestimo.save(selecionado);


                atualizarTabela();

                System.out.println("Status atualizado para Renovado na tabela.");

            } catch (Exception e) {
                System.err.println("Erro ao renovar: " + e.getMessage());
            }
        }
    }


    @FXML
    void handleInicio(ActionEvent event) {
        telaAberturaController.trocarView("/telaPrincipal.fxml");
    }

    @FXML
    void handleCadastrarLeitores(ActionEvent event) {
        telaAberturaController.trocarView("/cadastrarLeitor.fxml");
    }

    @FXML
    void handleEmprestarObra(ActionEvent event) {
        telaAberturaController.trocarView("/emprestarObra.fxml");
    }

    @FXML
    void handleNovaObra(ActionEvent event) {
        telaAberturaController.trocarView("/cadastrarObra.fxml");
    }

    @FXML
    void handleConsultar(ActionEvent event) {
        atualizarTabela();
    }

    @FXML
    void handleEmprestimos(ActionEvent event) {
        atualizarTabela();
    }

    @FXML
    void sairSistema(ActionEvent event) {
        System.exit(0);
    }
}