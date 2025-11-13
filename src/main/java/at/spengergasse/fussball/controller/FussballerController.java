package at.spengergasse.fussball.controller;


import at.spengergasse.fussball.model.Fussballer;
import at.spengergasse.fussball.services.FussballerSercvice;
import at.spengergasse.fussball.viewmodel.FussballerRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
    @RequestMapping("/api/Fussballers")
@RequiredArgsConstructor
public class FussballerController
{
    private final FussballerSercvice fussballerSercvice;

    @GetMapping
    public List<Fussballer> getAllFussballer()
    {
        return this.fussballerSercvice.getAllFussballer();
    }

    @GetMapping("/{id}")
    public Fussballer getFussballerById(@PathVariable Long id)
    {
        return fussballerSercvice.getFussballerById(id);
    }

    @PostMapping
    public ResponseEntity<Fussballer> createFussballer(@RequestBody @Valid FussballerRequest fussballerRequest)
    {
        Fussballer newFussballer = fussballerSercvice.createFussballer(fussballerRequest);
        URI location = URI.create("/api/Fussballers/" + newFussballer.getId());
        return ResponseEntity.created(location).body(newFussballer);
    }

    @PutMapping("/{id}")
    public Fussballer updateFussballer(@PathVariable Long id, @RequestBody @Valid FussballerRequest fussballerRequest)
    {
        return fussballerSercvice.updateFussballer(id, fussballerRequest);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFussballer(@PathVariable Long id)
    {
        fussballerSercvice.delteFussballer(id);
        return ResponseEntity.noContent().build();
    }
}//end class
