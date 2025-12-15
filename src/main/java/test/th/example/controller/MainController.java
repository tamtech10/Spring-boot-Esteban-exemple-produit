package test.th.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import test.th.example.model.Produit;
import test.th.example.service.ExempleService;

@Controller
public class MainController {

    private ExempleService exempleService;

    public MainController(ExempleService exempleService) {
        this.exempleService = exempleService;
    }

    @GetMapping("/")
    public String getIndex(Model model) {
        model.addAttribute("pays", "france");
        model.addAttribute("prenom", exempleService.getPrenom());
        Produit produit = exempleService.getProduit(2);
        System.out.println(produit.getId());
        model.addAttribute("produit", exempleService.getProduit(2));
        model.addAttribute("numbers", exempleService.getList());
        model.addAttribute("Produit", exempleService.getListProduits()); //id nazovemo kako zelimo
        return "index";
    }

    @GetMapping("/detail/{id}")
    public String getDetails(Model model, @PathVariable Integer id) {
        model.addAttribute("produit", exempleService.getProduit(id));
        return "details";
    }

    @GetMapping("/form-produit")
    public String getFormProduit(Model model) {
//        object vide disponible dans la vue
        model.addAttribute("produit", new Produit());
//        fichie html
        return "form-produit";
    }

    @PostMapping("/add-produit")
//    Annotation @ModelAttribute pour recupere l'object vide rempli grace au formulaire
    public String addProduit(@ModelAttribute Produit p, Model model) {
//      On ajoute le produit a la base de donne/liste
        exempleService.addProduit(p);

//     On renvoi sur la page principale
        return "redirect:/";
    }

    @GetMapping("/test")
    public String getTest() {
        return "test";
    }
}