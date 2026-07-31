/*
 * Class Name: Room
 * Student Number: 23369050
 * Class Description: Represents an escape room, manages team assignment and session state
 */

public class Room {
 
 private String roomId;
 private int difficulty;
 private boolean inSession;
 private Team team;

 public Room (String roomId, int difficulty) {
 this.roomId = roomId;
 this.difficulty = difficulty;
 this.inSession = false;
 this.team = null;
 }

 public void addTeam(String teamName, String teamId) {
    team = new Team(teamName, teamId);
 }

 public boolean canAttempt() {
    if (difficulty == 5) {
        return team.getRankValue() ==4;
    } else {
        return team.getRankValue() >= difficulty;
    }
 }
 public void startSession() {
    inSession = true;
    team.incrementEscapes();
 }

 public void endSession() {
    inSession = false;
 }
 public boolean inSession() {
   // return inSession();
    return inSession; // its still calling it self on spam?
 }
 public boolean hasTeam() {
    return team != null;

}
   //     return team.getId();

 public String getTeamId() {
    if (team != null) {
        return team.getId();
    }
    return null; // for when no team is assigned 
 }

 public String getRoomId() {
    return roomId;
 }



 public int getDifficulty() {
    return difficulty;
 }

  public String toString() {
        if (team != null) {
            return "Room [Id: " + roomId + " Difficulty: " + difficulty + (inSession ? " is in Session" : " is not in Session") + "\n" + team.toString() + "\n]";
        } else {
            return "Room [Id: " + roomId + " Difficulty: " + difficulty + (inSession ? " is in Session" : " is not in Session") + "\n No Team assigned to this Room\n]";
        }
    }
}