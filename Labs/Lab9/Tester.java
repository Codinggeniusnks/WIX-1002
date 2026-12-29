
import java.util.Random;

class Dice {
    int mark = 0;
    Random rand = new Random();

    int roll() {
        return rand.nextInt(6) + 1;
    }
}

class Game1 extends Dice {

    void play() {
        while (mark < 100) {
            int dice1 = roll();
            int dice2 = roll();

            mark += dice1 + dice2;

            System.out.println("Dice 1: " + dice1);
            System.out.println("Dice 2: " + dice2);
            System.out.println("Total Mark: " + mark);

            if (mark >= 100) {
                System.out.println("Win!");
            } else if (dice1 == dice2) {
                System.out.println("Roll again!");
            } else {
                System.out.println("Next turn");
            }

            System.out.println();
        }
    }
}

class Game2 extends Dice {

    void play() {
        while (mark < 100) {
            int dice1 = roll();
            int latestMark = dice1;

            System.out.println("Dice 1: " + dice1);

            if (dice1 == 6) {
                int dice2 = roll();

                System.out.println("Dice 2: " + dice2);

                if (dice2 == 6) {
                    latestMark = 0;
                } else {
                    latestMark = dice1 + dice2;
                }
            }

            if (mark + latestMark <= 100) {
                mark += latestMark;
            } else {
                System.out.println("Score exceeds 100!");
            }

            System.out.println("Total Mark: " + mark);

            if (mark == 100) {
                System.out.println("Win!");
            }

            System.out.println();
        }
    }
}

public class Tester {
    public static void main(String args[]) {
        Game1 game1 = new Game1();
        Game2 game2 = new Game2();

        System.out.println("===== GAME 1 =====");
        game1.play();

        System.out.println("===== GAME 2 =====");
        game2.play();
    }
}
