package copyinginjava;

public class copyconst {

	public static void main(String[] args) {
		Team t=new Team("CSK");
		Player player=new Player("Mahendra","7",t);
		Player player2=new Player(player);
		player.name="Virat";
		System.out.println(player2.name);
		System.out.println(player.name);
		player2.team.teamname="RCB";
		System.out.println(player2.team.teamname);
		System.out.println(player.team.teamname);
		

	}

}
class Player
{
	String name;
	String number;
	Team team;
	public Player(String name, String number, Team team) {
		super();
		this.name = name;
		this.number = number;
		this.team = team;
	}
	public Player(Player player)
	{
		this.name=player.name;
		this.number=player.number;
		this.team=new Team(player.team);
	}
	
}
class Team 
{
	String teamname;

	public Team(String teamname) {
	
		this.teamname = teamname;
	}
	public Team(Team t)
	{
		this.teamname=t.teamname;
	}
}