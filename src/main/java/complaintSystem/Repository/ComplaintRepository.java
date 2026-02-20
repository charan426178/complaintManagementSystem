package complaintSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import complaintSystem.Entity.Complaints;
@Repository
public interface ComplaintRepository extends JpaRepository<Complaints, Integer> {
		long countByStatus(String s);
	    List<Complaints> findTop5ByOrderByIdDesc();

}
