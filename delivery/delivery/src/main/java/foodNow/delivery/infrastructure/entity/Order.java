package foodNow.delivery.infrastructure.entity;

import foodNow.delivery.enuns.StatusOrder;
import foodNow.delivery.enuns.StatusPayment;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tb_order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
   private UUID id;
    @OneToOne
    @JoinColumn(name = "restaurant_id")
   private Restaurant restaurant;
    @ManyToOne
    @JoinColumn(name = "user_id")
   private User user;
    @Enumerated(EnumType.STRING)
   private StatusOrder statusOrder;
    @Enumerated(EnumType.STRING)
   private StatusPayment statusPayment;
   private BigDecimal totalOrder;
   @CreationTimestamp
   private LocalDateTime dataCreate;
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
   private List<ProductOrder> listProducts;

    public Order(){}

    public Order(UUID id, Restaurant restaurant, User user,
                 StatusOrder statusOrder, StatusPayment statusPayment,
                 BigDecimal totalOrder, LocalDateTime dataCreate,
                 List<ProductOrder> listProducts) {
        this.id = id;
        this.restaurant = restaurant;
        this.user = user;
        this.statusOrder = statusOrder;
        this.statusPayment = statusPayment;
        this.totalOrder = totalOrder;
        this.dataCreate = dataCreate;
        this.listProducts = listProducts;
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

    public LocalDateTime getDataCreate() {
        return dataCreate;
    }

    public void setDataCreate(LocalDateTime dataCreate) {
        this.dataCreate = dataCreate;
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
        return Objects.equals(id, order.id) && Objects.equals(restaurant, order.restaurant)
                && Objects.equals(user, order.user) && statusOrder == order.statusOrder &&
                statusPayment == order.statusPayment && Objects.equals(totalOrder, order.totalOrder)
                && Objects.equals(dataCreate, order.dataCreate) && Objects.equals(listProducts, order.listProducts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, restaurant, user, statusOrder, statusPayment, totalOrder, dataCreate, listProducts);
    }
}
