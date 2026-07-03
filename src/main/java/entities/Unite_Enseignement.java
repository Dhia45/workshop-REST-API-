package entities;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "uniteEnseignement")
public class Unite_Enseignement {

    private int code;
    private String domaine;
    private String responsable;
    private int credits;
    private int semestre;

    // Constructeur par défaut (obligatoire pour JAXB)
    public Unite_Enseignement() {}

    public Unite_Enseignement(int code, String domaine, String responsable, int credits, int semestre) {
        this.code = code;
        this.domaine = domaine;
        this.responsable = responsable;
        this.credits = credits;
        this.semestre = semestre;
    }

    // Getters & Setters
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public String getDomaine() { return domaine; }
    public void setDomaine(String domaine) { this.domaine = domaine; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Unite_Enseignement that = (Unite_Enseignement) o;
        return code == that.code;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(code);
    }

    @Override
    public String toString() {
        return "Unite_Enseignement{code=" + code +
               ", domaine='" + domaine + "'" +
               ", responsable='" + responsable + "'" +
               ", credits=" + credits +
               ", semestre=" + semestre + "}";
    }
}
