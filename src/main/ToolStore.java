package main;

import java.util.Scanner;

public class ToolStore extends NormalLoc{
	Scanner scan = new Scanner(System.in);
	ToolStore(Player player) {
		super(player, "Mağaza");
	}
	public boolean getLocation() {
		System.out.println("Para : " + player.getMoney());
		System.out.println("1. Silahlar");
		System.out.println("2. Zırhlar");
		System.out.println("3. Çıkış");
		System.out.print("Seçiminiz : ");
		int selTool = scan.nextInt();
		switch (selTool) {
		case 1: 
			int selItemId = weaponMenu();
			buyWeapon(selItemId);
			break;
		
		case 2:
			selItemId = armorMenu();
			buyArmor(selItemId);
			
			break;
		default:
			break;
	
		}
		return true;
	}
	
	public int armorMenu() {
		System.out.println("1.Hafif\t <Ücret : 15 - Hasar : 1>");
		System.out.println("2.Orta\t <Ücret : 25 - Hasar : 3>");
		System.out.println("3.Ağır\t <Ücret : 40 - Hasar : 5>");
		System.out.println("4.Çıkış");
		System.out.print("Silah seçiniz : ");
		int selArmorId = scan.nextInt();
		return selArmorId;
	}
	
	public void buyArmor(int ItemId) {
		int avoid=0,price=0;
		String aName = null;
		switch(ItemId) {
		case 1:
			armorsetter(1,15,"Hafif");
			break;
		case 2:
			armorsetter(3,25,"Orta");
			break;
		case 3:
			armorsetter(5,40,"Ağır");
			break;
		default:
			System.out.println("Geçersiz işlem!");
		}
	
	}
	public void armorsetter(int avoid,int price,String aName) {
	if (player.getMoney() >= price) {
	player.getInventory().setArmor(avoid);
	player.getInventory().setaName(aName);
	player.setMoney(player.getMoney() - price);
	System.out.println(aName + " Zırhını satın aldınız, Engellenen Hasar : " + player.getInventory().getArmor());
	}else {
		System.out.println("Yetersiz Bakiye");
		}
	
	}
	
	
	
	public int weaponMenu() {
		System.out.println("1.Tabanca\t <Ücret : 5 - Hasar : 2>");
		System.out.println("2.Kılıç\t <Ücret : 35 - Hasar : 3>");
		System.out.println("3.Tüfek\t <Ücret : 45 - Hasar : 7>");
		System.out.println("4.Çıkış");
		System.out.print("Silah seçiniz : ");
		int selWeaponId = scan.nextInt();
		return selWeaponId;
		}
	
	public void buyWeapon(int ItemId) {
		int damage=0,price=0;
		String wName = null;
		switch(ItemId) {
		case 1:
			equipmentsetter(2,25,"Tabanca");
			break;
		case 2:
			equipmentsetter(3,35,"Kılıç");
			break;
		case 3:
			equipmentsetter(7,45,"Tüfek");

			break;
		default:
			System.out.println("Geçersiz işlem!");
		}

		}
		
	public void equipmentsetter(int damage,int price,String wName) {
	if (player.getMoney() >= price) {
	player.getInventory().setDamage(damage);
	player.getInventory().setwName(wName);
	player.setMoney(player.getMoney() - price);
	System.out.println(wName + " Silahını satın aldınız, önceki hasar : " + player.getDamage() + "Yeni hasar : " + (player.getTotalDamage()));
	}else {
		System.out.println("Yetersiz Bakiye");
		}
	
	}
		
}
	
