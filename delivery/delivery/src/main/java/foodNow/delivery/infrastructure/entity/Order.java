package foodNow.delivery.infrastructure.entity;

import foodNow.delivery.enuns.StatusOrder;
import foodNow.delivery.enuns.StatusPayment;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tb_order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
   private UUID id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
   private Restaurant restaurant;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
   private User user;
    @Enumerated(EnumType.STRING)
   private StatusOrder statusOrder;
    @Enumerated(EnumType.STRING)
   private StatusPayment statusPayment;
    @Column(precision = 10,scale = 2)
   private BigDecimal totalOrder;
   @CreationTimestamp
   private LocalDateTime createdAt;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
   private List<ProductOrder> listProducts = new ArrayList<>();

    public Order(){}

    public Order(UUID id, Restaurant restaurant, User user,
                 StatusOrder statusOrder, StatusPayment statusPayment,
                 BigDecimal totalOrder, LocalDateTime createdAt,
                 List<ProductOrder> listProducts) {
        this.id = id;
        this.restaurant = restaurant;
        this.user = user;
        this.statusOrder = statusOrder;
        this.statusPayment = statusPayment;
        this.totalOrder = totalOrder;
        this.createdAt = createdAt;
        this.listProducts = listProducts;
    }

    public void addProductOrder(ProductOrder order){
        listProducts.add(order);
        order.setOrder(this);
    }
    public void removeProductOrder(ProductOrder order){
        listProducts.remove(order);
        order.setOrder(null);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public StatusOrder getStatusOrder() {
        return statusOrder;
    }

    public void setStatusOrder(StatusOrder statusOrder) {
        this.statusOrder = statusOrder;
    }

    public StatusPayment getStatusPayment() {
        return statusPayment;
    }

    public void setStatusPayment(StatusPayment statusPayment) {
        this.statusPayment = statusPayment;
    }

    public BigDecimal getTotalOrder() {
        return totalOrder;
    }

    public void setTotalOrder(BigDecimal totalOrder) {
        this.totalOrder = totalOrder;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<ProductOrder> getListProducts() {
        return listProducts;
    }

    public void setListProducts(List<ProductOrder> listProducts) {
        this.listProducts = listProducts;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
