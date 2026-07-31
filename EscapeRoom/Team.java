/*
 * Class Name: Team
 * Student Number: 23369050
 * Class Description: Represents a team in the escape room system, tracks escapes and rank
 */


public class Team {

    private String teamName;
    private String teamId;
    private int  escapes;
    private String rank;

    public Team(String teamName, String teamId) {
        this.teamName = teamName;
        this.teamId = teamId;
        this.escapes =0;
        setRank();

}
private void setRank() {
    if (escapes >= 18) {
        rank = "Legend";
    } else if (escapes >= 10) {
        rank = "Veteran";
    } else if (escapes >= 5) {
        rank = "Amature";
    } else {
        rank = "Newcomer";
    }
}

public void incrementEscapes() {
    escapes++; 
    setRank();
}

public int getRankValue() {
    if (escapes >= 18) {
        return 4; // leg
    } else if (escapes >=10) {
        return 3; // vet
    } else if (escapes >=5) {
        return 2; // Amat
    } else {
        return 1;
    }
}

 public String toString() {
        return "Team [ Name: " + teamName + " Team id: " + teamId + "\n Rank: " + rank + " Escapes: " + escapes + "]";
    } 

    public String getName() {
        return teamName;
    }
    public String getId() {
        return teamId;
    }
    public String getRank() {
        return rank;
    }
    public int getEscapes() {
        return escapes;
    }
}