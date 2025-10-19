import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Implementation{

    static class Edge{
        int src, dest, wt;

        public Edge(int src, int dest, int wt) {
            this.src=src;
            this.dest=dest;
            this.wt=wt;
        }
    }

    //   V=vertices, E=Edges
    public static void bfs(ArrayList<Edge>[] graph){  // TC = O(V+E)
        Queue<Integer> q = new LinkedList<>();
        boolean[] isVisited = new boolean[graph.length];

        q.add(0);  // source = 0
         while(!q.isEmpty()){
            int curr = q.remove();
            if(!isVisited[curr]){
                System.out.print(curr + " ");
                isVisited[curr]=true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    q.add(graph[curr].get(i).dest);
                }
            }
         }
    }

    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] isVisited){
        isVisited[curr]=true;
        System.out.print(curr + " ");
        
        for(int i = 0; i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!isVisited[e.dest]){
                dfs(graph, e.dest, isVisited);
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        /*             (2)
         *         0 ------ 2
         *                 / \
         *            (1) /   \ (4)
         *               /     \
         *              1-------3
         *              |  (3)
         *          (5) |
         *              |
         *              4
         * 
         *          A  Graph .
         */

         int V = 5;  // vertices
         ArrayList<Edge>[] graph = new ArrayList[V];
         for(int i = 0;i<V;i++){
            graph[i] = new ArrayList<>();
         }

        //  // for vertex - 0
        //  graph[0].add(new Edge(0, 2, 2));

        //  // for vertex - 1
        //  graph[1].add(new Edge(1, 2, 1));
        //  graph[1].add(new Edge(1, 3, 3));
        //  graph[1].add(new Edge(1, 4, 5));

        //  // for vertex - 2
        //  graph[2].add(new Edge(2, 0, 2));
        //  graph[2].add(new Edge(2, 1, 1));
        //  graph[2].add(new Edge(2, 3, 4));

        //  // for vertex - 3
        //  graph[3].add(new Edge(3, 1, 3));
        //  graph[3].add(new Edge(3, 2, 4));

        //  // for vertex - 4
        //  graph[4].add(new Edge(4, 1, 5));



        // For vertex 0
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        // For vertex 1
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        // For vertex 2
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        // For vertex 3
        graph[3].add(new Edge(3, 1, 1));

        // For vertex 4
        graph[4].add(new Edge(4, 2, 1));




         //  To get the neighbours
         //  neighbours of x :
         int x = 2;
         for(int i = 0 ;i<graph[x].size();i++){
            Edge e = graph[x].get(i);
            System.out.print(e.dest + " ");
         }
         System.out.println();

        System.out.print("BFS : ");
        bfs(graph);
        System.out.println();
        
        System.out.print("DFS : ");
        dfs(graph, 0, new boolean[graph.length]);
        System.out.println();
    }
}