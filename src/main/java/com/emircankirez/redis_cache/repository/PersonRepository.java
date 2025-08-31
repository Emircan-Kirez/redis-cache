package com.emircankirez.redis_cache.repository;

import com.emircankirez.redis_cache.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
