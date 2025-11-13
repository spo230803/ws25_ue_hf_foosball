package at.spengergasse.fussball.controller;

import at.spengergasse.fussball.model.Team;
import at.spengergasse.fussball.persistence.TeamRepository;
import at.spengergasse.fussball.services.TeamSercive;
import at.spengergasse.fussball.viewmodel.TeamRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/Teams")
@RequiredArgsConstructor
public class TeamContoller
{
    private final TeamRepository teamRepository;
    private final TeamSercive teamSercive;

    @GetMapping
    public List<Team> getAllTeams(){
        return teamRepository.findAll();
    }

    @GetMapping("/{id}")
    public Team getTeamById(@PathVariable Long id){
        return teamRepository.getById(id);
    }

    @PostMapping
    public ResponseEntity<Team> createTeam(@RequestBody @Valid TeamRequest teamRequest){
        Team saveTeam = teamSercive.createTeam(teamRequest);

        URI location = URI.create("api/Teams/"+saveTeam.getId());
        return ResponseEntity.created(location).body(saveTeam);
    }

    @PutMapping("/{id}")
    public Team updateTeam(@PathVariable Long id, @RequestBody @Valid TeamRequest teamRequest){
        return teamSercive.updateTeam(id, teamRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id){
        teamRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}//end class
