import java.util.Scanner;

public class HelloWorld {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int[][] map = {
            {0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 1, 1, 0},
            {0, 0, 1, 0, 0},
            {0, 0, 0, 0, 0}
        };

        while (true) {
            System.out.println("--------------------");
            for (int i = 0; i < map.length; i++) {
                for (int j = 0; j < map[i].length; j++) {
                    System.out.print(map[i][j] + " ");
                }
                System.out.println('\n');
            }

            int[][] new_map = new int[5][5];

            for (int i = 0; i < map.length; i++) {
                for (int j = 0; j < map[i].length; j++) {
                    if (map[i][j] == 1) {
                        if (check_neighbors(map, i, j) == 2 || check_neighbors(map, i, j) == 3) {
                            new_map[i][j] = 1;
                        } else {
                            new_map[i][j] = 0;
                        }
                    } else {
                        if (check_neighbors(map, i, j) == 3 ) {
                            new_map[i][j] = 1;
                        } else {
                            new_map[i][j] = 0;
                        }
                    }   
                }
            }
            map = new_map;

            System.out.println("--------------------");
            clearScreen();
        }
        
    }

    public static void clearScreen() {  
        System.out.print("\033[H\033[2J");
        System.out.flush();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static int check_neighbors(int[][] map, int i, int j) {
        int neighbors = 0;
        for (int x = i-1; x <=i+1; x++) {
            for (int y = j-1; y <= j+1; y++) {
                if (x >= 0 && x < map.length && y >= 0 && y < map[0].length) {
                    if (!(x == i && y == j)) {
                        neighbors += map[x][y];
                    }
                }
            }
        }

        return neighbors;
    }
}