package org.insa.graphs.algorithm.shortestpath;

import org.insa.graphs.model.Arc;
import org.insa.graphs.model.Graph;
import org.insa.graphs.model.Node;

public class AStarAlgorithm extends DijkstraAlgorithm {

    public AStarAlgorithm(ShortestPathData data) {
        super(data);
    }

    

    protected Label newLabel(Node node, boolean mrq, double cr, Arc pere, ShortestPathData data) {
        return new LabelStar(node, mrq, cr, pere, data);
    }

}
