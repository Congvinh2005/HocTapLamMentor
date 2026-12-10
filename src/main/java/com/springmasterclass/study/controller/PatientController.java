package com.springmasterclass.study.controller;


import com.springmasterclass.study.common.ApiResponse;
import com.springmasterclass.study.common.BassController;
import com.springmasterclass.study.dto.record.PatientResponseDTO;
import com.springmasterclass.study.dto.response.UserResponse;
import com.springmasterclass.study.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor

public class PatientController extends BassController {
    PatientService patientService;

    @GetMapping("/n-plus-one")
    public ApiResponse<List<PatientResponseDTO>> showListUsers() {
        return createSuccessResponse(patientService.getPatientsWithNPlusOne());
    }

}
