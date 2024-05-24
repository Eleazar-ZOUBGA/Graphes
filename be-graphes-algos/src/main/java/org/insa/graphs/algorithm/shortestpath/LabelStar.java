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


    public double cout_dest; // Cout noeud -> destination

    public LabelStar(Node node, boolean mrq, double cr, Arc pere, Node dest, ShortestPathData data) {
        super(node, mrq, cr, pere);
        if (data.getMode() == AbstractInputData.Mode.LENGTH) { //Avec != on règle le pb du rectangle (carte : insa, noeuds : 1336 et 1173) mais AStar prend plus de temps que Dijkstra
            cout_dest = node.getPoint().distanceTo(dest.getPoint()); 
        }
        else {
            double vitesse = (double)(data.getGraph().getGraphInformation().getMaximumSpeed() / 3.6); // Je ne suis pas sur mais à revoir 1000 / 3600 
            cout_dest = (double)(node.getPoint().distanceTo(dest.getPoint()) / vitesse);
        }

    }


    public double getTotalCost(){
        return this.cout_realise + this.cout_dest; // Cout total : origine -> noeud + noeud -> destination
    } 

}