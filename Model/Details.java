package com.example.proj1.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "details")
public class Details {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String workName;
    private String userName;
    private String workerName;
    private String userEmail;
    private String workerEmail;
    private String userPhone;
    private String workerPhone;

    private String workStatus = "Assigned";  // Assigned, InProgress, Completed
    private String moneyStatus = "Pending";  // Paid, Pending

    private boolean isAcceptedByUser = true;
    private boolean isAcceptedByWorker = false;
    private boolean isCompleted = false;
    private boolean isCancelled = false;

    private Integer rating;
    private String review;
    private boolean workerReached=false;
    private LocalDateTime dateTime = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "worker_id")
    private Worker worker;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    private String otp;
    private boolean otpVerified;

    public String getOtp(){ return this.otp;}
    public void setOtp(String otp){this.otp=otp;}

    public boolean getOtpVerified(){return this.otpVerified;}
    public void setOtpVerified(boolean otpVerified){this.otpVerified=otpVerified;}

     public boolean getWorkerReached(){return this.workerReached;}
    public void setWorkerReached(boolean wr){this.workerReached=wr;}
    

    public Long getId() { return this.id; }
    public void setId(Long id) { this.id = id; }

    public String getWorkName() { return this.workName; }
    public void setWorkName(String workName) { this.workName = workName; }

    public String getUserName() { return this.userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getWorkerName() { return this.workerName; }
    public void setWorkerName(String workerName) { this.workerName = workerName; }

    public String getUserEmail() { return this.userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getWorkerEmail() { return this.workerEmail; }
    public void setWorkerEmail(String workerEmail) { this.workerEmail = workerEmail; }

    public String getUserPhone() { return this.userPhone; }
    public void setUserPhone(String userPhone) { this.userPhone = userPhone; }

    public String getWorkerPhone() { return this.workerPhone; }
    public void setWorkerPhone(String workerPhone) { this.workerPhone = workerPhone; }

    public String getWorkStatus() { return this.workStatus; }
    public void setWorkStatus(String workStatus) { this.workStatus = workStatus; }

    public String getMoneyStatus() { return this.moneyStatus; }
    public void setMoneyStatus(String moneyStatus) { this.moneyStatus = moneyStatus; }

    public boolean isAcceptedByUser() { return this.isAcceptedByUser; }
    public void setAcceptedByUser(boolean acceptedByUser) { isAcceptedByUser = acceptedByUser; }

    public boolean isAcceptedByWorker() { return this.isAcceptedByWorker; }
    public void setAcceptedByWorker(boolean acceptedByWorker) { isAcceptedByWorker = acceptedByWorker; }

    public boolean isCompleted() { return this.isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }

    public boolean isCancelled() { return this.isCancelled; }
    public void setCancelled(boolean cancelled) { isCancelled = cancelled; }

    public Integer getRating() { return this.rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getReview() { return this.review; }
    public void setReview(String review) { this.review = review; }

    public LocalDateTime getDateTime() { return this.dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public User getUser() { return this.user; }
    public void setUser(User user) { this.user = user; }

    public Worker getWorker() { return this.worker; }
    public void setWorker(Worker worker) { this.worker = worker; }

    public Account getAccount() { return this.account; }
    public void setAccount(Account account) { this.account = account; }
}
