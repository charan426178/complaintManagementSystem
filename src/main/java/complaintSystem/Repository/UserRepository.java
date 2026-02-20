package complaintSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import complaintSystem.Entity.Complaints;
import complaintSystem.Entity.Users;
@Repository
public interface UserRepository extends JpaRepository<Users, Integer>{
	Users findByEmail(String email);

    // find user by email AND password (for login)
    Users findByEmailAndPassword(String email, String password);

}
