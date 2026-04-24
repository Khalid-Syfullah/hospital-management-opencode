package com.hospital.ward.service;

import com.hospital.exception.BadRequestException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.ward.dto.BedRequest;
import com.hospital.ward.dto.BedResponse;
import com.hospital.ward.dto.WardRequest;
import com.hospital.ward.dto.WardResponse;
import com.hospital.ward.entity.Bed;
import com.hospital.ward.entity.Ward;
import com.hospital.ward.mapper.BedMapper;
import com.hospital.ward.mapper.WardMapper;
import com.hospital.ward.repository.BedRepository;
import com.hospital.ward.repository.WardRepository;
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
public class WardService {

    private final WardRepository wardRepository;
    private final BedRepository bedRepository;
    private final WardMapper wardMapper;
    private final BedMapper bedMapper;

    @Transactional
    public WardResponse createWard(WardRequest request) {
        if (wardRepository.findByName(request.getName()).isPresent()) {
            throw new BadRequestException("Ward with this name already exists");
        }

        Ward ward = wardMapper.toEntity(request);
        
        if (request.getTotalBeds() != null) {
            ward.setTotalBeds(request.getTotalBeds());
        } else {
            ward.setTotalBeds(0);
        }

        ward = wardRepository.save(ward);
        log.info("Ward created: {}", ward.getName());
        return wardMapper.toResponse(ward);
    }

    public List<WardResponse> getAllWards() {
        return wardRepository.findAll().stream()
                .map(wardMapper::toResponse)
                .collect(Collectors.toList());
    }

    public WardResponse getWardById(UUID id) {
        Ward ward = wardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found"));
        return wardMapper.toResponse(ward);
    }

    @Transactional
    public BedResponse createBed(UUID wardId, BedRequest request) {
        Ward ward = wardRepository.findById(wardId)
                .orElseThrow(() -> new ResourceNotFoundException("Ward not found"));

        if (bedRepository.findByBedNumberAndWardId(request.getBedNumber(), wardId).isPresent()) {
            throw new BadRequestException("Bed with this number already exists in this ward");
        }

        Bed bed = bedMapper.toEntity(request);
        bed.setWard(ward);
        
        if (request.getStatus() != null) {
            try {
                bed.setStatus(Bed.Status.valueOf(request.getStatus()));
            } catch (IllegalArgumentException e) {
                bed.setStatus(Bed.Status.AVAILABLE);
            }
        } else {
            bed.setStatus(Bed.Status.AVAILABLE);
        }

        bed = bedRepository.save(bed);
        log.info("Bed {} created in ward {}", bed.getBedNumber(), ward.getName());
        return bedMapper.toResponse(bed);
    }

    public List<BedResponse> getBedsByWard(UUID wardId) {
        if (!wardRepository.existsById(wardId)) {
            throw new ResourceNotFoundException("Ward not found");
        }
        
        return bedRepository.findByWardId(wardId).stream()
                .map(bedMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public BedResponse updateBedStatus(UUID bedId, String status) {
        Bed bed = bedRepository.findById(bedId)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found"));

        try {
            bed.setStatus(Bed.Status.valueOf(status.toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid status. Must be AVAILABLE, OCCUPIED, or MAINTENANCE");
        }

        bed = bedRepository.save(bed);
        log.info("Bed {} status updated to {}", bed.getBedNumber(), bed.getStatus());
        return bedMapper.toResponse(bed);
    }
}
