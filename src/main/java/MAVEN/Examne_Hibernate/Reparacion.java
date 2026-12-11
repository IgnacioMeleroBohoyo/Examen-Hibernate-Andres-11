package MAVEN.Examne_Hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="reparacines")

public class Reparacion {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	private Long id;
	
	
	
	@Column(name="fecha", nullable=false)
	private String LocalDate;
	
	@Column(name="descripcion", nullable=false)
	private String descripcion;

	public Reparacion(Long id, String localDate, String descripcion) {
		
		this.id = id;
		LocalDate = localDate;
		this.descripcion = descripcion;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLocalDate() {
		return LocalDate;
	}

	public void setLocalDate(String localDate) {
		LocalDate = localDate;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	@Override
	public String toString() {
		return "Reparacion [id=" + id + ", LocalDate=" + LocalDate + ", descripcion=" + descripcion + "]";
	}
	
	

}
