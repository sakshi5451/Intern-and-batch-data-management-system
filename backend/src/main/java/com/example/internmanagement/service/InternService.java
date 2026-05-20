package com.example.internmanagement.service;

import com.example.internmanagement.dto.InternRequest;
import com.example.internmanagement.dto.InternResponse;
import com.example.internmanagement.entity.Batch;
import com.example.internmanagement.entity.Intern;
import com.example.internmanagement.exception.ResourceNotFoundException;
import com.example.internmanagement.repository.BatchRepository;
import com.example.internmanagement.repository.InternRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class InternService {

    private final InternRepository internRepository;
    private final BatchRepository batchRepository;

    public InternService(InternRepository internRepository, BatchRepository batchRepository) {
        this.internRepository = internRepository;
        this.batchRepository = batchRepository;
    }

    public InternResponse addIntern(InternRequest request) {
        Batch batch = batchRepository.findById(request.getBatchId())
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with id: " + request.getBatchId()));

        Intern intern = new Intern();
        intern.setName(request.getName());
        intern.setEmail(request.getEmail());
        intern.setMobile(request.getMobile());
        intern.setIdCardType(request.getIdCardType());
        intern.setJoiningDate(request.getJoiningDate());
        intern.setBatch(batch);

        // Generate ID
        String prefix = request.getIdCardType().equalsIgnoreCase("PREMIUM") ? "EMP" : "TDA";
        String datePart = request.getJoiningDate().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        
        long count = internRepository.countByJoiningDate(request.getJoiningDate()) + 1;
        String sequence = String.format("%03d", count);
        
        intern.setInternId(prefix + datePart + "-" + sequence);

        Intern savedIntern = internRepository.save(intern);
        return mapToResponse(savedIntern);
    }

    public InternResponse updateIntern(Long id, InternRequest request) {
        Intern intern = internRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intern not found with id: " + id));

        Batch batch = batchRepository.findById(request.getBatchId())
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with id: " + request.getBatchId()));

        intern.setName(request.getName());
        intern.setEmail(request.getEmail());
        intern.setMobile(request.getMobile());
        // Note: internId is not updated as per rules
        // Note: IdCardType and Joining Date update might affect ID generation, keeping simple update
        intern.setIdCardType(request.getIdCardType());
        intern.setJoiningDate(request.getJoiningDate());
        intern.setBatch(batch);

        Intern updatedIntern = internRepository.save(intern);
        return mapToResponse(updatedIntern);
    }

    public void deleteIntern(Long id) {
        Intern intern = internRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intern not found with id: " + id));
        internRepository.delete(intern);
    }

    public InternResponse getInternById(Long id) {
        Intern intern = internRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intern not found with id: " + id));
        return mapToResponse(intern);
    }

    public List<InternResponse> getAllInterns() {
        return internRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private InternResponse mapToResponse(Intern intern) {
        InternResponse response = new InternResponse();
        response.setId(intern.getId());
        response.setInternId(intern.getInternId());
        response.setName(intern.getName());
        response.setEmail(intern.getEmail());
        response.setMobile(intern.getMobile());
        response.setIdCardType(intern.getIdCardType());
        response.setJoiningDate(intern.getJoiningDate());
        response.setBatchId(intern.getBatch().getId());
        return response;
    }
}
