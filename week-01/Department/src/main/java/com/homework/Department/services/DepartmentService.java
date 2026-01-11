package com.homework.Department.services;

import com.homework.Department.dtos.DepartmentCreateRequest;
import com.homework.Department.dtos.DepartmentDTO;
import com.homework.Department.dtos.DepartmentPatchRequest;
import com.homework.Department.entities.DepartmentEntity;
import com.homework.Department.exceptions.DepartmentNotFound;
import com.homework.Department.repositories.DepartmentRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    DepartmentRepository departmentRepository;
    ModelMapper modelMapper;

    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    public DepartmentEntity checkDepartmentExistence(Long id){
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                        new DepartmentNotFound("Department Not Found With Id : "+id)
                );
    }

    public DepartmentDTO getDepartmentById(Long id) {
        DepartmentEntity departmentEntity = checkDepartmentExistence(id);
        return modelMapper.map(departmentEntity, DepartmentDTO.class);
    }

    public DepartmentDTO newDepartment(DepartmentCreateRequest department) {
        DepartmentEntity departmentEntity = modelMapper.map(department, DepartmentEntity.class);
        return modelMapper.map(departmentRepository.save(departmentEntity), DepartmentDTO.class);
    }

    public List<DepartmentDTO> allDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentEntity -> modelMapper.map(departmentEntity, DepartmentDTO.class))
                .collect(Collectors.toList());
    }

    public DepartmentDTO updateDepartment(DepartmentCreateRequest department, Long departmentId) {
        checkDepartmentExistence(departmentId);
        DepartmentEntity departmentEntity = modelMapper.map(department, DepartmentEntity.class);
        departmentEntity.setId(departmentId);
        return modelMapper.map(departmentRepository.save(departmentEntity), DepartmentDTO.class);
    }

    public DepartmentDTO updatePartialDepartment(DepartmentPatchRequest departmentUpdates, Long departmentId) {
//        DepartmentEntity departmentEntity = checkDepartmentExistence(departmentId);
//        updates.forEach((field, value) -> {
//            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(DepartmentEntity.class, field);
//            fieldToBeUpdated.setAccessible(true);
//            ReflectionUtils.setField(fieldToBeUpdated, departmentEntity, value);
//        });
//        return modelMapper.map(departmentRepository.save(departmentEntity), DepartmentDTO.class);

        DepartmentEntity departmentEntity = checkDepartmentExistence(departmentId);
        if(departmentUpdates.getTitle()!=null){
            departmentEntity.setTitle(departmentUpdates.getTitle());
        }
        if(departmentUpdates.getCreatedAt()!=null){
            departmentEntity.setCreatedAt(departmentUpdates.getCreatedAt());
        }
        if(departmentUpdates.getActive()!=null){
            departmentEntity.setActive(departmentUpdates.getActive());
        }
        if(departmentUpdates.getPassword()!=null){
            departmentEntity.setPassword(departmentUpdates.getPassword());
        }
        if(departmentUpdates.getEmail()!=null){
            departmentEntity.setEmail(departmentUpdates.getEmail());
        }
        if(departmentUpdates.getUrl()!=null){
            departmentEntity.setUrl(departmentUpdates.getUrl());
        }
        if(departmentUpdates.getCreditCardNumber()!=null){
            departmentEntity.setCreditCardNumber(departmentUpdates.getCreditCardNumber());
        }

        return modelMapper.map(departmentRepository.save(departmentEntity), DepartmentDTO.class);
    }

    public String deleteDepartment(Long departmentId) {
        DepartmentEntity departmentEntity = checkDepartmentExistence(departmentId);
        departmentRepository.deleteById(departmentId);
        return "Department Removed";
    }
}
