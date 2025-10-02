package com.pluralsight;
import java.util.*;

public class HighScoreWins {
    public static String team1, team2;
    public static int s1, s2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a game score ( ex. Home:Visitor|21:9 ): ");
        String game = scanner.nextLine();
        winner(game);

        if (s1 > s2){
            System.out.print("Winner: " + team1); }
        else if (s2 > s1){
            System.out.print("Winner: " + team2); }
        else{
            System.out.print("No one won lol"); }
    }

    public static void winner(String game){
        int divider = game.indexOf("|");
        String names = game.substring(0,divider);
        String score = game.substring(divider+1);
        int colon = names.indexOf(":");
        team1 = names.substring(0,colon);
        team2 = names.substring(colon+1);
        int col = score.indexOf(":");
        String score1 = score.substring(0,col);
        String score2 = score.substring(col+1);
        s1 = Integer.parseInt(score1);
        s2 = Integer.parseInt(score2);
    }
}
