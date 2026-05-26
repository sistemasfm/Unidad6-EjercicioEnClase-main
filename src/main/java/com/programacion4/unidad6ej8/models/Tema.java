package com.programacion4.unidad6ej8.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Representa un tema o unidad temática dentro de un curso.
 * Cada tema pertenece obligatoriamente a un único curso.
 */
// Entidad JPA; tabla física "tema".
@Entity
@Table(name = "tema")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tema {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String nombre;

	// Duración estimada del tema expresada en horas.
	@Column(nullable = false)
	private int duracionHoras;

	// Curso al que pertenece este tema; define la FK curso_id.
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "curso_id", nullable = false)
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private Curso curso;
}
