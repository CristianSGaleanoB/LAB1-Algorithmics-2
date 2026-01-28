import java.util.*;

public class Roomba {
    private static final char INIT = 'S';
    private static final char DIRTY = '+';
    private static final char CLEAN = '.';
    private static final char OBSTACLE = '#';

    private char[][] map;
    private int rows;
    private int cols;
    private Map<Integer, List<Integer>> adjList = new HashMap<>();
    private int startNodeId;
    private int energyUsed =  0;

    public Roomba(char[][] map) {
        this.map = map;
        this.rows = map.length;
        this.cols = map[0].length;
        buildGraph();

    }

    private boolean isValid(int r, int c) {
        return (r >= 0 && r < rows && c >= 0 && c < cols) && map[r][c] != OBSTACLE;
    }

    public int getStartNodeId() {
        return startNodeId;
    }

    public void buildGraph() {
        for (int r = 0; r < rows; r++){
            for (int c = 0; c < cols; c++){
                if (map[r][c] != OBSTACLE){
                    int id = r * cols + c;
                    adjList.putIfAbsent(id, new ArrayList<>());

                    if (map[r][c] == INIT){
                        this.startNodeId = id;
                    }

                    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
                    for (int[] d: directions ){
                        int nr = r + d[0], nc = c + d[1];
                        if (isValid(nr, nc)) {
                            int idNeighbor = nr * cols + nc;
                            adjList.get(id).add(idNeighbor);
                        }
                    }
                }
            }
        }
    }



    public void cleanBFS(){
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[rows* cols];
        int steps = 0;

        if (startNodeId == -1) return;

        queue.add(startNodeId);
        visited[startNodeId] = true;

        while (!queue.isEmpty()){
            int currentNodeId = queue.poll();
            steps++;

            int[] coords = toCoords(currentNodeId);
            int r = coords[0];
            int c = coords[1];

            if (map[r][c] == DIRTY){
                map[r][c] = CLEAN;
            }

            printStep(currentNodeId, steps);

            for (int neighbor : adjList.get(currentNodeId)){
                if (!visited[neighbor]){
                    visited[neighbor] = true;
                    queue.add(neighbor);

                    energyUsed ++;
                }
            }
        }

        System.out.println("Total energy used: " + energyUsed);
    }

    public void cleanDFS(){
        boolean[] visited = new boolean[rows* cols];
        this.energyUsed = 0;

        System.out.println("--- Starting DFS exploration ---");
        if (startNodeId != -1){
            dfsRecursive(startNodeId, visited, 1);
        }

        System.out.println("Cleaning already finished with DFS. Total energy used: " + energyUsed);
    }

    private void dfsRecursive(int currentNodeId, boolean[] visited, int steps){
        visited[currentNodeId] = true;

        int[] coords = toCoords(currentNodeId);
        int r = coords[0];
        int c = coords[1];

        if (map[r][c] == DIRTY) map[r][c] = CLEAN;

        printStep(currentNodeId, steps);

        for (int neighbor : adjList.get(currentNodeId)){
            if (!visited[neighbor]){
                energyUsed ++;
                dfsRecursive(neighbor, visited, steps + 1);

                energyUsed ++;
                System.out.println("--- Going back ---");
                printStep(currentNodeId, steps);
            }
        }
    }

    private int[] toCoords(int id) {
        return new int[] { id / cols, id % cols };
    }

    public void printStep(int currentNodeId, int stepNumber) {
        int[] coords = toCoords(currentNodeId);
        int r = coords[0];
        int c = coords[1];

        System.out.println("Step " + stepNumber + " (Energy: " + energyUsed + ")");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (i == r && j == c) {
                    System.out.print('O' + " ");
                } else {
                    System.out.print(map[i][j] + " ");
                }
            }
            System.out.println();
        }
        System.out.println("---------------");
    }

    public static void main(String[] args) {
        char[][] map = {
                {'S', '+', '+', '#'},
                {'#', '+', '+', '+'},
        };

        Roomba roombaBFS = new Roomba(map);
        roombaBFS.cleanBFS();


        char[][] map2 = {
                {'S', '+', '+', '#'},
                {'#', '+', '+', '+'},
        };
        Roomba roombaDFS = new Roomba(map2);
        roombaDFS.cleanDFS();
    }


}
