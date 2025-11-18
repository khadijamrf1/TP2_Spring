package ma.ensaf.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.ensaf.Model.Fournisseur;
import ma.ensaf.Repostory.FournisseurRep;

@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurRestController {
@Autowired
	private FournisseurRep fr;

    @GetMapping
    public List<Fournisseur> getAll() {
        return fr.findAll();
    }

    @GetMapping("/{id}")
    public Fournisseur getById(@PathVariable Long id) {
        return fr.findById(id).orElse(null);
    }

    @PostMapping
    public Fournisseur create(@RequestBody Fournisseur f ) {
        return fr.save(f);
    }

    @PutMapping("/{id}")
    public Fournisseur  update(@PathVariable Long id, @RequestBody Fournisseur  newFour) {
    	newFour.setId(id);
        return fr.save(newFour);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        fr.deleteById(id);
    }
}


