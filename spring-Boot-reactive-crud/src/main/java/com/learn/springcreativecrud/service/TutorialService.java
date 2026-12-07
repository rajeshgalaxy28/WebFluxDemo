package com.learn.springcreativecrud.service;

import com.learn.springcreativecrud.model.Tutorial;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TutorialService {

	Mono<Tutorial> save(Tutorial tutorial);

	Flux<Tutorial> fetchAllTutorials();

	Mono<Tutorial> findById(Long id);

	Mono<Tutorial> updateTutorial(Long id, Tutorial tutorial);

	Mono<Void> deleteById(Long id);

	Mono<Void> deleteAll();

}
	