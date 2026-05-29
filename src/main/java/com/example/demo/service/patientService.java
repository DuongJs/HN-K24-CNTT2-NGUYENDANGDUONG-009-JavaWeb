package com.example.demo.service;

import com.example.demo.model.dto.request.requestDto;
import com.example.demo.model.dto.response.responseDto;
import com.example.demo.model.entity.patient;

import java.util.List;

public interface patientService {
    responseDto<patient> create(requestDto request);

    responseDto<patient> update(Long id, requestDto request);

    responseDto<patient> patch(Long id, requestDto request);

    responseDto<Void> delete(Long id);

    responseDto<List<patient>> getAll();
}
