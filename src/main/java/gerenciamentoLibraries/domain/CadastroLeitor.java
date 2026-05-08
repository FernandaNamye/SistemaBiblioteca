package gerenciamentoLibraries.domain;

import jakarta.persistence.*;


@Entity
@Table(name = "leitores")
public class CadastroLeitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_leitor")
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String telefone;

    private String email;

    @Column(name = "data_cadastro")
    private String dataCadastro;


    public CadastroLeitor() {
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}