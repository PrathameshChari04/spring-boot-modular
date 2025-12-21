package com.example.erp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "service_master")
public class ServiceMaster extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "service_code", length = 30, nullable = false, unique = true)
    private String serviceCode;

    @Column(name = "service_name", length = 100, nullable = false)
    private String serviceName;

    @Column(name = "service_description", length = 250)
    private String serviceDescription;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_service_id")
    private ServiceMaster parentService;

	public ServiceMaster() {
		super();
	}
	
	public ServiceMaster(Long id, String serviceCode, String serviceName, String serviceDescription,
			ServiceMaster parentService) {
		super();
		this.id = id;
		this.serviceCode = serviceCode;
		this.serviceName = serviceName;
		this.serviceDescription = serviceDescription;
		this.parentService = parentService;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServiceDescription() {
		return serviceDescription;
	}

	public void setServiceDescription(String serviceDescription) {
		this.serviceDescription = serviceDescription;
	}

	public ServiceMaster getParentService() {
		return parentService;
	}

	public void setParentService(ServiceMaster parentService) {
		this.parentService = parentService;
	}
    
	
    

}

