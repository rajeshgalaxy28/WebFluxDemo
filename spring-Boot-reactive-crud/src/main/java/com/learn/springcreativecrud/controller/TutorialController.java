package com.learn.springcreativecrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.learn.springcreativecrud.model.Tutorial;
import com.learn.springcreativecrud.service.TutorialService;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class TutorialController {

	@Autowired
	private TutorialService tutorialService;
	
	@PostMapping("/tutorial")
	@ResponseStatus(HttpStatus.CREATED)
	public Mono<Tutorial> saveTutorial(@RequestBody Tutorial tutorial) {
		return tutorialService.save(tutorial);
	}
	
	@GetMapping("/tutorials")
	@ResponseStatus(HttpStatus.OK)
	public Flux<Tutorial> getAllTutorials() {
		return tutorialService.fetchAllTutorials();
	}

	@GetMapping("/tutorial/{id}")
	@ResponseStatus(HttpStatus.OK)
	public Mono<Tutorial> getTutorialById(@PathVariable Long id) {
		return tutorialService.findById(id);
	}
	
	@PutMapping("/tutorials/{id}")
	@ResponseStatus(HttpStatus.OK)
	public Mono<Tutorial> updateTutorial(@PathVariable Long id, @RequestBody Tutorial tutorial) {
		return tutorialService.updateTutorial(id, tutorial);
		
	}
	
	@DeleteMapping("/tutorials/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<Void> deleteTutorialById(@PathVariable Long id) {
		return tutorialService.deleteById(id);
	}
	
	@DeleteMapping("/tutorials")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<Void> deleteAllTutorial() {
		return tutorialService.deleteAll();
	}
}
