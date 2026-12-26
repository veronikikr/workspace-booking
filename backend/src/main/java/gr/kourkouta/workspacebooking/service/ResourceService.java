package gr.kourkouta.workspacebooking.service;

import gr.kourkouta.workspacebooking.dto.ResourceReadOnlyDTO;
import gr.kourkouta.workspacebooking.mapper.ResourceMapper;
import gr.kourkouta.workspacebooking.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;
    private final ResourceMapper resourceMapper;

    @Transactional(readOnly = true)
    public List<ResourceReadOnlyDTO> getAllResources() {
        return resourceRepository.findAll()
                .stream()
                .map(resourceMapper::toReadOnlyDTO)
                .toList();
    }
}
