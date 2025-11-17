package org.isetn.RestControllers;

import java.util.List;

import org.isetn.entities.Etudiant;
import org.isetn.entities.Formation;
import org.isetn.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("etudiant")
public class EtudiantController {

	@Autowired
	private EtudiantRepository etudiantRepository;

	@PostMapping("/add")
	public Etudiant add(@RequestBody Etudiant etudiant) {
		return etudiantRepository.save(etudiant);
	}

	@GetMapping("/all")
	public List<Etudiant> getAll() {
		return etudiantRepository.findAll();
	}

	@GetMapping("/byClass/{id}")
	public List<Etudiant> getByClass(@PathVariable Long id) {
		return etudiantRepository.findByClasseCodClass(id);
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable Long id) {
		etudiantRepository.deleteById(id);
	}

	@PutMapping("/update/{id}")
	public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e) {
		e.setId(id);
		return etudiantRepository.save(e);
	}
}
