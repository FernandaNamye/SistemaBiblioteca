package gerenciamentoLibraries.data;


import gerenciamentoLibraries.domain.Acervo;
import org.springframework.data.jpa.repository.JpaRepository;


public interface Repository extends JpaRepository<Acervo,Long> {



}
