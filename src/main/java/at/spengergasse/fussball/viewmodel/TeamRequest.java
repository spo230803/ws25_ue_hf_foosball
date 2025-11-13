package at.spengergasse.fussball.viewmodel;

import jakarta.validation.constraints.NotBlank;

public record TeamRequest(
        @NotBlank(message = "Name should not be blank")
        String name
) { }
