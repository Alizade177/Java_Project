package Game;

import java.util.Scanner;
import static Game.Map.map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Labirint oyununa xoş gəldiniz!");
        System.out.println("Hərəkət: W (Yuxarı), S (Aşağı), A (Sola), D (Sağa)");

        Scanner input = new Scanner(System.in);
        int x = 1, y = 1;
        while (true) {

            for (String[] row : map) {
                for (String cell : row) {
                    System.out.print(cell + " ");
                }
                System.out.println();
            }

            System.out.print("Hərəkət seçin: ");
            String choice = input.nextLine().toUpperCase();


            int nextX = x, nextY = y;

            switch (choice) {
                case "W": nextX = x - 1; break;
                case "S": nextX = x + 1; break;
                case "A": nextY = y - 1; break;
                case "D": nextY = y + 1; break;
                default:
                    System.out.println("Yanlış düymə! W, A, S və ya D istifadə edin.");
                    continue;
            }


            String targetCell = map[nextX][nextY];

            if (targetCell.equals("#")) {
                System.out.println("Divara dəydiniz! Başqa tərəfə gedin.");
            } else if (targetCell.equals("E")) {
                map[x][y] = " ";
                map[nextX][nextY] = "P";


                for (String[] row : map) {
                    for (String cell : row) System.out.print(cell + " ");
                    System.out.println();
                }
                System.out.println("TƏBRİKLƏR! Çıxışı tapdınız və qazandınız!");
                break;
            } else {

                map[x][y] = " ";
                x = nextX;
                y = nextY;
                map[x][y] = "P";
            }
        }
    }
}