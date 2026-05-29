package com.example.demo.service.impl;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.dto.request.requestDto;
import com.example.demo.model.dto.response.responseDto;
import com.example.demo.model.entity.patient;
import com.example.demo.repository.patientRepository;
import com.example.demo.service.patientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class patientServiceImpl implements patientService {

    private final patientRepository patientRepository;

    @Override
    public responseDto<patient> create(requestDto request) {
        patient entity = patient.builder()
                .fullName(request.getFullName())
                .disease(request.getDisease())
                .treatmentFee(request.getTreatmentFee())
                .status(request.getStatus())
                .isDeleted(false)
                .build();

        patient saved = patientRepository.save(entity);

        return responseDto.<patient>builder()
                .success(true)
                .message("Tạo bệnh nhân thành công")
                .data(saved)
                .errors(null)
                .httpStatus(HttpStatus.CREATED)
                .build();
    }

    @Override
    public responseDto<patient> update(Long id, requestDto request) {
        patient entity = findActiveOrThrow(id);

        entity.setFullName(request.getFullName());
        entity.setDisease(request.getDisease());
        entity.setTreatmentFee(request.getTreatmentFee());
        entity.setStatus(request.getStatus());

        patient updated = patientRepository.save(entity);

        return responseDto.<patient>builder()
                .success(true)
                .message("Cập nhật bệnh nhân thành công")
                .data(updated)
                .errors(null)
                .httpStatus(HttpStatus.OK)
                .build();
    }

    @Override
    public responseDto<patient> patch(Long id, requestDto request) {
        patient entity = findActiveOrThrow(id);

        if (request.getFullName() != null) {
            entity.setFullName(request.getFullName());
        }
        if (request.getDisease() != null) {
            entity.setDisease(request.getDisease());
        }
        if (request.getTreatmentFee() != null) {
            entity.setTreatmentFee(request.getTreatmentFee());
        }
        if (request.getStatus() != null) {
            entity.setStatus(request.getStatus());
        }

        patient updated = patientRepository.save(entity);

        return responseDto.<patient>builder()
                .success(true)
                .message("Cập nhật một phần bệnh nhân thành công")
                .data(updated)
                .errors(null)
                .httpStatus(HttpStatus.OK)
                .build();
    }

    @Override
    public responseDto<Void> delete(Long id) {
        patient entity = findActiveOrThrow(id);

        entity.setIsDeleted(true);
        patientRepository.save(entity);

        return responseDto.<Void>builder()
                .success(true)
                .message("Xoá bệnh nhân thành công")
                .data(null)
                .errors(null)
                .httpStatus(HttpStatus.OK)
                .build();
    }

    @Override
    public responseDto<List<patient>> getAll() {
        List<patient> list = patientRepository.findAll()
                .stream()
                .filter(p -> !Boolean.TRUE.equals(p.getIsDeleted()))
                .toList();

        return responseDto.<List<patient>>builder()
                .success(true)
                .message("Lấy danh sách bệnh nhân thành công")
                .data(list)
                .errors(null)
                .httpStatus(HttpStatus.OK)
                .build();
    }

    private patient findActiveOrThrow(Long id) {
        patient entity = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Không tìm thấy bệnh nhân với id = " + id));

        if (Boolean.TRUE.equals(entity.getIsDeleted())) {
            throw new ResourceNotFoundException("Không tìm thấy bệnh nhân với id = " + id);
        }

        return entity;
    }
}
