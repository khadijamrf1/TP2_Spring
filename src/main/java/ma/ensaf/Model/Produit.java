package ma.ensaf.Model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String description;
    private Float prix;
    private String codeBarre;
    private LocalDate dateExpiration;

    @ManyToOne
    private Categorie categorie;

    @ManyToOne
    private Fournisseur fournisseur;

    @OneToOne(cascade = CascadeType.ALL)
    private DetailProduit detailProduit;

    @ManyToMany
    private List<Tag> tags;


    // Getters
    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public Float getPrix() {
        return prix;
    }

    public String getCodeBarre() {
        return codeBarre;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public Fournisseur getFournisseur() {
        return fournisseur;
    }

    public DetailProduit getDetailProduit() {
        return detailProduit;
    }

    public List<Tag> getTags() {
        return tags;
    }
}
