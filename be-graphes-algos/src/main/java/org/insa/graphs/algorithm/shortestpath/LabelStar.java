package org.insa.graphs.algorithm.shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.insa.graphs.algorithm.AbstractInputData;
import org.insa.graphs.algorithm.AbstractSolution.Status;
import org.insa.graphs.model.Arc;
import org.insa.graphs.model.Graph;
import org.insa.graphs.model.Node;
import org.insa.graphs.model.Path;
import org.insa.graphs.algorithm.utils.*;


public class LabelStar extends Label {


    public LabelStar(Node node, boolean mrq, int cr, Arc pere, Node dest, ShortestPathData data) {
        super(node, mrq, cr, pere);
        if (data.getMode() == AbstractInputData.Mode.LENGTH) {
            cout_dest = (int)node.getPoint().distanceTo(dest.getPoint()); //probleme : dans le cas du Fastest path, le cout estimé à la destination doit être converti en la bonne unité
        }
        else {
            double vitesse = data.getGraph().getGraphInformation().getMaximumSpeed() * 1000 / 3600; /////getMaximumSpeed is in kmph
            cout_dest = (int)node.getPoint().distanceTo(dest.getPoint()) / (int)vitesse; //probleme : dans le cas du Fastest path, le cout estimé à la destination doit être converti en la bonne unité
        }

    }

   // public Node cur_som = 

    public int cout_dest; // Cout noeud -> destination

    public int getTotalCost(){
        return cout_realise + cout_dest; // Cout total : origine -> noeud + noeud -> destination
    } 

}