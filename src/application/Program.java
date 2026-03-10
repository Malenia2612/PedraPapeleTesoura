package application;

import java.util.Random;
import java.util.Scanner;

import model.entities.Move;

public class Program {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("===========================");
		System.out.println("Pedra, papel, tesoura, lagarto ou spock?");
		System.out.println("===========================");
		System.out.println("Escolha: ");
		Move Jogador = Move.valueOf(sc.next().toUpperCase());
		Move Computador = Move.values()[new Random().nextInt(Move.values().length)];
		
		if (Jogador == Computador) {
			System.out.println("Empate!");
		} else if (Jogador.vence(Computador)) {
			System.out.println("Jogador Venceu");
		} else {
			System.out.println("Computador Venceu!");
		}
		
		
		
		sc.close();
	}

}
