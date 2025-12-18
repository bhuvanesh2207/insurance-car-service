package com.insurance.carIncservice.dto;

public class CarLocationDetailsDTO {
	private String city;
	private String state;
	private String pincode;
	private Boolean floodProneArea;
	private Boolean theftProneArea;
	private Boolean highTheftNeighborhood; // Optional, refines risk
	private String parkingType;

	public Boolean getHighTheftNeighborhood() {
		return highTheftNeighborhood;
	}

	public void setHighTheftNeighborhood(Boolean highTheftNeighborhood) {
		this.highTheftNeighborhood = highTheftNeighborhood;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public Boolean getFloodProneArea() {
		return floodProneArea;
	}

	public void setFloodProneArea(Boolean floodProneArea) {
		this.floodProneArea = floodProneArea;
	}

	public Boolean getTheftProneArea() {
		return theftProneArea;
	}

	public void setTheftProneArea(Boolean theftProneArea) {
		this.theftProneArea = theftProneArea;
	}

	public String getParkingType() {
		return parkingType;
	}

	public void setParkingType(String parkingType) {
		this.parkingType = parkingType;
	}

}
