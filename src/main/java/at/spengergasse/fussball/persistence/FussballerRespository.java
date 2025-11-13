package at.spengergasse.fussball.persistence;

import at.spengergasse.fussball.model.Fussballer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FussballerRespository extends JpaRepository<Fussballer, Long> {
}
