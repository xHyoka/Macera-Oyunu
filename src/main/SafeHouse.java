package main;

public class SafeHouse extends NormalLoc {

	SafeHouse(Player player) {
		super(player,"Güvenli Ev");
		this.player = player;
	}

	public boolean getLocation() {
		player.setHealth(player.getRhealth());
		System.out.println("İyileştiniz.");
		System.out.println("Şuan Güvenli Ev adlı yerdesiniz.");
		return true;
	}
}
