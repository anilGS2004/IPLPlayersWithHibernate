package ipl_2026;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table (name="PlayersHibernate")
public class Players {
	@Id
	private int id;
	private String name, t_name,category;
	private int catches, wickets, score;
	@Override
	public String toString() {
		return "Players [id=" + id + ", name=" + name + ", t_name=" + t_name + ", category=" + category + ", catches="
				+ catches + ", wickets=" + wickets + ", score=" + score + "]";
	}
	
	
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public Players() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public Players(int id, String name, String t_name, String category, int catches, int wickets, int score) {
		super();
		this.id = id;
		this.name = name;
		this.t_name = t_name;
		this.category = category;
		this.catches = catches;
		this.wickets = wickets;
		this.score = score;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getT_name() {
		return t_name;
	}
	public void setT_name(String t_name) {
		this.t_name = t_name;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getCatches() {
		return catches;
	}
	public void setCatches(int catches) {
		this.catches = catches;
	}
	public int getWickets() {
		return wickets;
	}
	public void setWickets(int wickets) {
		this.wickets = wickets;
	}

}
