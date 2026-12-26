package gr.kourkouta.workspacebooking.repository;

import gr.kourkouta.workspacebooking.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<Resource,Long> {
}
