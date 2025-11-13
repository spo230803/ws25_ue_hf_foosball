package at.spengergasse.fussball.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.ToString;

@Entity
@Table(name="Fussballer")
@Getter
@ToString(callSuper=true)
public class Fussballer extends BaseEntity{

    //JPA
    @Column(name="name")

    //Bean Validation
    @NotBlank(message = "Name muss Not Blacnk")
    @Size(max = 50 , min = 10 , message = "Name muss zw. 10 un 50")
    private String name;

    //JPA
    @Column(name="familieName")

    //Bean Validation
    @NotBlank(message = "familieName muss Not Blacnk")
    @Size(max = 50 , min = 10 , message = "familieName muss zw. 10 un 50")
    private String familieName;

    @Column(name = "FK_tean")
    @NotNull
    private Long idTeam;

    public Fussballer(@NotBlank(message = "Name muss Not Blacnk") @Size(max = 50, min = 10, message = "Name muss zw. 10 un 50") String name, @NotBlank(message = "familieName muss Not Blacnk") @Size(max = 50, min = 10, message = "familieName muss zw. 10 un 50") String s, @NotNull Long aLong) {}

    public void renameName(String newName){ this.name=newName;}
    public void renameFamilieName(String newName){ this.familieName=newName;}
    public void renameIdTeam(Long newId){ this.idTeam=newId;}
}
