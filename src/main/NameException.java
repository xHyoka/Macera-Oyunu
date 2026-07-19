package main;

public class NameException extends RuntimeException{
	public NameException() {
		super("Sadece sayı girmelisiniz");
	}
}
