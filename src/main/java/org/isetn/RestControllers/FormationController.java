package org.isetn.RestControllers;

import java.util.List;

import org.isetn.entities.Formation;

import org.isetn.repository.FormationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("formation")
public class FormationController {

	@Autowired
	private FormationRepository formationRepository;

	@PostMapping("/add")
	public Formation add(@RequestBody Formation formation) {
		return formationRepository.save(formation);
	}

	@GetMapping("/all")
	public List<Formation> getAll() {
		return formationRepository.findAll();
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable Long id) {
		formationRepository.deleteById(id);
	}

	@PutMapping("/update/{id}")
	public Formation update(@PathVariable Long id, @RequestBody Formation formation) {
		formation.setId(id);
		return formationRepository.save(formation);
	}
}
