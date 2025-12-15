package test.th.example.service;

import org.springframework.stereotype.Service;
import test.th.example.model.Produit;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExempleService {
    private String prenom = "Esteban";
    private List<Integer> list = new ArrayList<>();
//    private Produit produit = new Produit(1, "Banane", "Une banane jaune");
    private List<Produit> listProduits = new ArrayList<>();

    public ExempleService() {
        listProduits.add(new Produit(2, "Fleur", "Fleur bleu"));
        listProduits.add(new Produit(3, "T-shirt", "T-shirt vert"));
        listProduits.add(new Produit(4, "Voiture", "Bmw"));
    }

    public List<Produit> getListProduits() {
        return listProduits;
    }

    public Produit getProduit(Integer id) {
        for (Produit p : listProduits) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void setListProduits(List<Produit> listProduits) {
        this.listProduits = listProduits;
    }

//    public Produit getProduit() {
//        return produit;
//    }
//
//    public void setProduit(Produit produit) {
//        this.produit = produit;
//    }

    public String getPrenom() {
        return this.prenom;
    }

    public void setPrenom(final String prenom) {
        this.prenom = prenom;
    }

    public List<Integer> getList() {
        this.list.add(4);
        this.list.add(74);
        this.list.add(8);
        this.list.add(3);
        this.list.add(10);
        this.list.add(75);
        this.list.add(99);
        this.list.add(25);
        this.list.add(19);
        return this.list;
    }

    public void setList(final List<Integer> list) {
        this.list = list;
    }

    public void addProduit(Produit produit) {
        this.listProduits.add(produit);
    }
}