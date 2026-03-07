package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Person;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<Person> person = new ArrayList<>();
		
		System.out.println("Quantas pessoas serão cadastradas?");
		int n = sc.nextInt();
		
		for (int i = 1; i <= n; i++) {
			System.out.print("Nome da pessoa desejada: ");
			String name = sc.next();
			sc.nextLine();
			System.out.print("Idade da pessoa desejada: ");
			int yearsOld = sc.nextInt();
					
			Person p = new Person(name, yearsOld);
			
			person.add(p);
		}
		
		for (Person pessoa : person) {
			System.out.println("===================");
			
			System.out.println(pessoa);
			System.out.println("===================");
			System.out.println();
		}
		System.out.println();
		
		
		
		
		
		sc.close();
	}

}
