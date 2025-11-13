package at.spengergasse.fussball.services;

import at.spengergasse.fussball.exceptions.ServiceException;
import at.spengergasse.fussball.model.Team;
import at.spengergasse.fussball.persistence.TeamRepository;
import at.spengergasse.fussball.viewmodel.TeamRequest;
import jakarta.transaction.TransactionScoped;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamSercive
{
    private final TeamRepository teamRepository;

    public List<Team> getAllTeams()
    {
        return teamRepository.findAll();
    }

    public Team getTeamById(Long id)
    {
        Team team = teamRepository.findById(id).orElseThrow(() -> {
            return ServiceException.ofNotFound(id);
        });
        return team;
    }

    @Transactional
    public Team createTeam(TeamRequest teamRequest)
    {
        Team newTeam = new Team(teamRequest.name());
        Team saveTeam = teamRepository.save(newTeam);
        return saveTeam;
    }

    @Transactional
    public Team updateTeam(Long id, TeamRequest teamRequest)
    {
        Team eisteTeam = teamRepository.findById(id).orElseThrow(() -> {
            return ServiceException.ofNotFound(id);
        });

        eisteTeam.renameName(teamRequest.name());
        return eisteTeam;
    }

    @Transactional
    public void deleteTeam(Long id)
    {
        if(!teamRepository.existsById(id)){
            throw  ServiceException.ofNotFound(id);
        }

        teamRepository.deleteById(id);
    }
}//end class