package ma.ensaf.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.ensaf.Model.Tag;
import ma.ensaf.Repostory.TagRep;
@CrossOrigin(origins = "*") 
@RequestMapping("/api/logs")
@RestController
public class TagRestController {

@Autowired
TagRep tagrep ;

@GetMapping()
public List<Tag> afficherTag(){
	return tagrep.findAll();
}

@GetMapping("/{id}")
public Tag afficherParId(@PathVariable Long id) {
	return tagrep.findById(id).orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
}

@PostMapping()
public Tag ajouterTag(@RequestBody Tag tag) {
	return tagrep.save(tag);
}
	
@DeleteMapping("/{id}")
public void deleteTag(@PathVariable Long id) {
 tagrep.deleteById(id);
	   
}
}
