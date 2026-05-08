package gerenciamentoLibraries.data;


import gerenciamentoLibraries.domain.CadastroLeitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryLeitor extends JpaRepository<CadastroLeitor,Long> {

}
