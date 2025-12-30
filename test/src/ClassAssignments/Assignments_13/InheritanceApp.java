package ClassAssignments.Assignments_13;
class Player{
    String name;
    String country;
    int age;
    int bestScore;
    String team;
}
class Cricketer extends Player{
    float strikeRate;
    float runRate;
    int totalRuns;

    public Cricketer(String name, String country, int age, int bestScore,
                     String team, float strikeRate, float runRate, int totalRuns) {
        this.name = name;
        this.country = country;
        this.age= age;
        this.bestScore= bestScore;
        this.team = team;
        this.strikeRate = strikeRate;
        this.runRate = runRate;
        this.totalRuns = totalRuns;
    }

    public void display() {
        System.out.println( "\nCricketer\n" +
                        "name : " + name +"\n"+
                        "country : " + country +"\n"+
                        "age : " + age +"\n"+
                        "bestScore : " + bestScore +"\n"+
                        "team : " + team +"\n"+
                "strikeRate : " + strikeRate +"\n"+
                "runRate : " + runRate +"\n"+
                "totalRuns : " + totalRuns +"\n");
    }
}

class Footballer extends Player {
    int totalGoals;
    int assists;
    String position;   // e.g., Forward, Midfielder, Defender, Goalkeeper
    int matchesPlayed;

    public Footballer(String name, String country, int age, int bestScore,
                      String team, int totalGoals, int assists,
                      String position, int matchesPlayed) {
        this.name = name;
        this.age = age;
        this.bestScore = bestScore;
        this.team = team;
        this.totalGoals = totalGoals;
        this.assists = assists;
        this.position = position;
        this.matchesPlayed = matchesPlayed;
    }
    public void display() {
        System.out.println( "\nFootballer\n"+
                        "name : " + name +"\n"+
                        "country : " + country +"\n"+
                        "age : " + age +"\n"+
                        "bestScore : " + bestScore +"\n"+
                        "team : " + team +"\n"+
                "totalGoals : " + totalGoals +"\n"+
                "assists : " + assists +"\n"+
                "position : " + position +"\n"+
                "matchesPlayed : " + matchesPlayed +"\n");
    }
}
public class InheritanceApp {
    public static void main(String[] args) {
        Cricketer cricketer = new Cricketer(
                "Virat Kohli", "India", 36, 183,
                "RCB", 138.5f, 5.2f, 12000
        );
        Footballer footballer = new Footballer(
                "Lionel Messi", "Argentina", 38, 4,
                "Inter Miami", 820, 350, "Forward", 1050
        );

        cricketer.display();
        footballer.display();
    }

}
