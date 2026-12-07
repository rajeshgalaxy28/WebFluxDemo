package com.learn.springcreativecrud.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.springcreativecrud.dao.TutorialRepository;
import com.learn.springcreativecrud.model.Tutorial;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class TutorialServiceImpl implements TutorialService {
	
	@Autowired
	public TutorialRepository tutorialRepository;

	@Override
	public Mono<Tutorial> save(Tutorial tutorial) {
		return tutorialRepository.save(tutorial);
	}

	@Override
	public Flux<Tutorial> fetchAllTutorials() {
		return tutorialRepository.findAll();
	}

	@Override
	public Mono<Tutorial> findById(Long id) {
		return tutorialRepository.findById(id);
	}

	@Override
	public Mono<Tutorial> updateTutorial(Long id, Tutorial tutorial) {
		return tutorialRepository.findById(id).
				map(Optional::of)
				.defaultIfEmpty(Optional.empty())
				.flatMap(optionalTutorial -> {
					if(optionalTutorial.isPresent()) {
						tutorial.setId(id);
						return tutorialRepository.save(tutorial);
					}
					return Mono.empty();
				});
	}

	@Override
	public Mono<Void> deleteById(Long id) {
		
		return tutorialRepository.deleteById(id);
	}

	@Override
	public Mono<Void> deleteAll() {
		
		return tutorialRepository.deleteAll();
	}
}
