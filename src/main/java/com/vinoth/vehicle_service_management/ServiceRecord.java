package com.vinoth.vehicle_service_management;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class ServiceRecord {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rid;

	private LocalDate serviceDate;

	private String serviceStatus;

	@ManyToOne
	@JoinColumn(name = "cid")
	private Customer customer;

	@ManyToOne
	@JoinColumn(name = "vid")
	private Vehicle vehicle;

	@ManyToOne
	@JoinColumn(name = "mid")
	private Mechanic mechanic;

	@ManyToOne
	@JoinColumn(name = "sid")
	private ServiceDetails serviceDetails;

	public int getRid() {
		return rid;
	}

	public void setRid(int rid) {
		this.rid = rid;
	}

	public LocalDate getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(LocalDate serviceDate) {
		this.serviceDate = serviceDate;
	}

	public String getServiceStatus() {
		return serviceStatus;
	}

	public void setServiceStatus(String serviceStatus) {
		this.serviceStatus = serviceStatus;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public Mechanic getMechanic() {
		return mechanic;
	}

	public void setMechanic(Mechanic mechanic) {
		this.mechanic = mechanic;
	}

	public ServiceDetails getServiceDetails() {
		return serviceDetails;
	}

	public void setServiceDetails(ServiceDetails serviceDetails) {
		this.serviceDetails = serviceDetails;
	}
}