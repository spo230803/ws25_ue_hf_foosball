package at.spengergasse.fussball.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.ToString;

@Entity
@Table(name="Team")
@Getter
@ToString(callSuper=true)
public class Team extends BaseEntity
{
    //JPA
    @Column(name="name")

    //Bean Validation
    @NotBlank(message = "Name muss Not Blacnk")
    @Size(max = 50 , min = 10 , message = "Name muss zw. 10 un 50")
    private String name;

    protected Team(){}

    public Team(String name) {
        this.name = name;
    }

    public void renameName(String newName){
        this.name = newName;
    }
}
