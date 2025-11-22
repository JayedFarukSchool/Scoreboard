import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
//        String info;
//        Scoreboard game = new Scoreboard("Red","Blue");
//        System.out.println(game.recordPlay(1));
//        info = game.getScore();
//        System.out.println(info);
//        System.out.println(game.recordPlay(0));
//        info = game.getScore();
//        System.out.println(info);
//        info = game.getScore();
//        System.out.println(info);
//        System.out.println(game.recordPlay(3));
//        info = game.getScore();
//        System.out.println(info);
//        System.out.println(game.recordPlay(1));
//        System.out.println(game.recordPlay(0));
//        info = game.getScore();
//        System.out.println(info);
//        System.out.println(game.recordPlay(0));
//        System.out.println(game.recordPlay(4));
//        System.out.println(game.recordPlay(0));
//        info = game.getScore();
//        System.out.println(info);
        read();
    }

    public static String read() throws FileNotFoundException {
        File f = new File("src/Scoreboard.txt");
        Scanner s = new Scanner(f);
        Team red = new Team("Red");
        Team blue = new Team("Blue");
        Team indigo = new Team("Indigo");
        Team orange = new Team("Orange");
        Team violet = new Team("Violet");
        Team green = new Team("Green");
        Team yellow = new Team("Yellow");
        while (s.hasNext()) {
            Scoreboard g = new Scoreboard(s.next(), s.next());
            while (s.hasNextInt()) {
                g.recordPlay(s.nextInt());
            }
            if (g.winner()!=null) {
                if (g.winner().equals("Red")) red.addWins();
                if (g.winner().equals("Blue")) blue.addWins();
                if (g.winner().equals("Indigo")) indigo.addWins();
                if (g.winner().equals("Orange")) orange.addWins();
                if (g.winner().equals("Violet")) violet.addWins();
                if (g.winner().equals("Green")) green.addWins();
                if (g.winner().equals("Yellow")) yellow.addWins();
            }
        }
        System.out.println(orange.getWins() + " orange");
        System.out.println(yellow.getWins() + " yellow");
        System.out.println(red.getWins() + " red");
        System.out.println(indigo.getWins() + " indigo");
        System.out.println(violet.getWins() + " violet");
        System.out.println(green.getWins() + " green");
        System.out.println(blue.getWins() + " blue");
        return null;
    }
}

