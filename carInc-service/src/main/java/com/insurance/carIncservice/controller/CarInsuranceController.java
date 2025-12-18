package com.insurance.carIncservice.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.insurance.carIncservice.dto.CarInsuranceRequestDTO;
import com.insurance.carIncservice.fegin.AIServiceClient;
	
@RestController
@RequestMapping("/api/car")
public class CarInsuranceController {

	private final AIServiceClient aiServiceClient;
	private final ObjectMapper objectMapper;

	public CarInsuranceController(AIServiceClient aiServiceClient, ObjectMapper objectMapper) {
		super();
		this.aiServiceClient = aiServiceClient;
		this.objectMapper = objectMapper;
	}

	@PostMapping("/get-recommendation")
	public ResponseEntity<Map<String, Object>> getHealthRecommendation(@RequestBody CarInsuranceRequestDTO requestDTO) {
		try {
			System.out.println("reached health controller");
			HashMap<String, Object> userInputMap = (HashMap<String, Object>) objectMapper.convertValue(requestDTO,
					Map.class);

			HashMap<String, Object> aiResponse = (HashMap<String, Object>) aiServiceClient
					.getRecommendation(userInputMap);

			return ResponseEntity.ok(aiResponse);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
		}
	}
}
