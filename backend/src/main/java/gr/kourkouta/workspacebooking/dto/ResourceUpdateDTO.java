package gr.kourkouta.workspacebooking.dto;

import gr.kourkouta.workspacebooking.model.ResourceType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ResourceUpdateDTO(

        @NotBlank(message = "Το όνομα είναι υποχρεωτικό")
        @Size(max = 255, message = "Το όνομα έχει όριο 255 χαρακτήρες")
        String name,

        @NotNull(message = "Ο τύπος είναι υποχρεωτικός")
        ResourceType type,

        @NotNull(message = "Η χωρητικότητα είναι υποχρεωτική")
        @Positive(message = "Η χωρητικότητα πρέπει να είναι μεγαλύτερη από 0")
        Integer capacity,

        @NotNull(message = "Η τιμή ανά ώρα είναι υποχρεωτική")
        @PositiveOrZero(message = "Η τιμή δεν μπορεί να είναι αρνητική")
        @Digits(integer = 8, fraction = 2, message = "Η τιμή έχει έως 2 δεκαδικά")
        BigDecimal hourlyRate,

        @NotNull(message = "Το active είναι υποχρεωτικό")
        Boolean active
) {
}

