package com.examly.springapp.model;

import jakarta.persistence.*;


@Entity
public class JobApplication {
    @Id
    private int applicationId;
    private String coverLetter;
    private String resumeUrl;
    private String status;
    public JobApplication() {
    }
    public JobApplication(int applicationId, String coverLetter, String resumeUrl, String status) {
        this.applicationId = applicationId;
        this.coverLetter = coverLetter;
        this.resumeUrl = resumeUrl;
        this.status = status;
    }
    public int getApplicationId() {
        return applicationId;
    }
    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }
    public String getCoverLetter() {
        return coverLetter;
    }
    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
    public String getResumeUrl() {
        return resumeUrl;
    }
    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    


}
