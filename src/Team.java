public class Team {
    String teamName;
    int score;
    int wins = 0;
    public Team(String name){
        this.teamName=name;
    }
    public void addWins(){
        wins++;
    }
    public int getWins(){
        return wins;
    }
}
