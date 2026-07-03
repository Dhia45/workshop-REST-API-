package services;

import entities.Module;
import entities.TypeModule;
import entities.Unite_Enseignement;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour Module.
 * Stockage en mémoire (liste statique).
 */
public class ModuleService {

    private static final List<Module> listeModules = new ArrayList<>();
    private static final UniteEnseignementService ueService = new UniteEnseignementService();

    static {
        Unite_Enseignement ue1 = new Unite_Enseignement(101, "Informatique", "Mme Maroua Douiri", 6, 1);
        Unite_Enseignement ue2 = new Unite_Enseignement(102, "Mathématiques", "M. Mohamed Ben Fraj", 5, 2);

        listeModules.add(new Module("M101", "Algorithmique",    3, 30, TypeModule.PROFESSIONNEL, ue1));
        listeModules.add(new Module("M102", "Base de données",  2, 20, TypeModule.PROFESSIONNEL, ue1));
        listeModules.add(new Module("M103", "Analyse",          3, 30, TypeModule.TRANSVERSAL,   ue2));
    }

    /** Créer un nouveau module. Retourne false si la matricule existe déjà. */
    public boolean creerModule(Module module) {
        if (module == null || trouverParMatricule(module.getMatricule()) != null) return false;
        listeModules.add(module);
        return true;
    }

    /** Récupérer tous les modules */
    public List<Module> getAllModules() {
        return new ArrayList<>(listeModules);
    }

    /** Trouver un module par sa matricule */
    public Module trouverParMatricule(String matricule) {
        if (matricule == null) return null;
        return listeModules.stream()
                .filter(m -> matricule.equals(m.getMatricule()))
                .findFirst()
                .orElse(null);
    }

    /** Supprimer un module par sa matricule */
    public boolean supprimerModule(String matricule) {
        return listeModules.removeIf(m -> matricule.equals(m.getMatricule()));
    }

    /** Modifier un module existant */
    public boolean modifierModule(String matricule, Module moduleModifie) {
        for (int i = 0; i < listeModules.size(); i++) {
            if (listeModules.get(i).getMatricule().equals(matricule)) {
                moduleModifie.setMatricule(matricule);
                listeModules.set(i, moduleModifie);
                return true;
            }
        }
        return false;
    }

    /** Récupérer les modules d'une UE par son code */
    public List<Module> getModulesParUE(int codeUE) {
        return listeModules.stream()
                .filter(m -> m.getUniteEnseignement() != null
                          && m.getUniteEnseignement().getCode() == codeUE)
                .collect(Collectors.toList());
    }
}
