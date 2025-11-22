public class Scoreboard {
    private String team1;
    private String team2;
    private int score1 =0;
    private int score2 =0;
    private String active;

    public Scoreboard(String team1, String team2) {
        this.team1 = team1;
        this.team2 = team2;
        active = this.team1;
    }
    public int recordPlay(int score){
        if (active.equals(team1)){
            if (score == 0) active = team2;
            else return score1 += score;
        }
        else{
            if (score == 0) active = team1;
            else return score2 += score;
        }
        return 0;
    }
    public String getScore(){
        return(score1 + "-" + score2 + "-" + active);
    }
    public String winner(){
        if (score1>score2) return team1;
        if (score2>score1) return team2;
        return null;
    }
}