package org.isetn.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Matiere {
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long codMat;

	private String intMat;

	private String description;

	@JsonIgnore
	@ManyToMany(mappedBy = "matieres")
	private List<Classe> classes;
}
