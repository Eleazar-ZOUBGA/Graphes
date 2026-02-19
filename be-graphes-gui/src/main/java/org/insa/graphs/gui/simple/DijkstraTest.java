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
import org.insa.graphs.algorithm.shortestpath.AStarAlgorithm;
import org.insa.graphs.algorithm.shortestpath.BellmanFordAlgorithm;
import org.insa.graphs.algorithm.shortestpath.DijkstraAlgorithm;
import org.insa.graphs.algorithm.shortestpath.ShortestPathAlgorithm;
import org.insa.graphs.algorithm.shortestpath.ShortestPathData;
import org.insa.graphs.algorithm.shortestpath.ShortestPathSolution;
import org.insa.graphs.model.Node;
import java.lang.Math;
import java.util.*;
import java.lang.Float;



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

        final String mapName = "C:\\Users\\eleaz\\OneDrive\\Documents\\Cours 3ème Année\\2e semestre\\Be_Graphe\\Graphes-et-Algorithmes\\Maps/insa.mapgr";
        //final String pathName = "/home/eleazar/Documents/Be_Graph/Graphes-et-Algorithmes/Paths/path_fr31_insa_bikini_canal.path";

        //final String mapName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Maps/haute-garonne.mapgr";
        //final String pathName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Paths/path_fr31_insa_aeroport_time.path";

        //final String mapName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Maps/belgium.mapgr";
        //final String pathName = "/mnt/commetud/3eme Annee MIC/Graphes-et-Algorithmes/Paths/path_be_173101_302442.path";


        // Create a graph reader.
        final GraphReader reader = new BinaryGraphReader(
                new DataInputStream(new BufferedInputStream(new FileInputStream(mapName))));

        // TODO: Read the graph.
        final Graph graph = reader.read();

        /*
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
        drawing.drawPath(path);*/


        ShortestPathSolution solutionBellmanFord = null; // Variable de retour pour l'algorithme de BellmanFord
        ShortestPathSolution solutionDijkstra = null; // Variable de retour pour l'algorithme de Dijkstra
        ShortestPathSolution solutionDijkstra2 = null; // Variable de retour pour l'algorithme de Dijkstra
        ShortestPathSolution solutionAStar = null; // Variable de retour pour l'algorithme de BellmanFord
        List<Node> allNodes = graph.getNodes(); //Récupérer la liste des noeuds du graph donnés

        long beginBel, endBel, beginDij, endDij, beginAStar, endAStar, beginDij2, endDij2 = 0L;
        long somD = 0L;
        long somD2 = 0L;
        long somA = 0L;


        int nbr_fail = 0;
        // Test pour tous les arcs autorisés
        for(int j = 0; j < 100; j++){   // j<graph.size()
            Random r = new Random();
            Random s = new Random();
            startNode = allNodes.get((int) r.nextInt(graph.size()));
            lastNode = allNodes.get((int) s.nextInt(graph.size()));
            ArcInspector graphInspector = ArcInspectorFactory.getAllFilters().get(1); // i est itéré pour toutes les conditions de arcinspector, tous les types de scénarios
            ArcInspector graphInspector2 = ArcInspectorFactory.getAllFilters().get(2);
            final ShortestPathData data = new ShortestPathData(graph, startNode, lastNode, graphInspector);
            final ShortestPathData data2 = new ShortestPathData(graph, startNode, lastNode, graphInspector2);
            BellmanFordAlgorithm B = new BellmanFordAlgorithm(data);
            DijkstraAlgorithm D = new DijkstraAlgorithm(data);
            DijkstraAlgorithm D2 = new DijkstraAlgorithm(data2);
            AStarAlgorithm A = new AStarAlgorithm(data);

            beginBel = System.nanoTime();
            solutionBellmanFord = B.run();
            endBel = System.nanoTime();
            long timeBel = endBel - beginBel ;

            beginDij = System.nanoTime();
            solutionDijkstra = D.run();
            endDij = System.nanoTime();
            long timeDij = endDij - beginDij ;

            beginDij2 = System.nanoTime();
            solutionDijkstra2 = D2.run();
            endDij2 = System.nanoTime();
            long timeDij2 = endDij2 - beginDij2 ;

            beginAStar = System.nanoTime();
            solutionAStar = A.run();
            endAStar = System.nanoTime();
            long timeAStar = endAStar - beginAStar;
            long timeDijS = timeDij/(long)1000000;
            long timeAStarS = timeAStar/(long)1000000;



            //Vérification Dijkstra
            if (solutionBellmanFord.getStatus() !=  Status.INFEASIBLE) {
                float lenB = solutionBellmanFord.getPath().getLength();
                float lenD = solutionDijkstra.getPath().getLength();
                float lenA = solutionAStar.getPath().getLength();
                if((Float.compare(lenB, lenD)) == 0 ){
                   //System.out.println("Length of B and D is the same");

                    //Si Dijkstra est correct, on vérifie AStar à partir de Dijkstra
                    if((Float.compare(lenD, lenA)) == 0 ){
                        //System.out.println("Length of D and A is the same");

                        //Comparer efficacité Dijkstra et AStar
                        System.out.println("Temps d'exécution Bel : " + timeBel);
                        System.out.println("Temps d'exécution Dijkstra : " + timeDij);
                        somA += timeAStar;
                        //System.out.println("Temps de début Dijkstra : " + beginDij);
                        //System.out.println("Temps de fin Dijkstra : " + endDij);
                        System.out.println("Temps d'exécution AStar : " + timeAStar);
                        somD += timeDij;
                        somD2 += timeDij2;
                        //System.out.println("Temps de début AStar : " + beginAStar);
                        //System.out.println("Temps de fin AStar : " + endAStar);
                    }
                    else{
                        System.out.println("Length of D and A isn't the same, FAIL");
                        nbr_fail++;
                        //System.out.println("Noeud d'origine : " + solutionDijkstra.getPath().getOrigin().getId());
                        //System.out.println("Noeud de destination : " + solutionDijkstra.getPath().getDestination().getId());
                    }

                }
                else{
                    System.out.println("Length of B and D isn't the same, FAIL");
                    //System.out.println("Noeud d'origine : " + solutionDijkstra.getPath().getOrigin().getId());
                    //System.out.println("Noeud de destination : " + solutionDijkstra.getPath().getDestination().getId());
                }
            }
            else
            {
                System.out.println("pas de chemin trouve pour B, on ne compare pas");
            }

        }

        long moyA = somA / (long)(100-nbr_fail);
        long moyD = somD / (long)(100-nbr_fail);
        long moyD2 = somD2 / (long)(100-nbr_fail);

        System.out.println("La moyenne du temps d'exécution de DijkstraShortest est : " + moyD);
        System.out.println("La moyenne du temps d'exécution de DijkstraFastest est : " + moyD2);
        System.out.println("La moyenne du temps d'exécution de A star est : " + moyA);
        

    }

    
}
