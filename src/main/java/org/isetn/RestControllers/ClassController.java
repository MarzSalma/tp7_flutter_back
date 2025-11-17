package org.isetn.RestControllers;

import java.util.List;

import org.isetn.entities.Classe;
import org.isetn.repository.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("class")
public class ClassController {

	@Autowired
	private ClasseRepository classeRepository;

	@PostMapping("/add")
	public Classe add(@RequestBody Classe classe) {
		return classeRepository.save(classe);
	}

	@GetMapping("/all")
	public List<Classe> getAll() {
		return classeRepository.findAll();
	}

	@GetMapping("/{id}")
	public Classe getById(@PathVariable Long id) {
		return classeRepository.findById(id).orElse(null);
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable Long id) {
		classeRepository.deleteById(id);
	}

	@PutMapping("/update/{id}")
	public Classe update(@PathVariable Long id, @RequestBody Classe classe) {
		classe.setCodClass(id);
		return classeRepository.save(classe);
	}
}
