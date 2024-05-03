package org.insa.graphs.algorithm.shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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
        ShortestPathSolution solution = null;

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

        // INITIALISATION
        for (int i = 1; i < graph.getNodes().size(); i++) {
            Node node_i = graph.getNodes().get(i);
            Label label_i = new Label(node_i, false, (int) Double.POSITIVE_INFINITY, null);
            // allLabels.add(label_i); // A revoir
        }

        // Predecesseurs :
        Arc[] allpredArcs = new Arc[nbNodes];

        Label LabelOrigin = new Label(data.getOrigin(), true, 0); // Le sommet origine est marqué car on connait son
                                                                  // coût
        heap.insert(LabelOrigin);

        // Notify observers about the first event (origin processed).
        notifyOriginProcessed(data.getOrigin());

        // ITERATION
        while (!heap.isEmpty()) {
            Label x = heap.findMin();
            heap.deleteMin(); // Une fois que le sommet est marqué, on peut le supprimer du tas
            x.marque = true;

            // Notify observers that the node has been marked :
            notifyNodeMarked(x.getSommet());

            for (Arc arc : x.getSommet().getSuccessors()) {
                Node y = arc.getDestination(); // C'est tous les successeurs de x
                // Créons un label pour y :
                Label label_y = allLabels[y.getId()];
                if (!label_y.marque == false) {
                    double newCost = x.getCost() + arc.getLength(); // Calcul du nouveau cout
                    if (newCost < label_y.getCost()) {
                        label_y.cout_realise = (int) newCost; // Mise à jour du coût
                        label_y.sommet_pere = arc; // Mis à jour du prédécesseur pour y
                        heap.insert(label_y);
                    }
                }
            }
        }
        // Destination has no predecessor, the solution is infeasible...
        if (allpredArcs[data.getDestination().getId()] == null) {
            solution = new ShortestPathSolution(data, Status.INFEASIBLE);
        } else {

            // The destination has been found, notify the observers.
            notifyDestinationReached(data.getDestination());

            // Create the path from the array of predecessors...
            ArrayList<Arc> arcs = new ArrayList<>();
            Arc arc = allpredArcs[data.getDestination().getId()];
            while (arc != null) {
                arcs.add(arc);
                arc = allpredArcs[arc.getOrigin().getId()];
            }

            // Reverse the path...
            Collections.reverse(arcs);

            // Create the final solution.
            solution = new ShortestPathSolution(data, Status.OPTIMAL, new Path(graph, arcs));
        }

        return solution;
    }

    /*
     * Crée et retourne le Label correspondant au Node
     * protected Label newLabel(Node node, ShortestPathData data) {
     * return new Label(node);
     * }
     * 
     * Retourne le nombre de sommets visités
     * public int getNbSommetsVisites() {
     * return this.nbSommetsVisites;
     * }
     */
}