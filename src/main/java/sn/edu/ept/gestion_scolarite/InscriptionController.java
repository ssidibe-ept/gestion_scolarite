package sn.edu.ept.gestion_scolarite;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class InscriptionController {

    @GetMapping
    public List<Etudiant> getEtudiants(HttpServletRequest request) {
        System.out.println("getEtudiants scolarite");
        List<Etudiant> etudiants = new ArrayList<Etudiant>();
        for(int i = 0; i < 10; i++){
            Etudiant etudiant = new Etudiant();
            etudiant.setId(""+i);
            etudiant.setNom("Etudiant"+i);
            etudiant.setPrenom("Prenom"+i+"_"+request.getServerPort());
            etudiant.setAdresse("Adresse"+i);
            etudiant.setInscrit(Math.random()<0.8);
            etudiants.add(etudiant);
        }
        System.out.println("getEtudiants scolarite"+etudiants.size());
        return etudiants;
    }

    @GetMapping("/{id}")
    public Etudiant getEtudiant(@PathVariable String id, HttpServletRequest request) {
        System.out.println("getEtudiant scolarite");
        List<Etudiant> etudiants = getEtudiants(request);
        for(Etudiant etudiant : etudiants){
            if(etudiant.getId().equals(id)){
                return etudiant;
            }
        }
        return null;
    }
}
