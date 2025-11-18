package ma.ensaf.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DetailProduit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)    
    private Long id;
    private String fabricant;
    private String paysOrigine;
    private String composition;
    private String dosage;
    private String indications;

    // Constructeur vide
    public DetailProduit() {
    }

    // Constructeur complet
    public DetailProduit(Long id, String fabricant, String paysOrigine, String composition, String dosage, String indications) {
        this.id = id;
        this.fabricant = fabricant;
        this.paysOrigine = paysOrigine;
        this.composition = composition;
        this.dosage = dosage;
        this.indications = indications;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getFabricant() {
        return fabricant;
    }

    public String getPaysOrigine() {
        return paysOrigine;
    }

    public String getComposition() {
        return composition;
    }

    public String getDosage() {
        return dosage;
    }

    public String getIndications() {
        return indications;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setFabricant(String fabricant) {
        this.fabricant = fabricant;
    }

    public void setPaysOrigine(String paysOrigine) {
        this.paysOrigine = paysOrigine;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public void setIndications(String indications) {
        this.indications = indications;
    }
}
