package com.digitalgoldvault.Entity;


import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Integer paymentId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
    @Column(name = "amount", precision = 18, scale = 2, nullable = false)
    private BigDecimal amount;
    @Column(name = "payment_method",
            columnDefinition = "ENUM('Credit Card','Debit Card','Google Pay'," +
                    "'Amazon Pay','PhonePe','Paytm','Bank Transfer')")
    private String paymentMethod;
    @Column(name = "transaction_type",
            columnDefinition = "ENUM('Credited to wallet','Debited from wallet')")
    private String transactionType;
    @Column(name = "payment_status",
            columnDefinition = "ENUM('Success','Failed')")
    private String paymentStatus;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
