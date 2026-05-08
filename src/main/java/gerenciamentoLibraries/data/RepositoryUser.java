
package gerenciamentoLibraries.data;

import gerenciamentoLibraries.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RepositoryUser extends JpaRepository<User, Long> {
    Optional<User> findByUsernameAndPassword(String username, String password);
}