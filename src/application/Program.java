package application;

import java.util.Random;
import java.util.Scanner;

public class Program {
	
	public enum Move {
		PEDRA,
		PAPEL,
		TESOURA;
		
		public boolean vence (Move outro) {
	return (this == PEDRA && outro == TESOURA) ||
			(this == TESOURA && outro == PAPEL) ||
			(this == PAPEL && outro == PEDRA);
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Escolha: Pedra, Papel ou Tesoura.");
		System.out.println("Escolha: ");
		Move jogador = Move.valueOf(sc.next().toUpperCase()); //Criei aqui um metodo para o usuario fazer a sua escolha mas também pode inserir ja direto
		Move computador = Move.values()[new Random().nextInt(3)]; //Achei interessante esse ramdom em que o computador faça jogadas aleatorias
		// Pode adicionar dentro do nextInt o tamanho do nosso enum usando o Move.values().length) sem precisar alterar manualmente
		if (jogador == computador) {
			System.out.println("Empate!!!");
			
		} else if (jogador.vence(computador)) {
			System.out.println("Jogador Venceu!!");
			
		} else {
			System.out.println("Jogador perdeu!!!");
		}
		
		sc.close();
	}

}
