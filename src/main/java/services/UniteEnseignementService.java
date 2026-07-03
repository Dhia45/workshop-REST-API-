package services;

import entities.Unite_Enseignement;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour Unite_Enseignement.
 * Stockage en mémoire (liste statique) — remplace la BDD pour l'atelier.
 */
public class UniteEnseignementService {

    // Singleton : données partagées entre requêtes
    private static final List<Unite_Enseignement> listeUE = new ArrayList<>();

    static {
        // Données initiales
        listeUE.add(new Unite_Enseignement(101, "Informatique",   "Mme Maroua Douiri",   6, 1));
        listeUE.add(new Unite_Enseignement(102, "Mathématiques",  "M. Mohamed Ben Fraj", 5, 2));
        listeUE.add(new Unite_Enseignement(103, "Physique",       "M. Karim Saadi",      4, 1));
    }

    /** Créer une nouvelle UE. Retourne false si le code existe déjà. */
    public boolean creerUE(Unite_Enseignement ue) {
        if (ue == null || trouverParCode(ue.getCode()) != null) return false;
        listeUE.add(ue);
        return true;
    }

    /** Récupérer toutes les UE */
    public List<Unite_Enseignement> getAllUE() {
        return new ArrayList<>(listeUE);
    }

    /** Récupérer les UE d'un semestre donné */
    public List<Unite_Enseignement> getUEParSemestre(int semestre) {
        return listeUE.stream()
                .filter(ue -> ue.getSemestre() == semestre)
                .collect(Collectors.toList());
    }

    /** Trouver une UE par son code */
    public Unite_Enseignement trouverParCode(int code) {
        return listeUE.stream()
                .filter(ue -> ue.getCode() == code)
                .findFirst()
                .orElse(null);
    }

    /** Supprimer une UE par son code. Retourne false si introuvable. */
    public boolean supprimerUE(int code) {
        return listeUE.removeIf(ue -> ue.getCode() == code);
    }

    /** Modifier une UE existante. Retourne false si introuvable. */
    public boolean modifierUE(int code, Unite_Enseignement ueModifiee) {
        for (int i = 0; i < listeUE.size(); i++) {
            if (listeUE.get(i).getCode() == code) {
                ueModifiee.setCode(code); // garantit la cohérence du code
                listeUE.set(i, ueModifiee);
                return true;
            }
        }
        return false;
    }
}
