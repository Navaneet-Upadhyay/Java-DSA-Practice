package BackTracking.Practice;

/*
Rat in a Maze
You are given a starting position for a rat which is stuck in a maze at an initial point (0, 0) (the
maze can be thought of as a 2-dimensional plane). The maze would be given in the form of a
square matrix of order N * N where the cells with value 0 represent the maze’s blocked
locations while value 1 is the open/available path that the rat can take to reach its destination.
The rat's destination is at (N - 1, N - 1).
Your task is to find all the possible paths that the rat can take to reach from source to
destination in the maze.
The possible directions that it can take to move in the maze are 'U'(up) i.e. (x, y - 1) , 'D'(down)
i.e. (x, y + 1) , 'L' (left) i.e. (x - 1, y), 'R' (right) i.e. (x + 1, y).
 */
public class Q1 {
    public static void directions(int[][]maze,int i ,int j,String str, boolean [][] visited){
        if(i < 0 || j < 0 || i >= maze.length || j >= maze.length){
            return ;
        }
        if(maze[i][j]==0 || visited[i][j]){
           return ;
        }
        if (i == maze.length - 1 && j == maze.length - 1) {
            System.out.println(str);
            return;
        }

        visited[i][j] = true;

        // Explore R, D, L, U
        directions(maze, i, j + 1, str + "R", visited);
        directions(maze, i + 1, j, str + "D", visited);
        directions(maze, i, j - 1, str + "L", visited);
        directions(maze, i - 1, j, str + "U", visited);

        visited[i][j] = false; // Backtracking
    }
    public static void main(String[] args) {
        int maze[][] = {
                { 1, 1, 1, 1 },
                { 1, 0, 1, 1 },
                { 1, 1, 1, 0 },
                { 0, 1, 1, 1 }
        };
        boolean[][] visited = new boolean[maze.length][maze.length];
        directions(maze, 0, 0, "",visited);
    }
}
