package ipl_2026;

import java.util.List;
import java.util.Scanner;

public class PlayerMainClass {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		PlayersOperations po = new PlayersOperations();

		int choice = 0;

		while (choice != 16) {

			System.out.println("\n===== IPL PLAYER MANAGEMENT =====");
			System.out.println("1. Show All Players");
			System.out.println("2. Show All Batsman");
			System.out.println("3. Show All Bowlers");
			System.out.println("4. Show Player By Id");
			System.out.println("5. Show Player By Team");
			System.out.println("6. Show Highest Scorer");
			System.out.println("7. Show Max Wicket Taker");
			System.out.println("8. Show Top 5 Players");
			System.out.println("9. Insert Player");
			System.out.println("10. Delete Player");
			System.out.println("11. Show Asc Order By Name");
			System.out.println("12. Show Desc Order By Score");
			System.out.println("13. Update Score By Id");
			System.out.println("14. Update Full Player Details");
			System.out.println("15. Show Name Team Category");
			System.out.println("16. Exit");
			System.out.println("Enter your choice : ");
			choice = sc.nextInt();

			switch (choice) {

			case 1:

				List<Players> allPlayers = po.showAllPlayers();

				for (Players p : allPlayers) {
					System.out.println(p);
				}
				break;

			case 2:

				List<Players> batsman = po.showAllBatsman();

				for (Players p : batsman) {
					System.out.println(p);
				}
				break;

			case 3:

				List<Players> bowlers = po.showAllBowler();

				for (Players p : bowlers) {
					System.out.println(p);
				}
				break;

			case 4:

				System.out.println("Enter Player Id : ");
				int id = sc.nextInt();

				Players p1 = po.showPlayerById(id);

				System.out.println(p1);

				break;

			case 5:

				System.out.println("Enter Team Name : ");
				String team = sc.next();

				List<Players> teamPlayers = po.showPlayerByTeam(team);

				for (Players p : teamPlayers) {
					System.out.println(p);
				}
				break;

			case 6:

				Players highScore = po.showPlayerWithHighScore();

				System.out.println("Highest Scorer : ");
				System.out.println(highScore);

				break;

			case 7:

				Players maxWicket = po.showPlayerWithMaxWickets();

				System.out.println("Highest Wicket Taker : ");
				System.out.println(maxWicket);

				break;

			case 8:

				List<Players> topPlayers = po.showTopFivePlayers();

				for (Players p : topPlayers) {
					System.out.println(p);
				}
				break;

			case 9:

				Players player = new Players();

				System.out.println("Enter Id : ");
				player.setId(sc.nextInt());

				sc.nextLine();

				System.out.println("Enter Name : ");
				player.setName(sc.nextLine());

				System.out.println("Enter Team Name : ");
				player.setT_name(sc.nextLine());

				System.out.println("Enter Category : ");
				player.setCategory(sc.nextLine());

				System.out.println("Enter Score : ");
				player.setScore(sc.nextInt());

				System.out.println("Enter Catches : ");
				player.setCatches(sc.nextInt());

				System.out.println("Enter Wickets : ");
				player.setWickets(sc.nextInt());

				po.insertPlayer(player);

				System.out.println("Player Inserted Successfully");

				break;

			case 10:

				System.out.println("Enter Player Id to Delete : ");
				int deleteId = sc.nextInt();

				po.deletePlayer(deleteId);

				break;

			case 11:

				List<Players> ascPlayers = po.showAscOrderbyName();

				for (Players p : ascPlayers) {
					System.out.println(p);
				}
				break;

			case 12:

				List<Players> descPlayers = po.showdescOrderbyscore();

				for (Players p : descPlayers) {
					System.out.println(p);
				}
				break;

			case 13:

				System.out.println("Enter Player Id : ");
				int pid = sc.nextInt();

				System.out.println("Enter New Score : ");
				int newScore = sc.nextInt();

				int i = po.updateScoreById(pid, newScore);

				if (i > 0) {
					System.out.println("score updated successfully");
				} else {
					System.out.println("not updated");
				}
				break;

			case 14:

				System.out.println("Enter Id : ");
				int uid = sc.nextInt();

				sc.nextLine();

				System.out.println("Enter Name : ");
				String name = sc.nextLine();

				System.out.println("Enter Team Name : ");
				String teamName = sc.nextLine();

				System.out.println("Enter Category : ");
				String category = sc.nextLine();

				System.out.println("Enter Score : ");
				int score = sc.nextInt();

				System.out.println("Enter Catches : ");
				int catches = sc.nextInt();

				System.out.println("Enter Wickets : ");
				int wickets = sc.nextInt();

				int rows = po.updateDetailsById(uid, name, teamName, score, catches, wickets, category);

				if (rows > 0) {
					System.out.println("score updated successfully");
				} else {
					System.out.println("not updated");
				}

				break;

			case 15:

				po.playerBaseOnTeamAndCategory();

				break;

			case 16:

				System.out.println("Thank You...");
				break;

			default:

				System.out.println("Invalid Choice");
			}
		}
	}
}
