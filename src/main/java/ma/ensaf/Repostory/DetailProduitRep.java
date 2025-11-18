package ma.ensaf.Repostory;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.Model.DetailProduit;



public interface DetailProduitRep extends JpaRepository<DetailProduit,Long> {

}
