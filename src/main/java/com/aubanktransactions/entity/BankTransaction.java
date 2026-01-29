package com.aubanktransactions.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "bank_transactions",
    indexes = {
        @Index(name = "idx_event_time_id", columnList = "event_time,id")
    }
)
public class BankTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_time", nullable = false)
    private Timestamp time;

    @Column(name = "area_name")
    private String areaName;

    @Column(name = "device_name")
    private String deviceName;

    @Column(name = "event_point")
    private String eventPoint;

    @Column(name = "event_description")
    private String eventDescription;

    @Column(name = "event_level")
    private String eventLevel;

    @Column(name = "employee_id")
    private String employeeId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "card_number")
    private String cardNumber;

    @Column(name = "department_name")
    private String departmentName;

    @Column(name = "reader_name")
    private String readerName;

    @Column(name = "verification_mode")
    private String verificationMode;
    

	public BankTransaction(Long id, Timestamp time, String areaName, String deviceName, String eventPoint,
			String eventDescription, String eventLevel, String employeeId, String firstName, String lastName,
			String cardNumber, String departmentName, String readerName, String verificationMode) {
		super();
		this.id = id;
		this.time = time;
		this.areaName = areaName;
		this.deviceName = deviceName;
		this.eventPoint = eventPoint;
		this.eventDescription = eventDescription;
		this.eventLevel = eventLevel;
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.cardNumber = cardNumber;
		this.departmentName = departmentName;
		this.readerName = readerName;
		this.verificationMode = verificationMode;
	}

	public BankTransaction() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Timestamp getTime() {
		return time;
	}

	public void setTime(Timestamp time) {
		this.time = time;
	}

	public String getAreaName() {
		return areaName;
	}

	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(String deviceName) {
		this.deviceName = deviceName;
	}

	public String getEventPoint() {
		return eventPoint;
	}

	public void setEventPoint(String eventPoint) {
		this.eventPoint = eventPoint;
	}

	public String getEventDescription() {
		return eventDescription;
	}

	public void setEventDescription(String eventDescription) {
		this.eventDescription = eventDescription;
	}

	public String getEventLevel() {
		return eventLevel;
	}

	public void setEventLevel(String eventLevel) {
		this.eventLevel = eventLevel;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getReaderName() {
		return readerName;
	}

	public void setReaderName(String readerName) {
		this.readerName = readerName;
	}

	public String getVerificationMode() {
		return verificationMode;
	}

	public void setVerificationMode(String verificationMode) {
		this.verificationMode = verificationMode;
	}

    // getters & setters
    
    
    
}

