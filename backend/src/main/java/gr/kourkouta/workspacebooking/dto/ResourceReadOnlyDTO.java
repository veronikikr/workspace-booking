package gr.kourkouta.workspacebooking.dto;

import gr.kourkouta.workspacebooking.model.ResourceType;

import java.math.BigDecimal;

public record ResourceReadOnlyDTO(
        Long id,
        String name,
        ResourceType type,
        Integer capacity,
        BigDecimal hourlyRate,
        boolean active
) {
}
