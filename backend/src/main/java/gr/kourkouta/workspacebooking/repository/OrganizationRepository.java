package gr.kourkouta.workspacebooking.repository;

import gr.kourkouta.workspacebooking.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {
}
