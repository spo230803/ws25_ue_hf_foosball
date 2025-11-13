package at.spengergasse.fussball.services;

import at.spengergasse.fussball.exceptions.ServiceException;
import at.spengergasse.fussball.model.Fussballer;
import at.spengergasse.fussball.persistence.FussballerRespository;
import at.spengergasse.fussball.persistence.TeamRepository;
import at.spengergasse.fussball.viewmodel.FussballerRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FussballerSercvice
{
    private final FussballerRespository fussballerRespository;
    private final TeamRepository teamRepository;


    public List<Fussballer> getAllFussballer()
    {
        return fussballerRespository.findAll();
    }

    public Fussballer getFussballerById(Long id)
    {
        return fussballerRespository.findById(id).orElseThrow(()->{
            return ServiceException.ofNotFound(id);
        });
    }

    @Transactional
    public Fussballer createFussballer(FussballerRequest  fussballerRequest)
    {
        Fussballer fussballer = new Fussballer(
                fussballerRequest.name(),
                fussballerRequest.familieName(),
                fussballerRequest.idTeam()
        );
        return fussballerRespository.save(fussballer);
    }

    @Transactional
    public Fussballer updateFussballer(Long id, FussballerRequest  fussballerRequest)
    {
        Fussballer fussballer = fussballerRespository.findById(id).orElseThrow(()->{
            return ServiceException.ofNotFound(id);
        });

        teamRepository.findById(fussballerRequest.idTeam()).orElseThrow(()->{
            return ServiceException.ofNotFound(fussballerRequest.idTeam());
        });


        fussballer.renameFamilieName(fussballerRequest.familieName());
        fussballer.renameName(fussballerRequest.name());
        fussballer.renameIdTeam(fussballerRequest.idTeam());

        return fussballer;
    }

    @Transactional
    public void delteFussballer(Long id)
    {
        if(!fussballerRespository.existsById(id)){
            throw ServiceException.ofNotFound(id);
        }
        fussballerRespository.deleteById(id);
    }
}//end class
