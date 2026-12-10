import java.nio.file.*;
import java.util.*;
public class StudentTests {
    static void check(boolean value) { if(!value)throw new AssertionError(); }
    public static void main(String[] args) throws Exception {
        Graph graph=new Graph();
        for(int i=1;i<=3;i++)graph.addStop(new Stop(i,"Stop "+i,0,0));
        graph.addEdge(1,2,5,1);graph.addEdge(2,3,5,1);graph.addEdge(1,3,20,2);
        DijkstraSolver solver=new DijkstraSolver();
        check(solver.findShortestPath(graph,1,1,2).totalDistance==0);
        check(solver.findShortestPath(graph,1,3,2).totalDistance==10);
        check(solver.findShortestPath(graph,1,3,1).path.size()==2);
        check(solver.findShortestPath(graph,3,1,2)==null);
        try { solver.findShortestPath(graph,9,1,2);throw new AssertionError(); } catch(IllegalArgumentException expected){}
        check(new FileParser().createGraphFromFiles().getStopCount()>0);
        Path folder=Files.createTempDirectory("route-test");
        try {
            Files.writeString(folder.resolve("Stop.txt"),"id;name;x;y\n1;A;0;0\n2;B;1;1\n");
            Files.writeString(folder.resolve("Line.txt"),"id;name\n1;One\n");
            Files.writeString(folder.resolve("Trip.txt"),"line;dir;order;stop\n1;0;2;2\n1;0;1;1\n");
            Files.writeString(folder.resolve("Distance.txt"),"from;to;distance\n");
            try { new FileParser().createGraphFromFiles(folder);throw new AssertionError(); } catch(IllegalArgumentException expected){}
            Files.writeString(folder.resolve("Distance.txt"),"from;to;distance\n1;2;50\n");
            check(solver.findShortestPath(new FileParser().createGraphFromFiles(folder),1,2,2).totalDistance==50);
        } finally {
            try(var paths=Files.walk(folder)) { for(Path p:paths.sorted(Comparator.reverseOrder()).toList())Files.delete(p); }
        }
        System.out.println("Route tests passed");
    }
}
