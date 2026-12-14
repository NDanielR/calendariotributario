package com.dasther.calendariotributario.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dasther.calendariotributario.exception.company.CompanyAlreadyExistsException;
import com.dasther.calendariotributario.exception.company.CompanyNotFoundException;
import com.dasther.calendariotributario.exception.person.PersonNotFoundException;
import com.dasther.calendariotributario.mapper.CompanyMapper;
import com.dasther.calendariotributario.model.dto.company.CompanyCreateDto;
import com.dasther.calendariotributario.model.dto.company.CompanyResponseDto;
import com.dasther.calendariotributario.model.dto.company.CompanyUpdateDto;
import com.dasther.calendariotributario.model.entity.Company;
import com.dasther.calendariotributario.model.entity.Person;
import com.dasther.calendariotributario.repository.CompanyRepository;
import com.dasther.calendariotributario.repository.PersonRepository;
import com.dasther.calendariotributario.service.CompanyService;

@Service 
@Transactional(readOnly = true)
public class CompanyServiceImpl implements CompanyService{

    private final CompanyRepository companyRepository;
    private final PersonRepository personRepository;
    private final CompanyMapper companyMapper;
    
    
    public CompanyServiceImpl(CompanyRepository companyRepository, 
            PersonRepository personRepository,
            CompanyMapper companyMapper) {
        
        this.companyRepository = companyRepository;
        this.personRepository = personRepository;
        this.companyMapper = companyMapper;
    }

    @Override
    public List<CompanyResponseDto> getAll() {
        
        return companyRepository.findAll().stream()
                .map(companyMapper::toResponse)
                .toList();
    }

    @Override
    public CompanyResponseDto getById(String nit) {
        
        var company = findCompany(nit);
        return companyMapper.toResponse(company);
    }

    @Override
    @Transactional 
    public CompanyResponseDto create(CompanyCreateDto dto) {

        if(companyRepository.existsById(dto.nit())){
            throw new CompanyAlreadyExistsException();
        }

       var representative = findRepresentative(
                dto.legalRepresentativeId());

        var company = companyMapper.toEntity(dto);
        company.setLegalRepresentative(representative);

        var saved = companyRepository.save(company);

        return companyMapper.toResponse(saved);

    }

    @Override
    @Transactional 
    public CompanyResponseDto update(CompanyUpdateDto dto) {

        var company = findCompany(dto.nit());

        var representative = findRepresentative(
                dto.legalRepresentativeId());

        companyMapper.updateEntity(dto, company);
        company.setLegalRepresentative(representative);

        var saved = companyRepository.save(company);

        return companyMapper.toResponse(saved);
    }

    @Override
    @Transactional 
    public void delete(String nit) {

        var company = findCompany(nit);
        companyRepository.delete(company);
    }
    
    private Company findCompany(String nit){
        return companyRepository.findById(nit)
                .orElseThrow(CompanyNotFoundException :: new);
    }

    private Person findRepresentative(Long idCard) {
        return personRepository.findById(idCard)
                .orElseThrow(PersonNotFoundException::new);
    }
}
