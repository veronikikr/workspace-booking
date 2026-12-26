package gr.kourkouta.workspacebooking.api;

import gr.kourkouta.workspacebooking.dto.ResourceReadOnlyDTO;
import gr.kourkouta.workspacebooking.service.ResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceRestController {

    private final ResourceService resourceService;

    @GetMapping
    public ResponseEntity<List<ResourceReadOnlyDTO>> getAllResources() {
        return ResponseEntity.ok(resourceService.getAllResources());
    }
}
