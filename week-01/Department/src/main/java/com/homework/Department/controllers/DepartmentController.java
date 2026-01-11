package com.homework.Department.controllers;

import com.homework.Department.advices.ApiResponse;
import com.homework.Department.dtos.DepartmentCreateRequest;
import com.homework.Department.dtos.DepartmentDTO;
import com.homework.Department.dtos.DepartmentPatchRequest;
import com.homework.Department.entities.DepartmentEntity;
import com.homework.Department.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping(path="/department")
public class DepartmentController {

    DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping(path="/")
    public ResponseEntity<ApiResponse<String>> checkServerStatus(){
        return ResponseEntity.ok(new ApiResponse<>("Tomcat server running on port 8080"));
    }

    @GetMapping(path="/{departmentId}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable(name="departmentId") Long id){
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @PostMapping(path="/newDepartment")
    public ResponseEntity<DepartmentDTO> newDepartment(@RequestBody @Valid DepartmentCreateRequest department){
        return new ResponseEntity<>(departmentService.newDepartment(department), HttpStatus.CREATED);
    }

    @GetMapping(path="/allDepartments")
    public ResponseEntity<List<DepartmentDTO>> allDepartments(){
        return ResponseEntity.ok(departmentService.allDepartments());
    }

    @PutMapping(path="/updateDepartment/{departmentId}")
    public ResponseEntity<DepartmentDTO> updateDepartment(@RequestBody @Valid DepartmentCreateRequest department, @PathVariable Long departmentId){
        return ResponseEntity.ok(departmentService.updateDepartment(department, departmentId));
    }

    @PatchMapping(path="/updatePartialDepartment/{departmentId}")
    public ResponseEntity<DepartmentDTO> updatePartialDepartment(@RequestBody @Valid DepartmentPatchRequest departmentUpdates, @PathVariable Long departmentId){
        return ResponseEntity.ok(departmentService.updatePartialDepartment(departmentUpdates, departmentId));
    }

    @DeleteMapping(path="/deleteDepartment/{departmentId}")
    public ResponseEntity<ApiResponse<String>> deleteDepartment(@PathVariable Long departmentId){
        return ResponseEntity.ok(new ApiResponse<>(departmentService.deleteDepartment(departmentId)));
    }
}
