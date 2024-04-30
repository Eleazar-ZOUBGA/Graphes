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

    // Verify if some node is not marked : 
    // EQUIVALENT TO ISEMPTY()
    private boolean is_not_marked(List<Label> Labels){
        boolean res = false;
        for(int i = 0; i < Labels.size(); i++){
            if(Labels.get(i).marque == false){
                res = true;
                break;
            }
        }
        return res;
    }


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

        /*
        // Initialize array of distances.
        double[] distances = new double[nbNodes];
        Arrays.fill(distances, Double.POSITIVE_INFINITY);
        distances[data.getOrigin().getId()] = 0;
        */

        // Notify observers about the first event (origin processed).
        notifyOriginProcessed(data.getOrigin());

        /*
        // Initialize array of predecessors.
        Arc[] predecessorArcs = new Arc[nbNodes];
        */

        // Actual algorithm, we will assume the graph does not contain negative
        // cycle...
        is_not_marked

        //Tas pour les sommets non marques
        BinaryHeap <Label> heap = new BinaryHeap<Label>();

        //Tableau de labels : tous les labels
        List<Label> allLabels;


        //INITIALISATION
        for (int i=1; i< graph.getNodes().size();i++) {
            Node node_i = graph.getNodes().get(i);
            Label label_i = new Label(node_i, false, (int)Double.POSITIVE_INFINITY, null);
            allLabels.add(label_i);
        }

        Label LabelOrigin = new Label(data.getOrigin(), false, 0);
        heap.insert(LabelOrigin);

        

        //ITERATION
        while(is_not_marked(allLabels)) {
            Label x = heap.findMin();
            x.marque = true;

            for(Arc arc: x.getSommet().getSuccessors()){


            }
        }














        // Destination has no predecessor, the solution is infeasible...
        if (predecessorArcs[data.getDestination().getId()] == null) {
            solution = new ShortestPathSolution(data, Status.INFEASIBLE);
        }
        else {

            // The destination has been found, notify the observers.
            notifyDestinationReached(data.getDestination());

            // Create the path from the array of predecessors...
            ArrayList<Arc> arcs = new ArrayList<>();
            Arc arc = predecessorArcs[data.getDestination().getId()];
            while (arc != null) {
                arcs.add(arc);
                arc = predecessorArcs[arc.getOrigin().getId()];
            }

            // Reverse the path...
            Collections.reverse(arcs);

            // Create the final solution.
            solution = new ShortestPathSolution(data, Status.OPTIMAL, new Path(graph, arcs));
        }

        return solution;
    }

}