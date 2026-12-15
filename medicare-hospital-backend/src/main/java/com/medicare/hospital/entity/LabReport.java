
package com.medicare.hospital.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "_lab_reports")
public class LabReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lab_report_id")
    private Long labReportId;

    @NotNull
    @Column(name = "lab_order_id", nullable = false)
    private Long labOrderId;

    @NotBlank
    @Column(name = "result_text", nullable = false, columnDefinition = "TEXT")
    private String resultText;

    @Size(max = 500)
    @Column(name = "report_file_url", length = 500)
    private String reportFileUrl;

    @Column(name = "reported_at", updatable = false)
    private LocalDateTime reportedAt;

    @PrePersist
    protected void onCreate() {
        if (reportedAt == null) {
            reportedAt = LocalDateTime.now();
        }
    }

    public Long getLabReportId() {
        return labReportId;
    }

    public void setLabReportId(Long labReportId) {
        this.labReportId = labReportId;
    }

    public Long getLabOrderId() {
        return labOrderId;
    }

    public void setLabOrderId(Long labOrderId) {
        this.labOrderId = labOrderId;
    }

    public String getResultText() {
        return resultText;
    }

    public void setResultText(String resultText) {
        this.resultText = resultText;
    }

    public String getReportFileUrl() {
        return reportFileUrl;
    }

    public void setReportFileUrl(String reportFileUrl) {
        this.reportFileUrl = reportFileUrl;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(LocalDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }
}
