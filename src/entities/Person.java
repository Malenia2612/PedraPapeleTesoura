package entities;

public class Person {
	
	private String name;
	private Integer yearsOld;
	
	public Person() {
		
	}

	public Person(String name, Integer yearsOld) {
		this.name = name;
		this.yearsOld = yearsOld;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getYearsOld() {
		return yearsOld;
	}

	public void setYearsOld(Integer yearsOld) {
		this.yearsOld = yearsOld;
	}

	@Override
	public String toString() {
		return String.format("Name: %s%nAge: %d", name, yearsOld);
	}
	
	
	
}
