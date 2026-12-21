package com.logimind.backend.ai;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name="shipment_exceptions")
public class ExceptionCase {
 @Id @GeneratedValue(strategy=GenerationType.AUTO) public Long id;
 @Version public Long version;
 public Long shipmentId;
 @Column(length=2000,nullable=false) public String issue;
 @Column(length=40) public String category;
 @Column(length=20) public String priority;
 @Column(length=2000) public String recommendation;
 @Column(length=20) public String decision="PENDING";
 public Instant createdAt=Instant.now();
 public Instant decidedAt;
 public String decidedBy;
}
