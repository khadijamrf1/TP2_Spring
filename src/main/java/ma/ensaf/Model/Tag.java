package ma.ensaf.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)    
    private Long id;
    private String labelle;

    // Constructeur vide
    public Tag() {
    }

    // Constructeur complet
    public Tag(Long id, String labelle) {
        this.id = id;
        this.labelle = labelle;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getLabelle() {
        return labelle;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setLabelle(String labelle) {
        this.labelle = labelle;
    }
}
