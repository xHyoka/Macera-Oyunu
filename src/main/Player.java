package main;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Player {
	private int damage,health,money,rhealth;
	private String name,cName;
	private Inventory inventory;
	Scanner scan = new Scanner(System.in);
	int charId = 0;
	
	public Player(String name) {
		this.inventory = new Inventory();
		this.name = name;
	}
	
	public void selectChar() {
		switch (charMenu()) {
		case 1:
			initPlayer("Samuray",5,21,15);
			break;
		case 2:
			initPlayer("Okcu",7,18,20);
			break;
		case 3:
			initPlayer("Şövalye",8,24,5);
			break;
		default:
			initPlayer("Samuray",5,21,15);
			break;
		}
		System.out.println("Karakter: " + getcName() + "\t Hasar: " + getDamage() + "\t Sağlık: " + getHealth() + "\t Para: " + getMoney() );
	}
	
	public int charMenu() {
		System.out.println("Lütfen bir karakter seçiniz ");
		System.out.println("1- Samurai \t Hasar : 5 \t Sağlık : 21 \t Para : 15");
		System.out.println("2- Okçu   \t Hasar : 7 \t Sağlık : 18 \t Para : 20");
		System.out.println("3- Şövalye \t Hasar : 8 \t Sağlık : 24 \t Para : 5");
		System.out.println("Seçiminiz");
		try {
		charId = scan.nextInt();
		}catch(InputMismatchException e) {
			scan.next();
			System.out.println("Lütfen 1 ile 3 arası bir sayı giriniz:");
			
			if (scan.hasNextInt()) {
				charId = scan.nextInt();
			}else {
				System.out.println("Otomatik olarak Samurai sınıfına atılıyorsunuz.");
				charId = 1;
			}
			
		}
		while (charId < 1 || charId > 3) {
			System.out.println("Lütfen gerekli bir karakter seçiniz.");
			charId = scan.nextInt();
		}
		
		
		return charId;
	}
	
	public int getTotalDamage() {
		return this.getDamage() + this.getInventory().getDamage();
	}
	
	public void initPlayer(String cName,int damage ,int health,int money) {
		setcName(cName);
		setDamage(damage);
		setHealth(health);
		setMoney(money);
		setRhealth(health);
	}
	
	
	public int getDamage() {
		return damage;
	}
	public void setDamage(int damage) {
		this.damage = damage;
	}
	public int getHealth() {
		return health;
	}
	public void setHealth(int health) {
		this.health = health;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public Inventory getInventory() {
		return inventory;
	}
	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public int getRhealth() {
		return rhealth;
	}

	public void setRhealth(int rhealth) {
		this.rhealth = rhealth;
	}
	
}
