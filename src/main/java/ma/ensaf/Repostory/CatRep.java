package ma.ensaf.Repostory;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.Model.Categorie;




public interface CatRep extends JpaRepository<Categorie,Long> {

}
