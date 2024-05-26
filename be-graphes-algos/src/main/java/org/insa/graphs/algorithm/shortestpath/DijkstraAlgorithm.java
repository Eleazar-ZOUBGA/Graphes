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

public class DijkstraAlgorithm extends ShortestPathAlgorithm {

    public DijkstraAlgorithm(ShortestPathData data) {
        super(data);
    }

    @Override
    protected ShortestPathSolution doRun() {
        final ShortestPathData data = getInputData();
        System.out.println("Entree code" + data.getOrigin() + data.getDestination());

        // TODO:
        // Retrieve the graph.
        Graph graph = data.getGraph();
        final int nbNodes = graph.size();

        // Tas Labélisé pour les sommets marques
        BinaryHeap<Label> heap = new BinaryHeap<Label>();

        // Tableau de labels : tous les labels
        // List<Label> allLabels; C'est mieux que l'on fasse un tableau plutôt qu'une
        // liste:
        Label[] allLabels = new Label[nbNodes];

        BuildLabels(allLabels, data);
        
        // Predecesseurs :
        Arc[] allpredArcs = new Arc[nbNodes];

        Label LabelOrigin = newLabel(data.getOrigin(), true, 0, null, data); // Le sommet origine est marqué car on connait son coût
        allLabels[LabelOrigin.getSommet().getId()] = LabelOrigin;                
        
        heap.insert(LabelOrigin);

        // Notify observers about the first event (origin processed).
        notifyOriginProcessed(data.getOrigin());

        // ITERATION
        Label x = heap.findMin();
        while (!heap.isEmpty() && x.getSommet() != data.getDestination()) {
            //System.out.println("Entree while noeud : " + x.getSommet());
            
            
            heap.deleteMin(); // Une fois que le sommet est marqué, on peut le supprimer du tas
            x.marque = true;

            // Notify observers that the node has been marked :
            notifyNodeMarked(x.getSommet());

            for (Arc arc : x.getSommet().getSuccessors()) {
                Node y = arc.getDestination(); // C'est tous les successeurs de x
                // Récupérons le label pour y :
                Label label_y = allLabels[y.getId()];


                if (label_y.marque == false && data.isAllowed(arc)) {
                    double newCost = x.getCost() + data.getCost(arc); // Calcul du nouveau cout
                    double oldCost = label_y.getTotalCost();

                    if (Double.isInfinite(oldCost) && Double.isFinite(newCost)) {
                        notifyNodeReached(arc.getDestination());
                    }

                    // le cout compare est different du nouveau cout : pour le cas Astar, il ne faut pas oublier d'y rajouter le cout jusqu'a la destination 
                    if ((newCost + label_y.getTotalCost() - label_y.getCost()) < oldCost || Double.isInfinite(oldCost)) {
                        if (label_y.marque == true && Double.isFinite(oldCost)) {
                            heap.remove(label_y);
                        }
                        label_y.cout_realise = newCost; // Mise à jour du coût
                        label_y.arc_pere = arc; // Mis à jour du prédécesseur pour y
                        allLabels[y.getId()] = label_y;
                        heap.insert(label_y);
                        allpredArcs[arc.getDestination().getId()] = arc;
                    }
                }
            }
            if (!heap.isEmpty()) x = heap.findMin();
        }

        ShortestPathSolution solution = null;

        // Destination has no predecessor, the solution is infeasible...
        if (allpredArcs[data.getDestination().getId()] == null) {
            System.out.println("The path");
            solution = new ShortestPathSolution(data, Status.INFEASIBLE);
            System.out.println("is not found");

        } else {
            //System.out.println("The path is found");
            // The destination has been found, notify the observers.
            notifyDestinationReached(data.getDestination());


            // Create the path from the array of predecessors...
            ArrayList<Arc> arcs = new ArrayList<>();

            Node dest = data.getDestination();
            //Node ori = data.getOrigin();
            Label lab = allLabels[dest.getId()];
            while (lab.getSom_per() != null){
                arcs.add(lab.getSom_per());

                // remonter
                dest = lab.getSom_per().getOrigin();
                lab = allLabels[dest.getId()];
            }


            // Reverse the path...
            Collections.reverse(arcs);

            // Create the final solution.
            solution = new ShortestPathSolution(data, Status.OPTIMAL, new Path(graph, arcs));
        }

        return solution;
    }

    protected void BuildLabels(Label[] labels, ShortestPathData data) {
        
        Graph graph = data.getGraph();
        final int nbNodes = graph.size();
        // INITIALISATION
        for (int i = 0; i < nbNodes; i++) {
            Node node_i = graph.getNodes().get(i);
            Label label_i = newLabel(node_i, false, Double.POSITIVE_INFINITY, null, data);
            labels[i] = label_i;
            //System.out.println("Initialisation");
        }
    }

    protected Label newLabel(Node node, boolean mrq, double cr, Arc pere, ShortestPathData data) {
        return new Label(node, mrq, cr, pere);
    }

}