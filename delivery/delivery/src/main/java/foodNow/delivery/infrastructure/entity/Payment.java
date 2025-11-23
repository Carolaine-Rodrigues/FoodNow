package foodNow.delivery.infrastructure.entity;

import foodNow.delivery.enuns.StatusPayment;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tb_payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Enumerated(EnumType.STRING)
    private StatusPayment paymentStatus;
    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;
    private String paymentMethod;
    private String transactionId;
    private LocalDateTime dataPayment;


    public Payment(){}
    public Payment(UUID id, StatusPayment paymentStatus, Order order,
                   String paymentMethod, String transactionId,
                   LocalDateTime dataPayment) {
        this.id = id;
        this.paymentStatus = paymentStatus;
        this.order = order;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
        this.dataPayment = dataPayment;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public StatusPayment getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(StatusPayment paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public LocalDateTime getDataPayment() {
        return dataPayment;
    }

    public void setDataPayment(LocalDateTime dataPayment) {
        this.dataPayment = dataPayment;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return Objects.equals(id, payment.id) && paymentStatus == payment.paymentStatus && Objects.equals(order, payment.order) && Objects.equals(paymentMethod, payment.paymentMethod) && Objects.equals(transactionId, payment.transactionId) && Objects.equals(dataPayment, payment.dataPayment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, paymentStatus, order, paymentMethod, transactionId, dataPayment);
    }
}
