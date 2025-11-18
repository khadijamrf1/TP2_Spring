package ma.ensaf.Repostory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.Model.User;




public interface  UserRepository extends JpaRepository<User , Long> {
	Optional<User> findByUsername(String username);
}
