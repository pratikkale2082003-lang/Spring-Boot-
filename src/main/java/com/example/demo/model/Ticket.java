package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;
    @Column(length = 2000)
    private String description;

    private String status;
    private LocalDateTime createdAt;

    // Relation to staff
    @ManyToOne
    @JoinColumn(name="staff_id") // staff assigned to this ticket
    private UserModel assignedTo;
    
    
    @ManyToOne
    @JoinColumn(name="customer_id")
    private UserModel customer;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TicketRemarkModel> remarks = new ArrayList<>();

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public UserModel getCustomer() { return customer; }
    public void setCustomer(UserModel customer) { this.customer = customer; }

    public List<TicketRemarkModel> getRemarks() { return remarks; }
    public void setRemarks(List<TicketRemarkModel> remarks) { this.remarks = remarks; }
	public UserModel getAssignedTo() {
		return assignedTo;
	}
	public void setAssignedTo(UserModel assignedTo) {
		this.assignedTo = assignedTo;
	}
    
    
}
