package ma.ensaf.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ma.ensaf.Model.Categorie;
import ma.ensaf.Model.Fournisseur;
import ma.ensaf.Model.Produit;
import ma.ensaf.Model.Tag;
import ma.ensaf.Repostory.CatRep;
import ma.ensaf.Repostory.FournisseurRep;
import ma.ensaf.Repostory.ProduitRep;
import ma.ensaf.Repostory.TagRep;




@Controller
public class ControllerData {

	@Autowired
	ProduitRep  produitRep;
	

	    @Autowired
	    private CatRep categorieRepository;

	    @Autowired
	    private FournisseurRep fournisseurRepository;
	    
	    @Autowired
	    private TagRep tagRepository;


@GetMapping("/produit")
public String afficherProduit(Model model) {
	List<Produit> produits = produitRep.findAll();
	model.addAttribute("produits",produits);
	return "affichage";
}
@GetMapping("/fournisseur")
public String afficherFournisseur(Model model) {
	List<Fournisseur> fournisseurs = fournisseurRepository.findAll();
	model.addAttribute("fournisseurs",fournisseurs);
	return "affichageFournisseur";
}
@GetMapping("/categorie")
public String afficherCategorie(Model model) {
	List<Categorie> categories = categorieRepository.findAll();
	model.addAttribute("categories",categories);
	return "afficherCat";
}
@GetMapping("/Tag")
public String afficherTag(Model model) {
	List<Tag> tags = tagRepository.findAll();
	model.addAttribute("tags",tags);
	return "afficherTag";
}
}
