package com.dasther.calendariotributario.service.impl;

import com.dasther.calendariotributario.service.EncryptionService;
import com.dasther.calendariotributario.service.PersonService;


import java.util.List;

import org.springframework.stereotype.Service;

import com.dasther.calendariotributario.model.dto.person.PersonCreateDto;
import com.dasther.calendariotributario.model.dto.person.PersonResponseDto;
import com.dasther.calendariotributario.model.dto.person.PersonUpdateDto;
import com.dasther.calendariotributario.exception.person.PersonAlreadyExistsException;
import com.dasther.calendariotributario.exception.person.PersonNotFoundException;
import com.dasther.calendariotributario.exception.person.PersonUserNameDianAlreadyExistsException;
import com.dasther.calendariotributario.exception.person.PersonUserNameTownHallAlreadyExistsException;
import com.dasther.calendariotributario.mapper.PersonMapper;
import com.dasther.calendariotributario.repository.PersonRepository;

@Service
public class PersonServiceImpl implements PersonService {
    private final PersonRepository personRepository;
    private final EncryptionService encryptionService;
    private final PersonMapper personMapper;

    public PersonServiceImpl(PersonRepository personRepository,
            EncryptionService encryptionService,
            PersonMapper personMapper) {
        this.personRepository = personRepository;
        this.encryptionService = encryptionService;
        this.personMapper = personMapper;
    }

    @Override
    public List<PersonResponseDto> getAll() {
        return personRepository.findAll().stream()
                .map(personMapper::toResponse)
                .toList();
    }

    @Override
    public PersonResponseDto getById(long id) {
        var person = personRepository.findById(id)
                .orElseThrow(PersonNotFoundException::new);

        return personMapper.toResponse(person);
    }

    @Override
    public PersonResponseDto create(PersonCreateDto dto) {

        if (personRepository.existsById(dto.idCard())) {
            throw new PersonAlreadyExistsException();
        }

        if (personRepository.existsByUserNameDian(dto.userNameDian())){
            throw new PersonUserNameDianAlreadyExistsException();
        }

        if (personRepository.existsByUserNameTownHall(dto.userNameTownHall())) {
            throw new PersonUserNameTownHallAlreadyExistsException();
        }
        
        var person = personMapper.toEntity(dto);
        person.setPasswordDian(encryptionService.encrypt(dto.passwordDian()));
        person.setPasswordTownHall(encryptionService.encrypt(dto.passwordTownHall()));

        var saved = personRepository.save(person);
        return personMapper.toResponse(saved);
    }

    @Override
    public PersonResponseDto update(PersonUpdateDto dto) {

        var actualPerson = personRepository.findById(dto.idCard())
                .orElseThrow(PersonNotFoundException::new);

        var person = personMapper.toEntity(dto);
        person.setPasswordDian(actualPerson.getPasswordDian());
        person.setPasswordTownHall(actualPerson.getPasswordTownHall());

        person = personRepository.save(person);
        return personMapper.toResponse(person);
    }

    @Override
    public void delete(Long id) {
        var person = personRepository.findById(id)
                .orElseThrow(PersonNotFoundException::new);

        personRepository.delete(person);
    }

}
