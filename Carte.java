package Jeu;

public class Carte {
	protected int cout;
	public Carte(int c) {
		cout=c;
	}
	public int getCout() {
		return cout;
	}
	
	public String toString() {
		return "Carte [cout=" + cout + "]";
	}
	
}
