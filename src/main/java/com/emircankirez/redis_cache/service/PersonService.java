package com.emircankirez.redis_cache.service;

import com.emircankirez.redis_cache.model.Person;
import com.emircankirez.redis_cache.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    private static final Logger logger = LoggerFactory.getLogger(PersonService.class);
    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Cacheable(value = "persons", unless = "#result == null")
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    @Cacheable(value = "person_id", key = "#id", unless = "#result == null")
    public Person getPersonById(Long id) {
        logger.info("Cache miss for person with id: {}", id);
        return personRepository.findById(id).orElse(null);
    }

    @CacheEvict(value = "persons", allEntries = true)
    public Person savePerson(Person person) {
        return personRepository.save(person);
    }

    @Caching(
            evict = {
                    @CacheEvict(value = "persons", allEntries = true),
                    @CacheEvict(value = "person_id", key = "#id")
            }
    )
    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }

    // @Caching is used to combine multiple cache operations
    @Caching(
            evict = {
                    @CacheEvict(value = "persons", allEntries = true)
            },
            put = {
                    @CachePut(value = "person_id", key = "#id", unless = "#result == null")
            }
    )
    public Person updatePerson(Long id, Person updatedPerson) {
        return personRepository.findById(id)
                .map(person -> {
                    person.setName(updatedPerson.getName());
                    return personRepository.save(person);
                })
                .orElse(null);
    }
}
