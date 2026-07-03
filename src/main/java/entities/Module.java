package entities;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "module")
public class Module {

    private String matricule;
    private String nom;
    private int coefficient;
    private int volumeHoraire;
    private TypeModule type;
    private Unite_Enseignement uniteEnseignement;

    // Constructeur par défaut (obligatoire pour JAXB/JSON)
    public Module() {}

    public Module(String matricule, String nom, int coefficient,
                  int volumeHoraire, TypeModule type, Unite_Enseignement uniteEnseignement) {
        this.matricule = matricule;
        this.nom = nom;
        this.coefficient = coefficient;
        this.volumeHoraire = volumeHoraire;
        this.type = type;
        this.uniteEnseignement = uniteEnseignement;
    }

    // Getters & Setters
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getCoefficient() { return coefficient; }
    public void setCoefficient(int coefficient) { this.coefficient = coefficient; }

    public int getVolumeHoraire() { return volumeHoraire; }
    public void setVolumeHoraire(int volumeHoraire) { this.volumeHoraire = volumeHoraire; }

    public TypeModule getType() { return type; }
    public void setType(TypeModule type) { this.type = type; }

    public Unite_Enseignement getUniteEnseignement() { return uniteEnseignement; }
    public void setUniteEnseignement(Unite_Enseignement uniteEnseignement) {
        this.uniteEnseignement = uniteEnseignement;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Module module = (Module) o;
        return matricule != null && matricule.equals(module.matricule);
    }

    @Override
    public int hashCode() {
        return matricule != null ? matricule.hashCode() : 0;
    }

    @Override
    public String toString() {
        return "Module{matricule='" + matricule + "'" +
               ", nom='" + nom + "'" +
               ", coefficient=" + coefficient +
               ", volumeHoraire=" + volumeHoraire +
               ", type=" + type + "}";
    }
}
