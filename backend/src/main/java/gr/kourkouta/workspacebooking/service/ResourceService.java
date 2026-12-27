package gr.kourkouta.workspacebooking.service;

import gr.kourkouta.workspacebooking.dto.ResourceInsertDTO;
import gr.kourkouta.workspacebooking.dto.ResourceReadOnlyDTO;
import gr.kourkouta.workspacebooking.dto.ResourceUpdateDTO;
import gr.kourkouta.workspacebooking.mapper.ResourceMapper;
import gr.kourkouta.workspacebooking.model.Resource;
import gr.kourkouta.workspacebooking.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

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

    @Transactional(readOnly = true)
    public Optional<ResourceReadOnlyDTO> getResourceById(Long id) {
        return resourceRepository.findById(id)
                .map(resourceMapper::toReadOnlyDTO);
    }

    @Transactional
    public ResourceReadOnlyDTO createResource(ResourceInsertDTO dto) {
        Resource saved = resourceRepository.save(resourceMapper.toEntity(dto));
        return resourceMapper.toReadOnlyDTO(saved);
    }

    // Δεν χρειάζεται save(): μέσα στο @Transactional το Hibernate βλέπει την αλλαγή και κάνει UPDATE
    @Transactional
    public Optional<ResourceReadOnlyDTO> updateResource(Long id, ResourceUpdateDTO dto) {
        return resourceRepository.findById(id)
                .map(resource -> {
                    resourceMapper.updateEntity(dto, resource);
                    return resourceMapper.toReadOnlyDTO(resource);
                });
    }

    // Δεν σβήνουμε τη γραμμή, γιατί ο χώρος μπορεί να έχει κρατήσεις. Τον κάνουμε ανενεργό.
    @Transactional
    public Optional<ResourceReadOnlyDTO> deactivateResource(Long id) {
        return resourceRepository.findById(id)
                .map(resource -> {
                    resource.setActive(false);
                    return resourceMapper.toReadOnlyDTO(resource);
                });
    }
}
