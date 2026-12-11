package com.dasther.calendariotributario.service.impl;

import java.util.HashSet;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dasther.calendariotributario.exception.city.CityNotFoundException;
import com.dasther.calendariotributario.exception.company.CompanyAlreadyExistsException;
import com.dasther.calendariotributario.exception.company.CompanyNotFoundException;
import com.dasther.calendariotributario.exception.person.PersonNotFoundException;
import com.dasther.calendariotributario.exception.tax.TaxNotFoundException;
import com.dasther.calendariotributario.mapper.CompanyMapper;
import com.dasther.calendariotributario.model.dto.company.CompanyCreateDto;
import com.dasther.calendariotributario.model.dto.company.CompanyResponseDto;
import com.dasther.calendariotributario.model.dto.company.CompanyUpdateDto;
import com.dasther.calendariotributario.model.entity.City;
import com.dasther.calendariotributario.model.entity.Company;
import com.dasther.calendariotributario.model.entity.Tax;
import com.dasther.calendariotributario.repository.CityRepository;
import com.dasther.calendariotributario.repository.CompanyRepository;
import com.dasther.calendariotributario.repository.PersonRepository;
import com.dasther.calendariotributario.repository.TaxRepository;
import com.dasther.calendariotributario.service.CompanyService;

@Service 
@Transactional(readOnly = true)
public class CompanyServiceImpl implements CompanyService{

    private final CompanyRepository companyRepository;
    private final PersonRepository personRepository;
     private final CityRepository cityRepository;
    private final TaxRepository taxRepository;
    private final CompanyMapper companyMapper;
    
    
    public CompanyServiceImpl(CompanyRepository companyRepository, 
            PersonRepository personRepository,
            CityRepository cityRepository, 
            TaxRepository taxRepository, 
            CompanyMapper companyMapper) {
        
        this.companyRepository = companyRepository;
        this.personRepository = personRepository;
        this.cityRepository = cityRepository;
        this.taxRepository = taxRepository;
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

        var company = companyMapper.toEntity(dto);

        assignRelationsCompany(
            company, dto.legalRepresentativeId(),
            dto.cityIds(), dto.taxIds());

        var saved = companyRepository.save(company);

        return companyMapper.toResponse(saved);

    }

    @Override
    @Transactional 
    public CompanyResponseDto update(CompanyUpdateDto dto) {

        var company = findCompany(dto.nit());
        company.setNameCompany(dto.nameCompany());

        assignRelationsCompany(
            company, dto.legalRepresentativeId(), 
            dto.cityIds(), dto.taxIds());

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

    private void assignRelationsCompany(
            Company company,
            Long legalRepresentativeId,
            List<Long> cityIds,
            List<Long> taxIds) {

        var representative = personRepository.findById(legalRepresentativeId)
                .orElseThrow(PersonNotFoundException::new);

        var cities = findCities(cityIds);

        var taxes = findTaxes(taxIds);

        company.setLegalRepresentative(representative);

        company.getCities().clear(); //se deja para que no cause conflicto con la lista que ya tenga
        company.getCities().addAll(cities);

        company.getTaxes().clear();
        company.getTaxes().addAll(taxes);
    }

    private List<City> findCities(List<Long> ids) {
        var uniqueIds = new HashSet<>(ids);
        var cities = cityRepository.findAllById(uniqueIds);

        if (cities.size() != uniqueIds.size()) {
            throw new CityNotFoundException();
        }

        return cities;
    }

    private List<Tax> findTaxes(List<Long> ids) {
        var uniqueIds = new HashSet<>(ids);
        var taxes = taxRepository.findAllById(uniqueIds);

        if (taxes.size() != uniqueIds.size()) {
            throw new TaxNotFoundException();
        }

        return taxes;
    }
}
