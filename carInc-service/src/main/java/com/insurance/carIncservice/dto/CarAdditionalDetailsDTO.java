package com.insurance.carIncservice.dto;

public class CarAdditionalDetailsDTO {
	private String policyType; // Comprehensive / TP / OD
	private Integer policyTerm; // Default 1 year

	private Double preferredIDV; // Optional, AI can recommend
	private String idvPreference; // LOW / MEDIUM / HIGH
	private Double voluntaryDeductible; // Reduces premium

	private Boolean zeroDepCover;
	private Boolean engineProtect;
	private Boolean roadsideAssistance;
	private Boolean ncbProtection;
	private Boolean consumablesCover;
	private Boolean personalAccidentCover;
	private Boolean keyLockReplacement;
	private Boolean tyreRimProtection;
	private Boolean accessoriesCover;
	private Double accessoriesValue; // Total value of add-ons

	private Integer existingNCB; // e.g., 0%, 20%, 50%
	private String previousPolicyNumber; // Optional
	private String previousInsurer; // Optional
	private String policyExpiryDate; // Optional, yyyy-MM-dd

	private String usageFrequency; // LOW / MEDIUM / HIGH
	private Integer avgAnnualKm; // Optional, helps AI calculate risk
	private Boolean frequentHighwayUsage;

	
	private Integer annualBudget;
	private Integer estimatedPremium; // Optional
	private String priority; // LOW_PREMIUM / BALANCED / MAX_COVER

	public Integer getPolicyTerm() {
		return policyTerm;
	}

	public void setPolicyTerm(Integer policyTerm) {
		this.policyTerm = policyTerm;
	}

	public Double getPreferredIDV() {
		return preferredIDV;
	}

	public void setPreferredIDV(Double preferredIDV) {
		this.preferredIDV = preferredIDV;
	}

	public String getIdvPreference() {
		return idvPreference;
	}

	public void setIdvPreference(String idvPreference) {
		this.idvPreference = idvPreference;
	}

	public Double getVoluntaryDeductible() {
		return voluntaryDeductible;
	}

	public void setVoluntaryDeductible(Double voluntaryDeductible) {
		this.voluntaryDeductible = voluntaryDeductible;
	}

	public Boolean getKeyLockReplacement() {
		return keyLockReplacement;
	}

	public void setKeyLockReplacement(Boolean keyLockReplacement) {
		this.keyLockReplacement = keyLockReplacement;
	}

	public Boolean getTyreRimProtection() {
		return tyreRimProtection;
	}

	public void setTyreRimProtection(Boolean tyreRimProtection) {
		this.tyreRimProtection = tyreRimProtection;
	}

	public Boolean getAccessoriesCover() {
		return accessoriesCover;
	}

	public void setAccessoriesCover(Boolean accessoriesCover) {
		this.accessoriesCover = accessoriesCover;
	}

	public Double getAccessoriesValue() {
		return accessoriesValue;
	}

	public void setAccessoriesValue(Double accessoriesValue) {
		this.accessoriesValue = accessoriesValue;
	}

	public String getPreviousPolicyNumber() {
		return previousPolicyNumber;
	}

	public void setPreviousPolicyNumber(String previousPolicyNumber) {
		this.previousPolicyNumber = previousPolicyNumber;
	}

	public String getPreviousInsurer() {
		return previousInsurer;
	}

	public void setPreviousInsurer(String previousInsurer) {
		this.previousInsurer = previousInsurer;
	}

	public String getPolicyExpiryDate() {
		return policyExpiryDate;
	}

	public void setPolicyExpiryDate(String policyExpiryDate) {
		this.policyExpiryDate = policyExpiryDate;
	}

	public String getUsageFrequency() {
		return usageFrequency;
	}

	public void setUsageFrequency(String usageFrequency) {
		this.usageFrequency = usageFrequency;
	}

	public Integer getAvgAnnualKm() {
		return avgAnnualKm;
	}

	public void setAvgAnnualKm(Integer avgAnnualKm) {
		this.avgAnnualKm = avgAnnualKm;
	}

	public Boolean getFrequentHighwayUsage() {
		return frequentHighwayUsage;
	}

	public void setFrequentHighwayUsage(Boolean frequentHighwayUsage) {
		this.frequentHighwayUsage = frequentHighwayUsage;
	}

	public Integer getAnnualBudget() {
		return annualBudget;
	}

	public void setAnnualBudget(Integer annualBudget) {
		this.annualBudget = annualBudget;
	}

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public Boolean getZeroDepCover() {
		return zeroDepCover;
	}

	public void setZeroDepCover(Boolean zeroDepCover) {
		this.zeroDepCover = zeroDepCover;
	}

	public Boolean getEngineProtect() {
		return engineProtect;
	}

	public void setEngineProtect(Boolean engineProtect) {
		this.engineProtect = engineProtect;
	}

	public Boolean getRoadsideAssistance() {
		return roadsideAssistance;
	}

	public void setRoadsideAssistance(Boolean roadsideAssistance) {
		this.roadsideAssistance = roadsideAssistance;
	}

	public Boolean getNcbProtection() {
		return ncbProtection;
	}

	public void setNcbProtection(Boolean ncbProtection) {
		this.ncbProtection = ncbProtection;
	}

	public Boolean getConsumablesCover() {
		return consumablesCover;
	}

	public void setConsumablesCover(Boolean consumablesCover) {
		this.consumablesCover = consumablesCover;
	}

	public Boolean getPersonalAccidentCover() {
		return personalAccidentCover;
	}

	public void setPersonalAccidentCover(Boolean personalAccidentCover) {
		this.personalAccidentCover = personalAccidentCover;
	}

	public Integer getExistingNCB() {
		return existingNCB;
	}

	public void setExistingNCB(Integer existingNCB) {
		this.existingNCB = existingNCB;
	}

	public Integer getEstimatedPremium() {
		return estimatedPremium;
	}

	public void setEstimatedPremium(Integer estimatedPremium) {
		this.estimatedPremium = estimatedPremium;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

}
