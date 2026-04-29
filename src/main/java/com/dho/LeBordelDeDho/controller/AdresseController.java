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

import com.dho.LeBordelDeDho.bll.AdresseService;
import com.dho.LeBordelDeDho.bo.Adresse;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/adresses")

public class AdresseController {	    
	
		private final AdresseService adresseService;

	    public AdresseController(AdresseService categorieService) {
	        this.adresseService = adresseService;
	    }

	    @GetMapping
	    public String afficher(Model model) { // CORRECTION : Retrait de la virgule tueuse et du paramètre inutile
	        List<Adresse> adresses = adresseService.afficher(); // CORRECTION : films -> genres
	        model.addAttribute("adresses", adresses); // CORRECTION : on passe la vraie liste, pas genresEnSession
	        return "view-adresses";
	    }

	    // CORRECTION : On précise à Spring que cette méthode s'active SI l'URL contient ?id=
	    @GetMapping(value = "/detail", params = "id")
	    public String afficherDetailParId(@RequestParam("id") long id,
	    								@SessionAttribute(name = "membreEnSession", required = false) Membre membre,
	    								Model model) {
	        
	    	Adresse adresse = adresseService.chercherParId(id);
	        model.addAttribute("adresse", adresse);

	        // CORRECTION : On vérifie bien que le membre n'est pas null AVANT de faire .isAdmin()
	        if (membre != null && membre.isAdmin()) {
	            model.addAttribute("action", "/adresses/modifier");
	            model.addAttribute("titreForm", "Mode Édition (Admin)");
	        } else {
	            model.addAttribute("action", ""); 
	            model.addAttribute("titreForm", "Détail du genre");
	        }

	        return "view-adresse-detail";
	    }
	    
	    // CORRECTION : On précise à Spring que cette méthode s'active SI l'URL contient ?titre=
	    @GetMapping(value = "/detail", params = "idClient")
	    public String afficherDetailParTitre(@RequestParam("idClient") long idClient, 
	                                 @SessionAttribute(name = "membreEnSession", required = false) Membre membre, 
	                                 Model model) {
	        
	    	Adresse adresse = adresseService.chercherParIdClient(idClient);
	        model.addAttribute("adresse", adresse);

	        if (membre != null && membre.isAdmin()) {
	            model.addAttribute("action", "/adresses/modifier");
	            model.addAttribute("titreForm", "Mode Édition (Admin)");
	        } else {
	            model.addAttribute("action", ""); 
	            model.addAttribute("titreForm", "Détail de la Catégorie");
	        }

	        return "view-adresse-detail";
	    }

	    @GetMapping("/creer")
	    public String creerGenre(@Valid  Model model, @AuthenticationPrincipal UserDetails userDetails) {
	        if (userDetails == null) return "redirect:/login";
	        
	        model.addAttribute("adresse", new Adresse());
	        return "view-adresse-form";
	    }

	    @PostMapping("/creer")
	    public String creerAdressePost(@Valid @ModelAttribute("adresse") Adresse adresse, BindingResult bindingResult, Model model) {
	        if (bindingResult.hasErrors()) {
	            return "view-adresse-form";
	        }

	        try {
	        	adresseService.creer(adresse);
	            return "redirect:/profil/detail?idClient=" + adresse.getId_client();
	        } catch (BusinessException e) {
	            model.addAttribute("businessError", e.getMessage());
	            return "view-adresse-form";
	        }
	    }

	    
	    @GetMapping("/modifier")
	    public String afficherFormulaireModification(@RequestParam("idClient") long idClient, Model model) {
	        // On demande au service de trouver le genre correspondant à l'ID
	    	Adresse adresseToEdit = adresseService.chercherParIdClient(idClient);

	        if (categorieToEdit != null) {
	            // On injecte le genre dans le modèle pour que Thymeleaf pré-remplisse les cases
	            model.addAttribute("adresse", adresseToEdit);
	            
	            return "view-adresse-form"; // On affiche le HTML
	        } else {
	            // Sécurité : si on bidouille l'URL avec un faux ID, on le renvoie à l'accueil
	            return "redirect:/profil/detail?idClient=" + adresseToEdit.getId_client(); 
	        }
	    }
	    
	    @PostMapping("/modifier")
	    public String modifierAdresse(@Valid @ModelAttribute("adresse") Adresse adresse, BindingResult bindingResult, Model model) {
	        
	        if (bindingResult.hasErrors()) {
	            return "view-adresse-form";
	        }

	        try {
	        	adresseService.modifier(adresse); // Ton service reprend l'objet entier
	            return "redirect:/profil/detail?idClient=" + adresse.getId_client();
	        } catch (BusinessException e) {
	            e.getClefsExternalisations().forEach(cle -> {
	                bindingResult.reject(cle);
	            });
	            return "view-adresse-form";
	        }
	    }

	    @GetMapping("/supprimer")
	    public String supprimerGenre(@RequestParam("idAdresse") long idAdresse,
	    							 @RequestParam("idClient") long idClient,
	    							 @SessionAttribute(name = "membreEnSession", required = false) Membre membre,
	    							 @AuthenticationPrincipal UserDetails userDetails, Model model) {
	        if (userDetails == null) return "redirect:/login";

	        try {
	        	adresseService.supprimer(idAdresse);
	            return "redirect:/profil/detail?idClient=" + idClient;
	        } catch (BusinessException e) {
	            model.addAttribute("businessError", e.getMessage());
	            model.addAttribute("adresses", adresseService.consulterParIdClient(idClient)); 
	            {

	            if(membreEnSession != null && membreEnSession.isAdmin()) {
	            	return "view-adresses";
	            }
	            else{
	            	return "redirect:/profil/detail?idClient=" + idClient;
				}
	        }
	    }
						
				}
	}
