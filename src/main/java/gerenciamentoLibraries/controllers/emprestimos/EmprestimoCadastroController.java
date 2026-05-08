
package gerenciamentoLibraries.controllers.emprestimos;

import gerenciamentoLibraries.controllers.telaAbertura.TelaAberturaController;
import gerenciamentoLibraries.data.RepositoryEmprestimo;
import gerenciamentoLibraries.data.RepositoryLeitor;
import gerenciamentoLibraries.domain.CadastroLeitor;
import gerenciamentoLibraries.domain.Emprestimo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Optional;

    @Component
    public class EmprestimoCadastroController {

        @Autowired
        private RepositoryEmprestimo repositoryEmprestimo;

        @Autowired
        private RepositoryLeitor repositoryLeitor;

        @Autowired
        @Lazy
        private TelaAberturaController telaAberturaController;

        @FXML private TextField txtIdLivro;
        @FXML private TextField txtIdUsuario; // ID do Leitor
        @FXML private DatePicker dpDataEmprestimo;
        @FXML private DatePicker dpDataPrevista;
        @FXML private DatePicker dpDataReal;

        @FXML
        public void initialize() {
            dpDataEmprestimo.setValue(LocalDate.now());
            dpDataPrevista.setValue(LocalDate.now().plusDays(7));
            System.out.println("Tela de Registro de Empréstimo inicializada (Versão Unificada).");
        }

        @FXML
        void handleCadastrar(ActionEvent event) {
            try {
                if (txtIdLivro.getText().isEmpty() || txtIdUsuario.getText().isEmpty() ||
                        dpDataEmprestimo.getValue() == null || dpDataPrevista.getValue() == null) {
                    exibirAlerta("Campos Obrigatórios", "Preencha o ID do Livro, do Usuário e as Datas.", Alert.AlertType.WARNING);
                    return;
                }

                // 1. BUSCAR O LEITOR NO BANCO
                Long idLeitor = Long.parseLong(txtIdUsuario.getText().trim());
                Optional<CadastroLeitor> leitorOptional = repositoryLeitor.findById(idLeitor);

                if (leitorOptional.isEmpty()) {
                    exibirAlerta("Usuário não encontrado", "Não existe um leitor cadastrado com o ID: " + idLeitor, Alert.AlertType.ERROR);
                    return;
                }


                Emprestimo emprestimo = new Emprestimo();
                emprestimo.setIdLivro(Integer.parseInt(txtIdLivro.getText().trim()));
                emprestimo.setLeitor(leitorOptional.get());
                emprestimo.setDataEmprestimo(dpDataEmprestimo.getValue());
                emprestimo.setDataPrevista(dpDataPrevista.getValue());
                emprestimo.setDataReal(dpDataReal.getValue());


                emprestimo.setStatusItem(Emprestimo.StatusItem.ATIVO);


                repositoryEmprestimo.save(emprestimo);

                exibirAlerta("Sucesso", "Empréstimo registrado! Agora ele aparecerá na tela de consulta.", Alert.AlertType.INFORMATION);
                limparCampos();

            } catch (NumberFormatException e) {
                exibirAlerta("Erro de Formato", "Os IDs devem ser números inteiros.", Alert.AlertType.ERROR);
            } catch (Exception e) {
                exibirAlerta("Erro ao Salvar", "Falha no banco: " + e.getMessage(), Alert.AlertType.ERROR);
                e.printStackTrace();
            }
        }

        @FXML
        void handleCancelar(ActionEvent event) {
            limparCampos();
        }

        private void limparCampos() {
            txtIdLivro.clear();
            txtIdUsuario.clear();
            dpDataEmprestimo.setValue(LocalDate.now());
            dpDataPrevista.setValue(LocalDate.now().plusDays(7));
            dpDataReal.setValue(null);
        }

        private void exibirAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
            Alert alerta = new Alert(tipo);
            alerta.setTitle(titulo);
            alerta.setHeaderText(null);
            alerta.setContentText(mensagem);
            alerta.showAndWait();
        }
    }

