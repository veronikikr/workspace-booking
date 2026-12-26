package gr.kourkouta.workspacebooking.mapper;

import gr.kourkouta.workspacebooking.dto.ResourceReadOnlyDTO;
import gr.kourkouta.workspacebooking.model.Resource;
import org.springframework.stereotype.Component;

@Component
public class ResourceMapper {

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
}
