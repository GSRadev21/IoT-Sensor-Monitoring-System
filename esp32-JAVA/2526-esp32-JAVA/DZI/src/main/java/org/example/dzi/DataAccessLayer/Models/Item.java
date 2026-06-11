package org.example.dzi.DataAccessLayer.Models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "LUM")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "TimeStamp", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "Tuminocity", nullable = false)
    private Float luminosity;

    @Column(name = "LedStatus", nullable = false)
    private Integer ledStatus;

    @PrePersist
    @PreUpdate
    void ensureDefaults() {
        if (luminosity == null) luminosity = 0f;
        if (ledStatus == null) ledStatus = 0;
    }

    public Long getId() { return id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Float getLuminosity() { return luminosity; }
    public void setLuminosity(Float luminosity) { this.luminosity = luminosity; }
    public Integer getLedStatus() { return ledStatus; }
    public void setLedStatus(Integer ledStatus) { this.ledStatus = ledStatus; }
}
