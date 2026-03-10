package model.entities;

import model.services.FlexibleInterface;

public enum Move implements FlexibleInterface{
	PEDRA, 
	PAPEL, 
	TESOURA, 
	LAGARTO, 
	SPOCK;

	@Override
	public boolean vence(Move outro) {
		return (this == PEDRA && outro == TESOURA) || 
				(this == PAPEL && outro == PEDRA) || 
				(this == TESOURA && outro == PAPEL) || 
				(this == PEDRA && outro == LAGARTO) ||
				(this == LAGARTO && outro == SPOCK) ||
				(this == SPOCK && outro == TESOURA) ||
				(this == TESOURA && outro == LAGARTO) ||
				(this == LAGARTO && outro == PAPEL) ||
				(this == PAPEL && outro == SPOCK) ||
				(this == SPOCK && outro == PEDRA);

	}

}
