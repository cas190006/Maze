import java.util.Random;
import java.util.Scanner; 
import java.util.Arrays; 

public class Maze
{
    //creates a random maze based on size
    public static int[][] makeMaze(int n, int m) {
        //create empty maze and sets
        int[][] maze = new int[n][m];
        int[] sets = new int[n*m];
        //finds all possible edges of the maze
        String[] edges = getEdges(maze, n, m);
        Random rand = new Random();
        //sets the sets to point to nothing
        Arrays.fill(sets, -1);
        //boxes ever cell in the maze but leaves the entrance and exit open
        for (int[] row : maze) {
            Arrays.fill(row, 15);
        }
        maze[0][0] = 7;
        maze[maze.length-1][maze[0].length-1] = 13;
        //number of sets in the sets array
        int s = n*m;
        while (s > 1) {
            //choses a random edge to connect
            int e = rand.nextInt(edges.length);
            if (edges[e] != null) {
                //gets the vertices that are connected by the edge
                String[] p = edges[e].split(",");
                int x = Integer.parseInt(p[0]);
                int y = Integer.parseInt(p[1]);
                //unites them it they don't share the same root, breaks the wall disconnecting them
                //decreases the number of sets, and deletes the edge from the edges list
                if (find(sets, x) != find(sets, y)) {
                    union(sets, find(sets, x), find(sets, y));
                    mazeUnion(maze, x, y);
                    s--;
                    edges[e] = null;
                }
            }
        }
        return maze;
    }
    
    //gets all possible edges from an n*m maze
    public static String[] getEdges(int[][] maze, int n, int m) {
        //creates an edges array to contain every edge
        String[] edges = new String[n*(m-1) + m*(n-1)];
        //starting cell 
        int x = 0;
        for (int i = 0; i < edges.length; i++) {
            int c = x % maze[0].length;
            int r = (x-c)/maze[0].length;
            if (r == 0 && c == 0) {
                //gets edge to the right and below the cell
                edges[i] = x+","+(x+1);
                i++;
                edges[i] = x+","+(x+maze[0].length);
                i++;
                x++;
                i--;
            } else if (r == 0 && c == maze[0].length-1) {
                //gets edge to below the cell
                edges[i] = x+","+(x+maze[0].length);
                i++;
                x++;
                i--;
            } else if (r == maze.length-1 && c == 0) {
                //gets edge to the right of the cell
                edges[i] = x+","+(x+1);
                i++;
                x++;
                i--;
            } else if (r == 0) {
                //gets edge to the right and below the cell
                edges[i] = x+","+(x+1);
                i++;
                edges[i] = x+","+(x+maze[0].length);
                i++;
                x++;
                i--;
            } else if (r == maze.length-1) {
                //gets edge to the right of the cell
                edges[i] = x+","+(x+1);
                i++;
                x++;
                i--;
            } else if (c == 0) {
                //gets edge to the right and below the cell
                edges[i] = x+","+(x+1);
                i++;
                edges[i] = x+","+(x+maze[0].length);
                i++;
                x++;
                i--;
            } else if (c == maze[0].length-1) {
                //gets edge to below the cell
                edges[i] = x+","+(x+maze[0].length);
                i++;
                x++;
                i--;
            } else {
                //gets edge to the right and below the cell
                edges[i] = x+","+(x+1);
                i++;
                edges[i] = x+","+(x+maze[0].length);
                i++;
                x++;
                i--;
            }
        }
        return edges;
    }
    
    //unites two sets via their roots
    public static void union(int[] node, int r1, int r2) {
        node[r2] = r1;
    }
    
    //finds the root of the set that the item is in
    public static int find(int[] node, int f) {
        if (node[f] < 0) {
            return f;
        } else {
            return find(node, node[f]);
        }
    }
    
    //unites two cells together by deleting walls that keep them disconnected
    public static void mazeUnion(int[][] maze, int m, int i) {
        int c = m % maze[0].length;
        int r = (m-c)/maze[0].length;
        int ci = i % maze[0].length;
        int ri = (i-ci)/maze[0].length;
        if (i == m-1) {
            maze[r][c] -= 1;
            maze[ri][ci] -= 4;
        } else if (i == m+1) {
            maze[r][c] -= 4;
            maze[ri][ci] -= 1;
        } else if (i == m+maze[0].length) {
            maze[r][c] -= 2;
            maze[ri][ci] -= 8;
        } else {
            maze[r][c] -= 8;
            maze[ri][ci] -= 2;
        }
    }
    
    //draws the maze
    public static void drawMaze(int[][] maze) {
        System.out.println(maze.length+"*"+maze[0].length+" Maze:");
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                if (i == 0 & j == 0) {
                    //leaves the entrance open
                    System.out.print("+   ");
                } else if (i == 0) {
                    //leaves the top part of the maze closed
                    System.out.print("+---");
                } else {
                    if (wall(maze[i][j], "n") && wall(maze[i-1][j], "s")) {
                        //a wall is detected
                        System.out.print("+---");
                    } else {
                        //a wall isn't detected
                        System.out.print("+   ");
                    }
                }
            }
            System.out.println("+");
            for (int j = 0; j < maze[0].length; j++) {
                if (j == 0) {
                    //leaves the left part of the maze closed
                    System.out.print("|   ");
                } else {
                    if (wall(maze[i][j], "w") && wall(maze[i][j-1], "e") ) {
                        //a wall is detected
                        System.out.print("|   ");
                    } else {
                        //a wall isn't detected
                        System.out.print("    ");
                    }
                }
            }
            //leaves the right part of the maze closed
            System.out.println("|");
        }
        for (int j = 0; j < maze[0].length-1; j++) {
            //leaves the bottom part of the maze closed
            System.out.print("+---");
        }
        //leaves the exit open
        System.out.println("+   +\n");
    }
    
    //begins finding the maze's shortest path
    public static String shortPath(int[][] maze) {
        return findingPath(maze, 0, 0, "", "");
    }
    
    public static String findingPath(int[][] maze, int r, int c, String dir, String path) {
        if (r == maze.length-1 && c == maze[0].length-1) {
            //returns if the path ends near the exit
            return path+" "+(r*maze[0].length+c);
        } else {
            if (r == 0 && c == 0) {
                //if at start, it can only go right or down
                path += (r*maze[0].length+c);
                String p1 = pathing(maze, r, c, "e", path);
                String p2 = pathing(maze, r, c, "s", path);
                return whichPath(maze, p1, p2);
            } else if (r == 0 && c == maze[0].length-1) {
                //adds in cell to path
                path += " "+(r*maze[0].length+c);
                //if it came from the right, it can only go down
                //or if it came up, it can only go left
                if (dir == "right") {
                    return pathing(maze, r, c, "s", path);
                } else if (dir == "up") {
                    return pathing(maze, r, c, "w", path);
                }
            } else if (r == maze.length-1 && c == 0) {
                path += " "+(r*maze[0].length+c);
                //if it came from the left, it can only go up
                //or if it came down, it can only go right
                if (dir == "left") {
                    return pathing(maze, r, c, "n", path);
                } else if (dir == "down") {
                    return pathing(maze, r, c, "e", path);
                }
            } else if (r == 0) {
                path += " "+(r*maze[0].length+c);
                //if it came from the right, it can only go right or down
                //or if it came from the left, it can only go left or down
                //or if it came up, it can only go right or left
                if (dir == "right") {
                    String p1 = pathing(maze, r, c, "e", path);
                    String p2 = pathing(maze, r, c, "s", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "left") {
                    String p1 = pathing(maze, r, c, "s", path);
                    String p2 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "up") {
                    String p1 = pathing(maze, r, c, "e", path);
                    String p2 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2);
                }
            } else if (c == 0) {
                path += " "+(r*maze[0].length+c);
                //if it came down, it can only go right or down
                //or if it came up, it can only go right or up
                //or if it came from the left, it can only go up or down
                if (dir == "down") {
                    String p1 = pathing(maze, r, c, "e", path);
                    String p2 = pathing(maze, r, c, "s", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "up") {
                    String p1 = pathing(maze, r, c, "e", path);
                    String p2 = pathing(maze, r, c, "n", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "left") {
                    String p1 = pathing(maze, r, c, "n", path);
                    String p2 = pathing(maze, r, c, "s", path);
                    return whichPath(maze, p1, p2);
                }
            } else if (r == maze.length-1) {
                path += " "+(r*maze[0].length+c);
                //if it came from the right, it can only go right or up
                //or if it came down, it can only go right or left
                //or if it came from the left, it can only go up or left
                if (dir == "right") {
                    String p1 = pathing(maze, r, c, "n", path);
                    String p2 = pathing(maze, r, c, "e", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "down") {
                    String p1 = pathing(maze, r, c, "e", path);
                    String p2 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "left") {
                    String p1 = pathing(maze, r, c, "w", path);
                    String p2 = pathing(maze, r, c, "n", path);
                    return whichPath(maze, p1, p2);
                }
            } else if (c == maze[0].length-1) {
                path += " "+(r*maze[0].length+c);
                //if it came down, it can only go down or left
                //or if it came up, it can only go up or left
                //or if it came from the right, it can only go up or down
                if (dir == "down") {
                    String p1 = pathing(maze, r, c, "s", path);
                    String p2 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "up") {
                    String p1 = pathing(maze, r, c, "n", path);
                    String p2 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2);
                } else if (dir == "right") {
                    String p1 = pathing(maze, r, c, "n", path);
                    String p2 = pathing(maze, r, c, "s", path);
                    return whichPath(maze, p1, p2);
                }
            } else {
                path += " "+(r*maze[0].length+c);
                //or if it came down, it can only go right, left, or down
                //or if it came up, it can only go right, left, or up
                //if it came from the right, it can only go right, up, or down
                //or if it came from the left, it can only go left, up, or down
                if (dir == "down") {
                    String p1 = pathing(maze, r, c, "s", path);
                    String p2 = pathing(maze, r, c, "e", path);
                    String p3 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2, p3);
                } else if (dir == "up") {
                    String p1 = pathing(maze, r, c, "n", path);
                    String p2 = pathing(maze, r, c, "e", path);
                    String p3 = pathing(maze, r, c, "w", path);
                    return whichPath(maze, p1, p2, p3);
                } else if (dir == "right") {
                    String p1 = pathing(maze, r, c, "e", path);
                    String p2 = pathing(maze, r, c, "n", path);
                    String p3 = pathing(maze, r, c, "s", path);
                    return whichPath(maze, p1, p2, p3);
                } else if (dir == "left") {
                    String p1 = pathing(maze, r, c, "w", path);
                    String p2 = pathing(maze, r, c, "n", path);
                    String p3 = pathing(maze, r, c, "s", path);
                    return whichPath(maze, p1, p2, p3);
                }
            }
        }
        return path;
    }
    
    //returns true is a wall is detected
    public static boolean wall(int n, String wall) {
        //walls in the maze are depicted by 4 binary units, 1111
        //If a cell has a northern wall, 1000
        //If a cell has a eastern wall, 0100
        //If a cell has a southern wall, 0010
        //If a cell has a western wall, 0001
        //This means that if a cell is 12 = 1100,
        //it has a northern and eastern wall
        //max number is 15, meaning a boxed in cell
        if (wall == "n" && n >= 8) {
            return true;
        } else if (wall == "e" && 3 < n%8) {
            return true;
        } else if (wall == "s" && 1 < n%4) {
            return true;
        } else if (wall == "w" && n%2 == 1) {
            return true;
        }
        return false;
    }
    
    public static String pathing(int[][] maze, int r, int c, String dir, String path) {
        //continues path if it's not a dead end
        if (wall(maze[r][c], dir) == false) {
            if (dir == "n") {
                //if it points north, continue the path by going up
                return findingPath(maze, r-1, c, "up", path);
            } else if (dir == "e") {
                //if it points east, continue the path by going right
                return findingPath(maze, r, c+1, "right", path);
            } else if (dir == "s") {
                //if it points south, continue the path by going down
                return findingPath(maze, r+1, c, "down", path);
            } else {
                //if it points west, continue the path by going left
                return findingPath(maze, r, c-1, "left", path);
            }
        } else {
            return path;
        }
    }
    
    //returns how long the path is
    public static int pathNum(String stringPath) {
        String []path = stringPath.split(" ");
        return path.length;
    }
    
    //returns the last cell of the path
    public static int endPath(String stringPath) {
        String []path = stringPath.split(" ");
        return Integer.parseInt(path[path.length-1]);
    }
    
    //determines which path to return based on the path's end cell and the path's length for two paths
    public static String whichPath(int[][] maze, String p1, String p2) {
        int end = (maze.length-1)*maze[0].length+(maze[0].length-1);
        if (endPath(p1) == end && endPath(p2) == end) {
            if (pathNum(p1) < pathNum(p2)) {
                return p1;
            } else {
                return p2;
            }
        } else if (endPath(p1) == end) {
            return p1;
        } else {
            return p2;
        }
    }
    
    //determines which path to return based on the path's end cell and the path's length for three paths
    public static String whichPath(int[][] maze, String p1, String p2, String p3) {
        int end = (maze.length-1)*maze[0].length+(maze[0].length-1);
        if (endPath(p1) == end && endPath(p2) == end && endPath(p3) == end) {
            if (pathNum(p1) < pathNum(p2) && pathNum(p1) < pathNum(p3)) {
                return p1;
            } else if (pathNum(p2) < pathNum(p1) && pathNum(p2) < pathNum(p3)) {
                return p2;
            } else {
                return p3;
            }
        } else if (endPath(p1) == end && endPath(p2) == end) {
            return whichPath(maze, p1, p2);
        } else if (endPath(p1) == end && endPath(p3) == end) {
            return whichPath(maze, p1, p3);
        } else if (endPath(p2) == end && endPath(p3) == end) {
            return whichPath(maze, p2, p3);
        } else if (endPath(p1) == end) {
            return p1;
        } else if (endPath(p2) == end) {
            return p2;
        } else {
            return p3;
        }
    }
    
    //outputs the shortest path in the maze in SEN form
    public static void pathDirection(int[][] maze, String path) {
        String []pathPoints = path.split(" ");
        System.out.println("This is the maze's shortest path from a bird's eye view of the maze.");
        System.out.print("First, you enter the maze, ");
        for (int i = 0; i < pathPoints.length-1; i++) {
            int c1 = Integer.parseInt(pathPoints[i]) % maze[0].length;
            int r1 = (Integer.parseInt(pathPoints[i])-c1)/maze[0].length;
            int c2 = Integer.parseInt(pathPoints[i+1]) % maze[0].length;
            int r2 = (Integer.parseInt(pathPoints[i+1])-c2)/maze[0].length;
            //goes to next line if it's starts to get long
            if (i == 0) {
                System.out.print("");
            } else if (i % 5 == 3) {
                System.out.println(",");
            } else {
                System.out.print(", ");
            }
            System.out.print("then go ");
            //outputs the direction
            if (r1-1 == r2 && c1 == c2) {
                System.out.print("north");
            } else if (r1 == r2 && c1+1 == c2) {
                System.out.print("east");
            } else if (r1+1 == r2 && c1 == c2) {
                System.out.print("south");
            } else if (r1 == r2 && c1-1 == c2) {
                System.out.print("west");
            }
        }
        //it's to make sure that this part doesn't extend near the end.
        if ( (pathPoints.length-2) % 5 == 2) {
            System.out.println(",");
            System.out.print("and exit the maze. ");
        } else {
            System.out.println(", and exit the maze.");
        }
        System.out.println("You've now made it out of the maze. Congratulations! You did it.");
        System.out.println("The shortest path takes a minimum of "+pathPoints.length+" steps to find the maze's exit.\n");
    }
    
    //draws the maze but includes the shortest path taken, denoted by 1s from the first cell to the last cell
    public static void drawMazePath(int[][] maze, String path) {
        String []pathPoints = path.split(" ");
        System.out.println("Maze Path:");
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[0].length; j++) {
                if (i == 0 & j == 0) {
                    System.out.print("+   ");
                } else if (i == 0) {
                    System.out.print("+---");
                } else {
                    if (wall(maze[i][j], "n") && wall(maze[i-1][j], "s")) {
                        System.out.print("+---");
                    } else {
                        System.out.print("+   ");
                    }
                }
            }
            System.out.println("+");
            for (int j = 0; j < maze[0].length; j++) {
                if (j == 0) {
                    if (isInPath(pathPoints, (i*maze[0].length+j))) {
                        System.out.print("| 1 ");
                    } else {
                        System.out.print("|   ");
                    }
                } else {
                    if (wall(maze[i][j], "w") && wall(maze[i][j-1], "e") ) {
                        if (isInPath(pathPoints, (i*maze[0].length+j))) {
                            System.out.print("| 1 ");
                        } else {
                            System.out.print("|   ");
                        }
                    } else {
                        if (isInPath(pathPoints, (i*maze[0].length+j))) {
                            System.out.print("  1 ");
                        } else {
                            System.out.print("    ");
                        }
                    }
                }
            }
            System.out.println("|");
        }
        for (int j = 0; j < maze[0].length-1; j++) {
            System.out.print("+---");
        }
        System.out.println("+   +\n");
    }
    
    //returns true if the cell is within the path
    public static boolean isInPath(String []pathPoints, int c) {
        return pathSearch(pathPoints, 0, pathPoints.length-1, c);
    }
    
    //searches the unsorted path via a merge search
    public static boolean pathSearch(String []arr, int l, int r, int p) {
        if (l >= r) {
            if (l == r) {
                if (Integer.parseInt(arr[l]) == p) {
                    return true;
                } else {
                    return false;
                }
            } else {
                if (Integer.parseInt(arr[l]) == p) {
                    return true;
                } else if (Integer.parseInt(arr[r]) == p) {
                    return true;
                } else {
                    return false;
                }
            }
        } else {
            int c = (l + r) / 2;
            boolean p1 = pathSearch(arr, l, c, p);
            if (p1) {
                return p1;
            }
            boolean p2 = pathSearch(arr, c+1, r, p);
            if (p2) {
                return p2;
            } else {
                return false;
            }
        }
    }
    
    public static void main(String args[])
    throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("Let's start the maze generator.");
        boolean testing = true;
        while (testing) {
            System.out.println("Insert an n and m value to create a n*m maze.");
            System.out.println("Both must be integers, both are greater than 1,");
            System.out.println("and both are different.");
            int n = 0;
            int m = 0;
            while (n == m) {
                System.out.print("n: ");
                n = scan.nextInt();
                System.out.print("m: ");
                m = scan.nextInt();
                if (n == m || n <= 1 || m <= 1) {
                    System.out.println("You didn't listen. Did you? Try again.");
                    n = 0;
                    m = 0;
                }
            }
            int[][] maze = makeMaze(n,m);
            String mazePath = shortPath(maze);
            boolean mazing = true;
            while (mazing) {
                System.out.println("Select an option:");
                System.out.println("1 - Draw Maze");
                System.out.println("2 - Output Shortest Path");
                System.out.println("3 - Display Shortest Path");
                System.out.println("4 - Output Everything");
                System.out.println("5 - Generate Another "+maze.length+"*"+maze[0].length+" Maze");
                System.out.println("6 - Generate Another n*m Maze");
                System.out.println("7 - End Testing");
                int c = scan.nextInt();
                switch(c) {
                    case 1:
                        drawMaze(maze);
                        break;
                    case 2:
                        pathDirection(maze, mazePath);
                        break;
                    case 3:
                        drawMazePath(maze, mazePath);
                        break;
                    case 4:
                        drawMaze(maze);
                        drawMazePath(maze, mazePath);
                        pathDirection(maze, mazePath);
                        break;
                    case 5:
                        maze = makeMaze(n,m);
                        mazePath = shortPath(maze);
                        break;
                    case 6:
                        mazing = false;
                        break;
                    case 7:
                        mazing = false;
                        testing = false;
                        System.out.println("Thanks for testing the maze generator.");
                        break;
                    default:
                        System.out.println("Try again.");
                }
            }
        }
    }
}