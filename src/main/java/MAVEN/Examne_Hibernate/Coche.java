package MAVEN.Examne_Hibernate;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
@Entity
@Table(name = "coche")

public class Coche {
	
	@Id
	@GeneratedValue(strategy= GenerationType.SEQUENCE)
	private Long id;
	
	@Column(name="matricula", nullable=false, unique=true)
	private String matricula;
	
	@OneToMany(cascade=CascadeType.ALL, orphanRemoval=true,fetch=FetchType.LAZY)
	@JoinColumn(name="coche_ID", nullable=false, unique=false)
	
	private List<Reparacion> rep = new ArrayList<Reparacion>();
	
	public Coche() {
		
	}

	public Coche(String matricula, List<Reparacion> rep) {
		
		this.matricula = matricula;
		this.rep = rep;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public List<Reparacion> getRep() {
		return rep;
	}

	public void setRep(List<Reparacion> rep) {
		this.rep = rep;
	}

	@Override
	public String toString() {
		return "Coche [id=" + id + ", matricula=" + matricula + ", rep=" + rep + "]";
	}

	
}