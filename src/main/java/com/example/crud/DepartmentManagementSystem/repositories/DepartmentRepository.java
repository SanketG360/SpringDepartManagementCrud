package com.example.crud.DepartmentManagementSystem.repositories;


import com.example.crud.DepartmentManagementSystem.entities.DepartmentEntities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntities,Long> {
}
