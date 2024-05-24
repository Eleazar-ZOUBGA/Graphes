package org.insa.graphs.algorithm.shortestpath;

import org.insa.graphs.model.Graph;
import org.insa.graphs.model.Node;

public class AStarAlgorithm extends DijkstraAlgorithm {

    public AStarAlgorithm(ShortestPathData data) {
        super(data);
    }

    @Override
    public void BuildLabels(Label[] labels) {
        final ShortestPathData data = getInputData();
        Graph graph = data.getGraph();
        final int nbNodes = graph.size();
        // INITIALISATION
        for (int i = 0; i < nbNodes; i++) {
            Node node_i = graph.getNodes().get(i);
            Label label_i = new LabelStar(node_i, false, (int) Double.POSITIVE_INFINITY, null, data.getDestination(), data);
            labels[i] = label_i;
            //System.out.println("Initialisation");
        }
    }

}
