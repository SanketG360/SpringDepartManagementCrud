package com.example.crud.DepartmentManagementSystem.controller;


import com.example.crud.DepartmentManagementSystem.dto.DepartmentDTO;
import com.example.crud.DepartmentManagementSystem.exceptions.ResourceNotFoundException;
import com.example.crud.DepartmentManagementSystem.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("department")
public class DepartmentController {
    private DepartmentService departmentService;
    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDeparments(){
        return ResponseEntity.ok(departmentService.getAllDeparments());
    }


    @GetMapping("/{deptId}")
    public ResponseEntity<DepartmentDTO> getDeparmentById(@PathVariable Long deptId){
        Optional<DepartmentDTO> departmentDTO = departmentService.getDeparmentById(deptId);
        return departmentDTO.map(departmentDTO1 -> ResponseEntity.ok(departmentDTO1)).orElseThrow(()-> new ResourceNotFoundException("Department was not found "+deptId));

    }

    @PostMapping()
    public ResponseEntity<DepartmentDTO> createNewDept(@RequestBody @Valid DepartmentDTO departmentDTO){
            DepartmentDTO departmentDTO1 = departmentService.createNewDept(departmentDTO);
            return new ResponseEntity<>(departmentDTO1,HttpStatus.CREATED);
    }

    @PutMapping(path = "/{departmentId}")
    public ResponseEntity<DepartmentDTO> updateEmployeeById(@RequestBody  @Valid   DepartmentDTO departmentDTO,@PathVariable Long departmentId) {
        return ResponseEntity.ok(this.departmentService.updateDepartmentById(departmentDTO,departmentId));
    }

    @DeleteMapping(path = "/{departmentId}")
    public ResponseEntity<Boolean>  deleteEmployeeById(@PathVariable Long departmentId){
        boolean gotDeleted = this.departmentService.deleteDepartmentById(departmentId);
        if(gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

}
