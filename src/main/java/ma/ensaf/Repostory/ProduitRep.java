package ma.ensaf.Repostory;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.Model.Produit;

public interface  ProduitRep extends JpaRepository<Produit,Long> {

}
