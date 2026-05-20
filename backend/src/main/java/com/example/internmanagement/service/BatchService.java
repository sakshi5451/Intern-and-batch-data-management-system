package com.example.internmanagement.service;

import com.example.internmanagement.dto.BatchRequest;
import com.example.internmanagement.dto.BatchResponse;
import com.example.internmanagement.dto.InternResponse;
import com.example.internmanagement.entity.Batch;
import com.example.internmanagement.entity.Intern;
import com.example.internmanagement.exception.ResourceNotFoundException;
import com.example.internmanagement.repository.BatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BatchService {

    private final BatchRepository batchRepository;

    public BatchService(BatchRepository batchRepository) {
        this.batchRepository = batchRepository;
    }

    public BatchResponse createBatch(BatchRequest request) {
        if (request.getStartDate() == null) {
            throw new IllegalArgumentException("Start date is mandatory");
        }
        Batch batch = new Batch();
        batch.setStartDate(request.getStartDate());
        batch.setEndDate(request.getStartDate().plusMonths(6)); // Auto calculated

        Batch savedBatch = batchRepository.save(batch);
        return mapToResponse(savedBatch);
    }

    @Transactional(readOnly = true)
    public List<BatchResponse> getAllBatches() {
        return batchRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BatchResponse getBatchById(Long id) {
        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with id: " + id));
        return mapToResponse(batch);
    }

    private BatchResponse mapToResponse(Batch batch) {
        BatchResponse response = new BatchResponse();
        response.setId(batch.getId());
        response.setStartDate(batch.getStartDate());
        response.setEndDate(batch.getEndDate());
        response.setTotalInternCount(batch.getInterns() != null ? batch.getInterns().size() : 0);
        
        if (batch.getInterns() != null) {
            List<InternResponse> internResponses = batch.getInterns().stream().map(intern -> {
                InternResponse ir = new InternResponse();
                ir.setId(intern.getId());
                ir.setInternId(intern.getInternId());
                ir.setName(intern.getName());
                ir.setEmail(intern.getEmail());
                ir.setMobile(intern.getMobile());
                ir.setIdCardType(intern.getIdCardType());
                ir.setJoiningDate(intern.getJoiningDate());
                ir.setBatchId(batch.getId());
                return ir;
            }).collect(Collectors.toList());
            response.setInterns(internResponses);
        }
        return response;
    }
}
