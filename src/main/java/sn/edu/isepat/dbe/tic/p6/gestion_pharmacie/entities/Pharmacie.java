package sn.edu.isepat.dbe.tic.p6.gestion_pharmacie.entities;

import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.springframework.boot.autoconfigure.web.WebProperties;
@Getter
@Setter
@Entity
public class Pharmacie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String localite;

    @Column(nullable = false)
    private String adresse;

    @Column(nullable = false)
    private String tel;

    @Column(nullable = false)
    private  String email;


  

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setLocalite(String localite) {
        this.localite = localite;
    }

    public String getLocalite() {
        return localite;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getTel() {
        return tel;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
