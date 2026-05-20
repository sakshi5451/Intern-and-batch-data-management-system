package com.example.internmanagement.service;

import com.example.internmanagement.dto.BatchRequest;
import com.example.internmanagement.dto.BatchResponse;
import com.example.internmanagement.entity.Batch;
import com.example.internmanagement.repository.BatchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BatchServiceTest {

    private BatchService batchService;

    @Mock
    private BatchRepository batchRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        batchService = new BatchService(batchRepository);
    }

    @Test
    void createBatch_Success() {
        // Arrange
        BatchRequest request = new BatchRequest();
        request.setStartDate(LocalDate.of(2024, 1, 1));

        Batch batch = new Batch();
        batch.setId(1L);
        batch.setStartDate(request.getStartDate());
        batch.setEndDate(request.getStartDate().plusMonths(6));

        when(batchRepository.save(any(Batch.class))).thenReturn(batch);

        // Act
        BatchResponse response = batchService.createBatch(request);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(LocalDate.of(2024, 1, 1), response.getStartDate());
        assertEquals(LocalDate.of(2024, 7, 1), response.getEndDate());
        verify(batchRepository, times(1)).save(any(Batch.class));
    }
}
