package main;

import java.util.Scanner;

public abstract class BattleLoc extends Location {
	protected Obstacle obstacle;
	protected String award;
	
	Scanner scan = new Scanner(System.in);
	BattleLoc(Player player,String name,Obstacle obstacle,String award) {
		super(player);
		this.obstacle = obstacle;
		this.name = name;
		this.award = award;
	}


	@Override
	public boolean getLocation() {
		int obsCount = obstacle.count();
		System.out.println("Suan buradasınız: " + this.getName());
		System.out.println("Dikkatli ol! Burada " + obsCount + " tane " + obstacle.getName() + "yaşıyor ! ");
		System.out.print("<S>avaş veya <K>aç: ");
		String selCase = scan.nextLine();
		selCase = selCase.toUpperCase();
		if(selCase.equals("S")) {
			if(combat(obsCount)) {
				if (obsCount == 0) {
				System.out.println(this.getName() + "bölgesindeki tüm düşmanları temizlediniz");
				if(this.award.equals("Food") && player.getInventory().isFood() == false) {
					System.out.println(this.award + " Kazandınız!");
					player.getInventory().setFood(true);
				}else if(this.award.equals("Water") && player.getInventory().isWater() == false) {
					System.out.println(this.award + " Kazandınız!");
					player.getInventory().setWater(true);
				}
				else if(this.award.equals("Firewood") && player.getInventory().isFirewood() == false) {
					System.out.println(this.award + " Kazandınız!");
					player.getInventory().setFirewood(true);
				}
				return true;
				}
			
			}else {
				System.out.println("Kaçtınız");
				return false;
			}
			
		}
		return true;
	}
	
	public boolean combat(int obsCount) {
		for (int i=0;i < obsCount;i++) {
			int defObsHealth = obstacle.getHealth();
			playerStats();
			enemyStats();
			while (player.getHealth() > 0 && obstacle.getHealth() > 0) {
				System.out.println("<V>ur veya <K>aç: ");
				String selCase = scan.nextLine();
				selCase = selCase.toUpperCase();
				if(selCase.equals("V")) {
					System.out.println("Siz vurdunuz! ");
					obstacle.setHealth(obstacle.getHealth() - player.getTotalDamage());
					afterHit();
					if(obstacle.getHealth() > 0){
					System.out.println();
					System.out.println("Canavar size vurdu");
					player.setHealth(player.getHealth() - (obstacle.getDamage() - player.getInventory().getArmor()));
					afterHit();
					}
				}else {
					System.out.println("Kaçtınız");
					return true;
				}
				
			}
			if (obstacle.getHealth() <= 0 && player.getHealth() > 0) {
				System.out.println("Düşmanı yendiniz!");
				obsCount--;
				player.setMoney(player.getMoney() + obstacle.getAward());
				System.out.println("Güncel paranız : " + player.getMoney());
				obstacle.setHealth(defObsHealth);
			}else {
				return false;
			}
		}
		return true;
	}
	
	public void playerStats() {
		System.out.println("Oyuncu Değerleri\n---------------------");
		System.out.println("Can: " + player.getHealth());
		System.out.println("Hasar: " + player.getTotalDamage());
		System.out.println("Para:" + player.getMoney());
		if(player.getInventory().getDamage() > 0) {
			System.out.println("Silah : " + player.getInventory().getwName());
		}
		if(player.getInventory().getArmor() > 0) {
			System.out.println("Zırh : " + player.getInventory().getaName());
		}
	
	}
	
	public void enemyStats() {
		System.out.println(obstacle.getName() + " Değerleri\n---------------------");
		System.out.println("Can: " + obstacle.getHealth());
		System.out.println("Hasar: " + obstacle.getDamage());
		System.out.println("Ödül: " + obstacle.getAward());
	}
	
	
	public void afterHit() {
		System.out.println("Oyuncu canı : " + player.getHealth());
		if (obstacle.getHealth() < 0)
			{
			obstacle.setHealth(0);
		}
		System.out.println(obstacle.getName() + " canı : " + obstacle.getHealth());
	}
	
}