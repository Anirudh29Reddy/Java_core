package com.anirudh.training;

public class Iphone {
	
	String iphoneModel;
	String ramMemory;
	
	public void setIphoneModelNo(String iphoneModel) {
		this.iphoneModel = iphoneModel;
	}
	
	public void setRamMemoryUsage(String ramMemory) {
		this.ramMemory = ramMemory;
	}
	
	public String getIphoneModelDetails() {
		return iphoneModel;
	}
	
	public String getRamMemory() {
		return ramMemory;
	}
}
