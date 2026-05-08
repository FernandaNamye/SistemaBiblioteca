package gerenciamentoLibraries.data;


import gerenciamentoLibraries.domain.Acervo;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RepositoryAcervo extends JpaRepository<Acervo, Long> {



    List<Acervo> findByNomeObraContainingIgnoreCaseOrRegistroContainingIgnoreCaseOrNomeAutorContainingIgnoreCase(
            String nomeObra,
            String registro,
            String nomeAutor
    );
    }
