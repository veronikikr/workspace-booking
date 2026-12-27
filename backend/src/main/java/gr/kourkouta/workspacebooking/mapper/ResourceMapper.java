package gr.kourkouta.workspacebooking.mapper;

import gr.kourkouta.workspacebooking.dto.ResourceInsertDTO;
import gr.kourkouta.workspacebooking.dto.ResourceReadOnlyDTO;
import gr.kourkouta.workspacebooking.dto.ResourceUpdateDTO;
import gr.kourkouta.workspacebooking.model.Resource;
import org.springframework.stereotype.Component;

@Component
public class ResourceMapper {

    // Entity -> DTO (για την απάντηση)
    public ResourceReadOnlyDTO toReadOnlyDTO(Resource resource) {
        return new ResourceReadOnlyDTO(
                resource.getId(),
                resource.getName(),
                resource.getType(),
                resource.getCapacity(),
                resource.getHourlyRate(),
                resource.isActive()
        );
    }

    // DTO -> καινούργιο Entity (για το POST)
    public Resource toEntity(ResourceInsertDTO dto) {
        Resource resource = new Resource();
        resource.setName(dto.name());
        resource.setType(dto.type());
        resource.setCapacity(dto.capacity());
        resource.setHourlyRate(dto.hourlyRate());
        return resource;
    }

    // DTO -> υπάρχον Entity (για το PUT)
    public void updateEntity(ResourceUpdateDTO dto, Resource resource) {
        resource.setName(dto.name());
        resource.setType(dto.type());
        resource.setCapacity(dto.capacity());
        resource.setHourlyRate(dto.hourlyRate());
        resource.setActive(dto.active());
    }
}
