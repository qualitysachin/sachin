package springboot5th._thpartyapplication.Dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class DummyDto {
	@Id
	private int id;
	
	private String name;
	
	private String Email;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}
	
	
	

}
