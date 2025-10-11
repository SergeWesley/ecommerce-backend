package fr.univlille.sra1.groupeD.referencement_services.domain.model;

public class Customer {
	
	private String name;
	
	public Customer(String name) {
		this.setName(name);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
