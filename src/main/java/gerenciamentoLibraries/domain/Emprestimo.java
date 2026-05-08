package gerenciamentoLibraries.domain;

import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "`/emprestar`")
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_emprestimo")
    private Integer id;

    @Column(name = "id_livro")
    private Integer idLivro;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_leitor")
    private CadastroLeitor leitor;

    @Column(name = "data_emprestimo")
    private LocalDate dataEmprestimo;

    @Column(name = "data_prevista")
    private LocalDate dataPrevista;

    @Column(name = "data_real")
    private LocalDate dataReal;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private StatusItem statusItem;

    public Emprestimo() {}

    public String getNomeLeitor() {
        return (leitor != null) ? leitor.getNome() : "Não encontrado";
    }


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getIdLivro() { return idLivro; }
    public void setIdLivro(Integer idLivro) { this.idLivro = idLivro; }

    public CadastroLeitor getLeitor() { return leitor; }
    public void setLeitor(CadastroLeitor leitor) { this.leitor = leitor; }

    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDate getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(LocalDate dataPrevista) { this.dataPrevista = dataPrevista; }

    public LocalDate getDataReal() { return dataReal; } // MÉTODO QUE FALTAVA
    public void setDataReal(LocalDate dataReal) { this.dataReal = dataReal; } // MÉTODO QUE FALTAVA

    public StatusItem getStatusItem() { return statusItem; }
    public void setStatusItem(StatusItem statusItem) { this.statusItem = statusItem; }

    public enum StatusItem {
        ATIVO("Ativo"), ATRASADO("Atrasado"), DEVOLVIDO("Devolvido" ),RENOVADO("Renovado");;
        private final String valor;
        StatusItem(String valor) { this.valor = valor; }
        @JsonValue public String getValor() { return valor; }
        @Override public String toString() { return valor; }
    }
}