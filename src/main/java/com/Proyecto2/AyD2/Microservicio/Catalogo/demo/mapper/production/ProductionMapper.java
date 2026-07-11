package com.Proyecto2.AyD2.Microservicio.Catalogo.demo.mapper.production;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.CompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MovieCompanyDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.MoviePersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.dto.production.PersonDTO;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Company;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MovieCompany;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.MoviePerson;
import com.Proyecto2.AyD2.Microservicio.Catalogo.demo.models.production.Person;

/**
 * Mapper para entidades de producción y sus DTOs.
 */
@Mapper(componentModel = "spring")
public interface ProductionMapper {
    @Mapping(target = "country", source = "country.name")
    PersonDTO toPersonDTO(Person person);

    CompanyDTO toCompanyDTO(Company company);

    Company toCompany(CompanyDTO companyDTO);

    @Mapping(target = "country", ignore = true)
    Person toPerson(PersonDTO personDTO);

    @Mapping(target = "fullName", source = "person.fullName")
    @Mapping(target = "role", source = "role.name")
    @Mapping(target = "characterName", source = "characterName")
    MoviePersonDTO toMoviePersonDTO(MoviePerson moviePerson);

    @Mapping(target = "companyName", source = "company.name")
    @Mapping(target = "companyRole", source = "companyRole.name")
    MovieCompanyDTO toMovieCompanyDTO(MovieCompany movieCompany);

}
