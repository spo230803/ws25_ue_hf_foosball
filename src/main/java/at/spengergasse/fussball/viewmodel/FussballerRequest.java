package at.spengergasse.fussball.viewmodel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record FussballerRequest(
    @NotBlank(message = "Name muss Not Blacnk")
    @Size(max = 50 , min = 10 , message = "Name muss zw. 10 un 50")
    String name,

    //Bean Validation
    @NotBlank(message = "familieName muss Not Blacnk")
    @Size(max = 50 , min = 10 , message = "familieName muss zw. 10 un 50")
    String familieName,

    @NotNull
    Long idTeam
) {
}
