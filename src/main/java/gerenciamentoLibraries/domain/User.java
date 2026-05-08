package gerenciamentoLibraries.domain;


import jakarta.persistence.*;

@Entity
@Table (name="autenticacao")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String username;
    private String password;

    private Long getId(){return id;}
    private void setId(Long id){this.id=id;}

    private String getUsername(){return username;}
    public void setUsername(String username){this.username=username;}

    public String getPassword(){return password;}
    public void setPassword(String password){this.password=password;}

}
