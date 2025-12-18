package com.insurance.carIncservice.dto;

public class CarInsuranceRequestDTO {

	private CarAdditionalDetailsDTO additionalDetails;
	private CarDetailsDTO carDeatils;
	private CarLocationDetailsDTO carLocationDeatils;

	public CarAdditionalDetailsDTO getAdditionalDetails() {
		return additionalDetails;
	}

	public void setAdditionalDetails(CarAdditionalDetailsDTO additionalDetails) {
		this.additionalDetails = additionalDetails;
	}

	public CarDetailsDTO getCarDeatils() {
		return carDeatils;
	}

	public void setCarDeatils(CarDetailsDTO carDeatils) {
		this.carDeatils = carDeatils;
	}

	public CarLocationDetailsDTO getCarLocationDeatils() {
		return carLocationDeatils;
	}

	public void setCarLocationDeatils(CarLocationDetailsDTO carLocationDeatils) {
		this.carLocationDeatils = carLocationDeatils;
	}

}
