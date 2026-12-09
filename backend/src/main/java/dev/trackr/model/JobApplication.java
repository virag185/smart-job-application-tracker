package dev.trackr.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="applications", indexes={@Index(name="idx_app_user_status",columnList="user_id,status"),@Index(name="idx_app_user_date",columnList="user_id,applied_at")})
public class JobApplication {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id",nullable=false) private User user;
    @Column(nullable=false,length=140) private String company;
    @Column(nullable=false,length=180) private String position;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private ApplicationStatus status=ApplicationStatus.APPLIED;
    @Column(name="applied_at",nullable=false) private LocalDate appliedAt=LocalDate.now();
    private LocalDateTime interviewAt;
    @Column(length=2000) private String jobUrl;
    @Column(length=3000) private String notes;
    @Column(length=40) private String location;
    protected JobApplication() {}
    public JobApplication(User user,String company,String position,ApplicationStatus status,LocalDate appliedAt,LocalDateTime interviewAt,String jobUrl,String notes,String location){this.user=user;this.company=company;this.position=position;this.status=status==null?ApplicationStatus.APPLIED:status;this.appliedAt=appliedAt==null?LocalDate.now():appliedAt;this.interviewAt=interviewAt;this.jobUrl=jobUrl;this.notes=notes;this.location=location;}
    public void update(String company,String position,ApplicationStatus status,LocalDate appliedAt,LocalDateTime interviewAt,String jobUrl,String notes,String location){this.company=company;this.position=position;this.status=status;this.appliedAt=appliedAt;this.interviewAt=interviewAt;this.jobUrl=jobUrl;this.notes=notes;this.location=location;}
    public Long getId(){return id;} public Long getOwnerId(){return user.getId();} public String getCompany(){return company;} public String getPosition(){return position;} public ApplicationStatus getStatus(){return status;} public LocalDate getAppliedAt(){return appliedAt;} public LocalDateTime getInterviewAt(){return interviewAt;} public String getJobUrl(){return jobUrl;} public String getNotes(){return notes;} public String getLocation(){return location;}
}
