package org.isetn.RestControllers;

import java.util.List;


import org.isetn.entities.Matiere;

import org.isetn.repository.MatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("matiere")
public class MatiereController {

	@Autowired
	private MatiereRepository matiereRepository;

	@PostMapping("/add")
	public Matiere add(@RequestBody Matiere matiere) {
		return matiereRepository.save(matiere);
	}

	@GetMapping("/all")
	public List<Matiere> getAll() {
		return matiereRepository.findAll();
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable Long id) {
		matiereRepository.deleteById(id);
	}

	@PutMapping("/update/{id}")
	public Matiere update(@PathVariable Long id, @RequestBody Matiere matiere) {
		matiere.setCodMat(id);
		return matiereRepository.save(matiere);
	}
}
