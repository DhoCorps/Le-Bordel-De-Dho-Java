package com.dho.LeBordelDeDho.controller;


import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.dho.LeBordelDeDho.bll.MarqueService;
import com.dho.LeBordelDeDho.bo.Marque;
import com.dho.LeBordelDeDho.exceptions.BusinessException;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/marques")
@SessionAttributes({ "marquesEnSession" }) 
public class MarqueController {	    private final MarqueService marqueService;

    public MarqueController(MarqueService marqueService) {
        this.marqueService = marqueService;
    }

    @GetMapping
    public String afficher(Model model) { 
        List<Marque> marques = marqueService.afficher(); 
        model.addAttribute("marques", marques); 
        return "view-marques";
    }

    @GetMapping(value = "/detail", params = "id")
    public String afficherParId(@RequestParam("id") long id,
                                @SessionAttribute(name = "membreEnSession", required = false) Membre membre,
                                      Model model) {

        Marque marque = marqueService.chercherMarqueParId(id);
        model.addAttribute("marque", marque);

        model.addAttribute("action", "");
        model.addAttribute("titreForm", "Détail de la marque");

        return "view-marque-detail";
    }

    @GetMapping("/creer")
    public String creer(Model model) {
        model.addAttribute("marque", new Marque());
        return "view-marque-form";
    }

    @PostMapping("/creer")
    public String creerPost(@Valid @ModelAttribute("marque") Marque marque, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "view-marque-form";
        }

        try {
            marqueService.creer(marque);
            return "redirect:/marques";
        } catch (BusinessException e) {
            model.addAttribute("businessError", e.getMessage());
            return "view-marque-form";
        }
    }


    @GetMapping("/modifier")
    public String afficherFormulaireModification(@RequestParam("id") long id, Model model) {
        Marque marqueToEdit = marqueService.chercherMarqueParId(id);

        if (marqueToEdit != null) {
            model.addAttribute("marque", marqueToEdit);

            return "view-marque-form"; 
        } else {
            return "redirect:/marques";
        }
    }

    @PostMapping("/modifier")
    public String modifier(@Valid @ModelAttribute("marque") Marque marque, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            return "view-marque-form";
        }

        try {
            marqueService.modifier(marque); 
            return "redirect:/marques";
        } catch (BusinessException e) {
            model.addAttribute("businessError", e.getMessage());
            return "view-marque-form";
        }
    }

    @GetMapping("/supprimer")
    public String supprimer(@RequestParam("id") long id, Model model) {
        try {
            marqueService.supprimer(id);
            return "redirect:/marques";
        } catch (BusinessException e) {
            model.addAttribute("businessError", e.getMessage());
            model.addAttribute("marques", marqueService.afficher());
            return "view-marques";
        }
    }

    @ModelAttribute("marquesEnSession")
    public List<Marque> chargerMarques() {
        return marqueService.afficher(); 
    }
}
