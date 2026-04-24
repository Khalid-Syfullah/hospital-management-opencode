package com.hospital.department.service;

import com.hospital.department.dto.DepartmentRequest;
import com.hospital.department.dto.DepartmentResponse;
import com.hospital.department.entity.Department;
import com.hospital.department.mapper.DepartmentMapper;
import com.hospital.department.repository.DepartmentRepository;
import com.hospital.doctor.entity.Doctor;
import com.hospital.doctor.repository.DoctorRepository;
import com.hospital.exception.BadRequestException;
import com.hospital.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    private final DoctorRepository doctorRepository;

    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        if (departmentRepository.existsByName(request.getName())) {
            throw new BadRequestException("Department already exists");
        }

        Department department = departmentMapper.toEntity(request);

        if (request.getHeadOfDepartmentId() != null) {
            Doctor hod = doctorRepository.findById(request.getHeadOfDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
            department.setHeadOfDepartment(hod);
        }

        department = departmentRepository.save(department);
        log.info("Department created: {}", department.getName());
        return departmentMapper.toResponse(department);
    }

    public List<DepartmentResponse> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(departmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public DepartmentResponse getDepartmentById(UUID id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        return departmentMapper.toResponse(department);
    }

    public Department getDepartmentEntityById(UUID id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
    }

    @Transactional
    public DepartmentResponse updateDepartment(UUID id, DepartmentRequest request) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        department.setName(request.getName());
        department.setDescription(request.getDescription());
        department.setLocation(request.getLocation());
        department.setPhoneNumber(request.getPhoneNumber());
        department.setEmail(request.getEmail());

        if (request.getHeadOfDepartmentId() != null) {
            Doctor hod = doctorRepository.findById(request.getHeadOfDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
            department.setHeadOfDepartment(hod);
        }

        department = departmentRepository.save(department);
        log.info("Department updated: {}", department.getName());
        return departmentMapper.toResponse(department);
    }

    @Transactional
    public void deleteDepartment(UUID id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        department.softDelete();
        departmentRepository.save(department);
        log.info("Department deleted: {}", department.getName());
    }
}