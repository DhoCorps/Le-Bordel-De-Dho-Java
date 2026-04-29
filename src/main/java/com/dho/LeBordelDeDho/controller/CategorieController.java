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

import com.dho.LeBordelDeDho.bll.CategorieService;
import com.dho.LeBordelDeDho.bo.Categorie;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/categories")
@SessionAttributes({ "categoriesEnSession" }) // CORRECTION : Retrait de participantsEnSession qui est inutile ici
public class CategorieController {	    
	
		private final CategorieService categorieService;

	    public CategorieController(CategorieService categorieService) {
	        this.categorieService = categorieService;
	    }

	    @GetMapping
	    public String afficher(Model model) { // CORRECTION : Retrait de la virgule tueuse et du paramètre inutile
	        List<Categorie> categories = categorieService.afficher(); // CORRECTION : films -> genres
	        model.addAttribute("categories", categories); // CORRECTION : on passe la vraie liste, pas genresEnSession
	        return "view-categories";
	    }

	    // CORRECTION : On précise à Spring que cette méthode s'active SI l'URL contient ?id=
	    @GetMapping(value = "/detail", params = "id")
	    public String afficherDetailParId(@RequestParam("id") long id,
	    								@SessionAttribute(name = "membreEnSession", required = false) Membre membre,
	    								Model model) {
	        
	        Categorie categorie = categorieService.chercherParId(id);
	        model.addAttribute("categorie", categorie);

	        // CORRECTION : On vérifie bien que le membre n'est pas null AVANT de faire .isAdmin()
	        if (membre != null && membre.isAdmin()) {
	            model.addAttribute("action", "/categories/modifier");
	            model.addAttribute("titreForm", "Mode Édition (Admin)");
	        } else {
	            model.addAttribute("action", ""); 
	            model.addAttribute("titreForm", "Détail du genre");
	        }

	        return "view-categorie-detail";
	    }
	    
	    // CORRECTION : On précise à Spring que cette méthode s'active SI l'URL contient ?titre=
	    @GetMapping(value = "/detail", params = "intitule")
	    public String afficherDetailParTitre(@RequestParam("intitule") String intitule, 
	                                 @SessionAttribute(name = "membreEnSession", required = false) Membre membre, 
	                                 Model model) {
	        
	        Categorie categorie = categorieService.chercherParIntitule(intitule);
	        model.addAttribute("categorie", categorie);

	        if (membre != null && membre.isAdmin()) {
	            model.addAttribute("action", "/categories/modifier");
	            model.addAttribute("titreForm", "Mode Édition (Admin)");
	        } else {
	            model.addAttribute("action", ""); 
	            model.addAttribute("titreForm", "Détail de la Catégorie");
	        }

	        return "view-categorie-detail";
	    }

	    @GetMapping("/creer")
	    public String creerGenre(@Valid  Model model, @AuthenticationPrincipal UserDetails userDetails) {
	        if (userDetails == null) return "redirect:/login";
	        
	        model.addAttribute("categorie", new Categorie());
	        return "view-categorie-form";
	    }

	    @PostMapping("/creer")
	    public String creerCategoriePost(@Valid @ModelAttribute("categorie") Categorie categorie, BindingResult bindingResult, Model model) {
	        if (bindingResult.hasErrors()) {
	            return "view-categorie-form";
	        }

	        try {
	            categorieService.creer(categorie);
	            return "redirect:/categories";
	        } catch (BusinessException e) {
	            model.addAttribute("businessError", e.getMessage());
	            return "view-categorie-form";
	        }
	    }

	    
	    @GetMapping("/modifier")
	    public String afficherFormulaireModification(@RequestParam("id") long id, Model model) {
	        // On demande au service de trouver le genre correspondant à l'ID
	        Categorie categorieToEdit = categorieService.chercherParId(id);

	        if (categorieToEdit != null) {
	            // On injecte le genre dans le modèle pour que Thymeleaf pré-remplisse les cases
	            model.addAttribute("categorie", categorieToEdit);
	            
	            return "view-categorie-form"; // On affiche le HTML
	        } else {
	            // Sécurité : si on bidouille l'URL avec un faux ID, on le renvoie à l'accueil
	            return "redirect:/categories"; 
	        }
	    }
	    
	    @PostMapping("/modifier")
	    public String modifierCategorie(@Valid @ModelAttribute("categorie") Categorie categorie, BindingResult bindingResult, Model model) {
	        
	        if (bindingResult.hasErrors()) {
	            return "view-categorie-form";
	        }

	        try {
	            categorieService.modifier(categorie); // Ton service reprend l'objet entier
	            return "redirect:/categories";
	        } catch (BusinessException e) {
	            e.getClefsExternalisations().forEach(cle -> {
	                bindingResult.reject(cle);
	            });
	            return "view-categorie-form";
	        }
	    }

	    @GetMapping("/supprimer")
	    public String supprimerGenre(@RequestParam("id") long id, @AuthenticationPrincipal UserDetails userDetails, Model model) {
	        if (userDetails == null) return "redirect:/login";

	        try {
	            categorieService.supprimer(id);
	            return "redirect:/categories";
	        } catch (BusinessException e) {
	            model.addAttribute("businessError", e.getMessage());
	            model.addAttribute("categories", categorieService.consulterCategories()); 
	            return "view-categories";
	        }
	    }

	    // --- Injections automatiques pour les formulaires ---
	    
	    @ModelAttribute("categoriesEnSession")
	    public List<Categorie> chargerCategories() {
	        return categorieService.afficher(); // Attention, vérifie que la méthode s'appelle bien "consulterGenres()" au pluriel dans ton service !
	    }
	}
