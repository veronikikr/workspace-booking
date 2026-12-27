package gr.kourkouta.workspacebooking.api;

import gr.kourkouta.workspacebooking.dto.ResourceInsertDTO;
import gr.kourkouta.workspacebooking.dto.ResourceReadOnlyDTO;
import gr.kourkouta.workspacebooking.dto.ResourceUpdateDTO;
import gr.kourkouta.workspacebooking.service.ResourceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/resources")
@RequiredArgsConstructor
public class ResourceRestController {

    private final ResourceService resourceService;

    @GetMapping
    public ResponseEntity<List<ResourceReadOnlyDTO>> getAllResources() {
        return ResponseEntity.ok(resourceService.getAllResources());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResourceReadOnlyDTO> getResourceById(@PathVariable Long id) {
        return ResponseEntity.of(resourceService.getResourceById(id));
    }

    @PostMapping
    public ResponseEntity<ResourceReadOnlyDTO> createResource(@Valid @RequestBody ResourceInsertDTO dto) {
        ResourceReadOnlyDTO created = resourceService.createResource(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResourceReadOnlyDTO> updateResource(@PathVariable Long id,
                                                              @Valid @RequestBody ResourceUpdateDTO dto) {
        return ResponseEntity.of(resourceService.updateResource(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResourceReadOnlyDTO> deactivateResource(@PathVariable Long id) {
        return ResponseEntity.of(resourceService.deactivateResource(id));
    }
}
