package main;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Game {
	Player player;
	Location location;
	Scanner scan = new Scanner(System.in);
	int selcloc = 0;
	public void login() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Macera oyununa hoşgeldiniz!");
		System.out.print("Oyuna başlamadan önce isminizi giriniz: ");
		String playerName = scan.nextLine();
		player = new Player(playerName);
		player.selectChar();
		start();
	}

	public void start() {
		while (true) {
		System.out.println();
		System.out.println("==================================================================");
		System.out.println();
		System.out.println("Eylem gerçekleştirmek için bir yer seçiniz");
		System.out.println("1. Güvenli Ev ----> Size ait güvenli bir mekan, düşman yok! ");
		System.out.println("2. Mağara --> Karşınıza belki zombi çıkabilir ! ");
		System.out.println("3. Orman --> Karşınıza belki vampir çıkabilir ! ");
		System.out.println("4. Nehir --> Karşınıza belki ayı çıkabilir ! ");
		System.out.println("5. Mağaza --> Silah veya zırh alabilirsinz ! ");
		System.out.print("Gitmek istediğiniz yer : ");
		try {
		    selcloc = scan.nextInt(); 
		    
		    if (selcloc < 1 || selcloc > 5) {
		        System.out.println("Lütfen sadece 1 ile 5 arasında bir sayı giriniz!");
		        continue; 
		    }
		    
		} catch (InputMismatchException e) {
		    // Harf girerse burası yakalıyor
		    System.out.println("Hatalı girdi! Lütfen harf değil, 1-5 arasında bir sayı giriniz!");
		    scan.next(); 
		    continue; 
		}
	
	
	switch (selcloc) {
	case 1:
		location = new SafeHouse(player);
		break;
	case 2:
		location = new Cave(player);
		break;
	case 3:
		location = new Forest(player);
		break;
	case 4:
		location = new River(player);
		break;
	case 5:
		location = new ToolStore(player);
		break;
		
	default:
		location = new SafeHouse(player);
	}
	
	if (location.getClass().getName().equals("SafeHouse")) {
		if(player.getInventory().isFirewood() && player.getInventory().isFood() && player.getInventory().isWater()) {
			System.out.println("Tebrikler oyunu kazandınız ! ");
			break;
		}
	}
	
	if(!location.getLocation()) {
		System.out.println("Oyun bitti");
		break;
		}
	  }
	}
}
