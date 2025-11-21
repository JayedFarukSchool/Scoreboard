import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws IOException{
        String info;
        Scoreboard game = new Scoreboard("Red","Blue");
        System.out.println(game.recordPlay(1));
        info = game.getScore();
        System.out.println(info);
        System.out.println(game.recordPlay(0));
        info = game.getScore();
        System.out.println(info);
        info = game.getScore();
        System.out.println(info);
        System.out.println(game.recordPlay(3));
        info = game.getScore();
        System.out.println(info);
        System.out.println(game.recordPlay(1));
        System.out.println(game.recordPlay(0));
        info = game.getScore();
        System.out.println(info);
        System.out.println(game.recordPlay(0));
        System.out.println(game.recordPlay(4));
        System.out.println(game.recordPlay(0));
        info = game.getScore();
        System.out.println(info);
    }
//    public static int read() throws FileNotFoundException{
//        File f = new File ("Scoreboard.txt");
//        Scanner s = new Scanner(f);
//    }
}

