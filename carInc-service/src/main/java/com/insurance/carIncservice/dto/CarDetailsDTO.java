package com.insurance.carIncservice.dto;

public class CarDetailsDTO {
	private String make; // Maruti, Hyundai, etc.
	private String model; // Swift, Creta, etc.
	private String variant; // VXi, ZXi, etc.
	private Integer yearOfManufacture;
	private String fuelType; // Petrol / Diesel / Electric / CNG / Hybrid
	private Integer engineCC; // Engine displacement
	private Double motorPowerKW; // Optional, useful for sports / high-power vehicles
	private String vehicleType; // Hatchback / Sedan / SUV / Luxury
	private String registrationNumber; // Optional
	private Boolean isNewVehicle; // True if less than 1 year old
	private Boolean commercialUse; // Personal / Commercial
	private String chassisNumber; // Optional, for AI checks
	private String engineNumber;

	public Double getMotorPowerKW() {
		return motorPowerKW;
	}

	public void setMotorPowerKW(Double motorPowerKW) {
		this.motorPowerKW = motorPowerKW;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public Boolean getIsNewVehicle() {
		return isNewVehicle;
	}

	public void setIsNewVehicle(Boolean isNewVehicle) {
		this.isNewVehicle = isNewVehicle;
	}

	public String getChassisNumber() {
		return chassisNumber;
	}

	public void setChassisNumber(String chassisNumber) {
		this.chassisNumber = chassisNumber;
	}

	public String getEngineNumber() {
		return engineNumber;
	}

	public void setEngineNumber(String engineNumber) {
		this.engineNumber = engineNumber;
	}

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getVariant() {
		return variant;
	}

	public void setVariant(String variant) {
		this.variant = variant;
	}

	public Integer getYearOfManufacture() {
		return yearOfManufacture;
	}

	public void setYearOfManufacture(Integer yearOfManufacture) {
		this.yearOfManufacture = yearOfManufacture;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	public Integer getEngineCC() {
		return engineCC;
	}

	public void setEngineCC(Integer engineCC) {
		this.engineCC = engineCC;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public Boolean getCommercialUse() {
		return commercialUse;
	}

	public void setCommercialUse(Boolean commercialUse) {
		this.commercialUse = commercialUse;
	}

}
