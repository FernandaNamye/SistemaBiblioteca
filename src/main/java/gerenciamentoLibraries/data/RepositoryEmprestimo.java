package gerenciamentoLibraries.data;

import gerenciamentoLibraries.domain.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryEmprestimo extends JpaRepository<Emprestimo, Long> {
}


