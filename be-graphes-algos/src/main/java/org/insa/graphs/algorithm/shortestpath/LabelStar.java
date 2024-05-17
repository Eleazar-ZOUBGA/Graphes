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


    public LabelStar(Node node, boolean mrq, int cr, Arc pere, Node dest) {
        super(node, mrq, cr, pere);
        cout_dest = (int)node.getPoint().distanceTo(dest.getPoint());
    }

   // public Node cur_som = 

    public int cout_dest; // Cout depuis le sommet jusqu'à la destination

    public int getTotalCost(){
        return cout_realise + cout_dest; // Cout total
    } 

}