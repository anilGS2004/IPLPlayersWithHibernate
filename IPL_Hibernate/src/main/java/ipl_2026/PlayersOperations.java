package ipl_2026;

import java.awt.datatransfer.Transferable;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

public class PlayersOperations {
	public static SessionFactory ssnf;

	public static SessionFactory getSessionFactory() {
		ssnf = new Configuration().configure().buildSessionFactory();
		return ssnf;
	}

	public List<Players> showAllPlayers() {
		Session ssn = getSessionFactory().openSession();
		Criteria criteria = ssn.createCriteria(Players.class);
		List<Players> list = criteria.list();
		return list;
	}

	public List<Players> showAllBatsman() {
		Session ssn = getSessionFactory().openSession();
		Criteria criteria = ssn.createCriteria(Players.class);
		criteria.add(Restrictions.eq("category", "Batsman"));
		List<Players> list = criteria.list();
		return list;
	}

	public List<Players> showAllBowler() {
		Session ssn = getSessionFactory().openSession();
		Query<Players> query = ssn.createQuery("from Players where category= 'Bowler'");
		List<Players> list = query.getResultList();
		return list;
	}

	public Players showPlayerById(int pid) {
		Session ssn = getSessionFactory().openSession();
		Query<Players> query = ssn.createQuery("from Players where id =:id");
		query.setParameter("id", pid);
		Players p = query.uniqueResult();
		return p;
	}

	public List<Players> showPlayerByTeam(String pteam) {
		Session ssn = getSessionFactory().openSession();
		Query<Players> query = ssn.createQuery("from Players where t_name =:team");
		query.setParameter("team", pteam);
		List<Players> list = query.getResultList();
		return list;
	}

	public Players showPlayerWithHighScore() {
		Session ssn = getSessionFactory().openSession();
		Query<Players> query = ssn.createQuery("from Players where score=(select max(score) from Players)",
				Players.class);
		Players p = query.uniqueResult();
		return p;
	}

	public Players showPlayerWithMaxWickets() {
		Session ssn = getSessionFactory().openSession();
		Query<Players> query = ssn.createQuery("from Players where wickets=(select max(wickets) from Players)",
				Players.class);
		Players p = query.uniqueResult();
		return p;
	}

	public List<Players> showTopFivePlayers() {
		Session ssn = getSessionFactory().openSession();
		Criteria criteria = ssn.createCriteria(Players.class);
		criteria.addOrder(Order.desc("score"));
		criteria.setMaxResults(5);

		List<Players> list = criteria.list();
		return list;
	}

	public int updateScoreById(int pid, int score) {
		Session ssn = getSessionFactory().openSession();
		Transaction tx = ssn.beginTransaction();
		Query<Players> query = ssn.createQuery("update Players set score=:score where id =:id");
		query.setParameter("id", pid);
		query.setParameter("score", score);
		int rows = query.executeUpdate();
		tx.commit();
		return rows;
	}

	public int updateDetailsById(int pid, String pname, String tname, int score, int catches, int wickets,
			String category) {
		Session ssn = getSessionFactory().openSession();
		Transaction tx = ssn.beginTransaction();
		Query<Players> query = ssn.createQuery("update Players set t_name=:team," + "score=:score,"
				+ "category=:category,name=:name, " + "catches=:catches, " + "wickets=:wickets where id =:id");
		query.setParameter("id", pid);
		query.setParameter("team", tname);
		query.setParameter("score", score);
		query.setParameter("name", pname);
		query.setParameter("catches", catches);
		query.setParameter("wickets", wickets);
		query.setParameter("category", category);
		int rows = query.executeUpdate();
		tx.commit();
		return rows;
	}

	public void deletePlayer(int id) {
		Session ssn = getSessionFactory().openSession();
		Transaction tx = ssn.beginTransaction();
		Players p = ssn.get(Players.class, id);

		if (p != null) {
			ssn.delete(p);
			tx.commit();
			System.out.println("Records deleted successfully");
		} else {
			System.out.println("Record not found ");
		}
	}

	public void insertPlayer(Players p) {
		Session ssn = getSessionFactory().openSession();
		Transaction tx = ssn.beginTransaction();
		ssn.save(p);
		tx.commit();
	}

	public List<Players> showAscOrderbyName() {
		Session ssn = getSessionFactory().openSession();
		Criteria criteria = ssn.createCriteria(Players.class);
		criteria.addOrder(Order.asc("name"));

		List<Players> list = criteria.list();
		return list;
	}

	public List<Players> showdescOrderbyscore() {
		Session ssn = getSessionFactory().openSession();
		Criteria criteria = ssn.createCriteria(Players.class);
		criteria.addOrder(Order.desc("score"));

		List<Players> list = criteria.list();
		return list;
	}

	public void playerBaseOnTeamAndCategory() {
		Session ssn = getSessionFactory().openSession();
		Criteria criteria = ssn.createCriteria(Players.class);
		ProjectionList plist = Projections.projectionList().add(Projections.property("name"))
				.add(Projections.property("t_name")).add(Projections.property("category"));
		criteria.setProjection(plist);
		List<Object[]> resultlist = criteria.list();
		for (Object[] rows : resultlist) {
			for (Object columns : rows) {
				System.out.print(columns + " , ");
			}
			System.out.println();
		}

	}
}
