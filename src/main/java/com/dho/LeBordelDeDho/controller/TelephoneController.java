package com.dho.LeBordelDeDho.controller;


import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.dho.LeBordelDeDho.bll.TelephoneService;
import com.dho.LeBordelDeDho.bo.Telephone;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/telephones")
public class TelephoneController {	    
	
		private final TelephoneService telephoneService;

	    public TelephoneController(TelephoneService telephoneService) {
	        this.telephoneService = telephoneService;
	    }

	    @GetMapping
	    public String afficher(Model model) { // CORRECTION : Retrait de la virgule tueuse et du paramètre inutile
	        List<Telephone> categories = telephoneService.afficher(); // CORRECTION : films -> genres
	        model.addAttribute("telephones", telephones); // CORRECTION : on passe la vraie liste, pas genresEnSession
	        return "view-telephones";
	    }

	    // CORRECTION : On précise à Spring que cette méthode s'active SI l'URL contient ?id=
	    @GetMapping(value = "/detail", params = "id")
	    public String afficherDetailParId(@RequestParam("id") long id,
	    								@SessionAttribute(name = "membreEnSession", required = false) Membre membre,
	    								Model model) {
	        
	    	Telephone telephone = telephoneService.chercherParId(id);
	        model.addAttribute("telephone", telephone);

	        // CORRECTION : On vérifie bien que le membre n'est pas null AVANT de faire .isAdmin()
	        if (membre != null && membre.isAdmin()) {
	            model.addAttribute("action", "/telephones/modifier");
	            model.addAttribute("titreForm", "Mode Édition (Admin)");
	        } else {
	            model.addAttribute("action", ""); 
	            model.addAttribute("titreForm", "Détail du genre");
	        }

	        return "view-telephone-detail";
	    }
	    
	    // CORRECTION : On précise à Spring que cette méthode s'active SI l'URL contient ?titre=
	    @GetMapping(value = "/detail", params = "idClient")
	    public String afficherDetailParTitre(@RequestParam("idClient") String intitule, 
	                                 @SessionAttribute(name = "membreEnSession", required = false) Membre membre, 
	                                 Model model) {
	        
	    	Telephone telephone = telephoneService.chercherParIdClient(intitule);
	        model.addAttribute("telephone", telephone);

	        if (membre != null && membre.isAdmin()) {
	            model.addAttribute("action", "/telephones/modifier");
	            model.addAttribute("titreForm", "Mode Édition (Admin)");
	        } else {
	            model.addAttribute("action", ""); 
	            model.addAttribute("titreForm", "Détail de la Catégorie");
	        }

	        return "view-telephone-detail";
	    }

	    @GetMapping("/creer")
	    public String creerTelephone(@Valid  Model model, @AuthenticationPrincipal UserDetails userDetails) {
	        if (userDetails == null) return "redirect:/login";
	        
	        model.addAttribute("telephone", new Telephone());
	        return "view-telephone-form";
	    }

	    @PostMapping("/creer")
	    public String creerTelephonePost(@Valid @ModelAttribute("telephone") Telephone telephone, BindingResult bindingResult, Model model) {
	        if (bindingResult.hasErrors()) {
	            return "view-telephone-form";
	        }

	        try {
	        	telephoneService.creer(telephone);
	            return "redirect:/profil/detail?idClient="+ telephone.getId_client();
	        } catch (BusinessException e) {
	            model.addAttribute("businessError", e.getMessage());
	            return "view-telephone-form";
	        }
	    }

	    
	    @GetMapping("/modifier")
	    public String afficherFormulaireModification(@RequestParam("id") long id, Model model) {
	        // On demande au service de trouver le genre correspondant à l'ID
	    	Telephone telephoneToEdit = telephoneService.chercherParId(id);

	        if (telephoneToEdit != null) {
	            // On injecte le genre dans le modèle pour que Thymeleaf pré-remplisse les cases
	            model.addAttribute("telephone", telephoneToEdit);
	            
	            return "view-telephone-form"; // On affiche le HTML
	        } else {
	            // Sécurité : si on bidouille l'URL avec un faux ID, on le renvoie à l'accueil
	            return "redirect:/profil/detail?idClient="+ telephoneToEdit.getId_client(); 
	        }
	    }
	    
	    @PostMapping("/modifier")
	    public String modifierTelephone(@Valid @ModelAttribute("telephone") Telephone telephone, BindingResult bindingResult, Model model) {
	        
	        if (bindingResult.hasErrors()) {
	            return "view-telephone-form";
	        }

	        try {
	        	telephoneService.modifier(telephone); // Ton service reprend l'objet entier
	            return "redirect:/profil/detail?idClient=" + telephone.getId_client();
	        } catch (BusinessException e) {
	            e.getClefsExternalisations().forEach(cle -> {
	                bindingResult.reject(cle);
	            });
	            return "view-telephone-form";
	        }
	    }

	    @GetMapping("/supprimer")
	    public String supprimerTelephone(@RequestParam("id") long id,
	    								 @RequestParam("idClient") long idClient ,
	    								 @AuthenticationPrincipal UserDetails userDetails, Model model) {
	        if (userDetails == null) return "redirect:/login";

	        try {
	        	telephoneService.supprimer(id);
	            return "redirect:/profil/detail?idClient=" ;
	        } catch (BusinessException e) {
	            model.addAttribute("businessError", e.getMessage());
	            model.addAttribute("telephones", telephoneService.consulterTelephones()); 
	            return "redirect:/profil/detail/idClient=" + idClient;
	        }
	    }

	    // --- Injections automatiques pour les formulaires ---
	    
	}
