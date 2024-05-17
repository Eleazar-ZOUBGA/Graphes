package org.insa.graphs.algorithm.shortestpath;

import org.insa.graphs.model.Node;
import org.insa.graphs.model.Arc;

public class Label implements Comparable<Label>{

    private Node sommet_courant; // Sommet du Label
    boolean marque; // Vrai lorsque le coût min de ce sommet est définitivement connu par l'algorithme
    public int cout_realise; // Coût du plus court chemin
    public Arc sommet_pere; // Sommet précédent
    public Node som_dest; // Sommet destination

    public Node getSommet(){
        return this.sommet_courant;
    }

    public boolean getMarque(){
        return this.marque;
    }

    public int getPath_cost(){
        return this.cout_realise;
    }

    public Arc getSom_per(){
        return this.sommet_pere;
    }

    public int getCost(){
        return this.cout_realise;
    }

    public Node getDest_node(){
        return this.som_dest;
    }

    // Get Total cost : 
    public int getTotalCost(){
        return this.cout_realise;
    }

    // Associer un label a chaque noeud :
    public Label(Node node, boolean mrq, int cr){
        this.sommet_courant = node;
        this.marque = mrq;
        this.cout_realise = cr;
        this.sommet_pere = null;
    }

    // Associer un label a chaque noeud :
    public Label(Node node, boolean mrq, int cr, Arc pere){
        this.sommet_courant = node;
        this.marque = mrq;
        this.cout_realise = cr;
        this.sommet_pere = pere;
    }

    // Associer un label a chaque noeud :
    public Label(Node node, boolean mrq, int cr, Arc pere, Node dest){
        this.sommet_courant = node;
        this.marque = mrq;
        this.cout_realise = cr;
        this.sommet_pere = pere;
        this.som_dest = dest;
    }

    public int compareTo(Label Label2) {
        return this.getTotalCost() - Label2.getTotalCost();
    }
}
