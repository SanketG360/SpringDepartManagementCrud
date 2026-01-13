package com.example.crud.DepartmentManagementSystem.services;

import com.example.crud.DepartmentManagementSystem.dto.DepartmentDTO;
import com.example.crud.DepartmentManagementSystem.entities.DepartmentEntities;
import com.example.crud.DepartmentManagementSystem.exceptions.ResourceNotFoundException;
import com.example.crud.DepartmentManagementSystem.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    private  final DepartmentRepository departmentRepository;
    private  final ModelMapper modelMapper;
    public DepartmentService(DepartmentRepository departmentRepository,ModelMapper modelMapper){
            this.departmentRepository = departmentRepository;
            this.modelMapper = modelMapper;
    }

    public List<DepartmentDTO> getAllDeparments(){
        List<DepartmentEntities> departmentEntities = this.departmentRepository.findAll();
        return departmentEntities.stream().map(departmentEntities1 -> modelMapper.map(departmentEntities,DepartmentDTO.class))
                .collect(Collectors.toList());
    }

    public Optional<DepartmentDTO>getDeparmentById(Long id){
        return this.departmentRepository.findById(id).map(departmentEntities -> modelMapper.map(departmentEntities,DepartmentDTO.class));
    }

    public DepartmentDTO updateDepartmentById(DepartmentDTO departmentDTO ,Long deptId){
        IsExistsDepartmentById(deptId);
        DepartmentEntities departmentEntities = modelMapper.map(departmentDTO,DepartmentEntities.class);
        departmentEntities.setId(deptId);
        DepartmentEntities saveDepartmentEntity= this.departmentRepository.save(departmentEntities);
        return modelMapper.map(saveDepartmentEntity,DepartmentDTO.class);
    }

    public DepartmentDTO createNewDept(DepartmentDTO departmentDTO){
        DepartmentEntities toSaveEntity = modelMapper.map(departmentDTO,DepartmentEntities.class);
        DepartmentEntities savedEmployeeEntity  =  departmentRepository.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity,DepartmentDTO.class);
    }

    public boolean deleteDepartmentById(Long deptId){
        IsExistsDepartmentById(deptId);
        this.departmentRepository.deleteById(deptId);
        return  true;
    }


    public void IsExistsDepartmentById(Long departmentId){
        boolean exist= this.departmentRepository.existsById(departmentId);
        if(!exist) throw new ResourceNotFoundException("Department not found with id "+departmentId);
    }

}
