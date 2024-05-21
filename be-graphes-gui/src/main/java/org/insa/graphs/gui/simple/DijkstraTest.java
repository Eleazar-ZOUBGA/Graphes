package org.insa.graphs.gui.simple;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import org.insa.graphs.gui.drawing.Drawing;
import org.insa.graphs.gui.drawing.components.BasicDrawing;
import org.insa.graphs.model.Graph;
import org.insa.graphs.model.Path;
import org.insa.graphs.model.io.BinaryGraphReader;
import org.insa.graphs.model.io.BinaryPathReader;
import org.insa.graphs.model.io.GraphReader;
import org.insa.graphs.model.io.PathReader;
import org.insa.graphs.algorithm.*;
import org.insa.graphs.algorithm.AbstractSolution.Status;
import org.insa.graphs.algorithm.shortestpath.BellmanFordAlgorithm;
import org.insa.graphs.algorithm.shortestpath.DijkstraAlgorithm;
import org.insa.graphs.algorithm.shortestpath.ShortestPathAlgorithm;
import org.insa.graphs.algorithm.shortestpath.ShortestPathData;
import org.insa.graphs.algorithm.shortestpath.ShortestPathSolution;
import org.insa.graphs.model.Node;
import java.lang.Math;
import java.util.*;
import org.insa.graphs.algorithm.AbstractInputData;


public class DijkstraTest {
    /**
     * Create different solutions for the dijkstra's algorithm and bellmanford's algorithm.
     * 
     * @return The created paths.
     * 
     * @throws Exception if something wrong happens when creating the graph.
     */

    public static Node startNode; // Identifiant du noeud de départ pour les tests
    public static Node lastNode; // Identifiant du dernier noeud pour les tests

    public static Drawing createDrawing() throws Exception {
        BasicDrawing basicDrawing = new BasicDrawing();
        SwingUtilities.invokeAndWait(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("BE Graphes - Launch");
                frame.setLayout(new BorderLayout());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
                frame.setSize(new Dimension(800, 600));
                frame.setContentPane(basicDrawing);
                frame.validate();
            }
        });
        return basicDrawing;
    }

    public static void main(String[] args) throws Exception {

        // Visit these directory to see the list of available files on Commetud.

        // Test sur le même graphe mais avec plusieurs noeuds différents : 

        final String mapName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Maps/haute-garonne.mapgr";
        final String pathName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Paths/path_fr31_insa_bikini_canal.path";

        //final String mapName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Maps/haute-garonne.mapgr";
        //final String pathName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Paths/path_fr31_insa_aeroport_time.path";

        //final String mapName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Maps/belgium.mapgr";
        //final String pathName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Paths/path_be_173101_302442.path";


        // Create a graph reader.
        final GraphReader reader = new BinaryGraphReader(
                new DataInputStream(new BufferedInputStream(new FileInputStream(mapName))));

        // TODO: Read the graph.
        final Graph graph = reader.read();

        // Create the drawing:
        final Drawing drawing = createDrawing();

        // TODO: Draw the graph on the drawing.
        drawing.drawGraph(graph);

        // TODO: Create a PathReader.
        final PathReader pathReader =  new BinaryPathReader(
            new DataInputStream(new BufferedInputStream(new FileInputStream(pathName))));

        // TODO: Read the path.
        final Path path = pathReader.readPath(graph);

        // TODO: Draw the path.
        drawing.drawPath(path);

        ShortestPathSolution solutionDijkstra = null; // Variable de retour pour l'algorithme de Dijkstra
        ShortestPathSolution solutionBellmanFord = null; // Variable de retour pour l'algorithme de BellmanFord
        List<Node> allNodes = graph.getNodes(); //Récupérer la liste des noeuds du graph donnés
    
        for(int i = 0; i < graph.size(); i++){
            startNode = graph.getNodes().get((int) Math.random()*(graph.size()-1));
            lastNode = graph.getNodes().get((int) Math.random()*(graph.size()-1));
            ArcInspector graphInspector = ArcInspectorFactory.getAllFilters().get(0);
            final ShortestPathData data = new ShortestPathData(graph, startNode, lastNode, graphInspector);
            DijkstraAlgorithm D = new DijkstraAlgorithm(data);
            BellmanFordAlgorithm B = new BellmanFordAlgorithm(data);
            solutionDijkstra = D.run();
            solutionBellmanFord = B.run();
            /*
             * Pour que les testes soient valides, il faut 
             * comparer les distances retournées 
             * et comparer également les temps mis par les différents algorithmes pour les parcourir
             */

            //solutionDijkstra.equals(B)
        }

    }

    
}
