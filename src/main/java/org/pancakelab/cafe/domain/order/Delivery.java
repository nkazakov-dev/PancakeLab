package org.pancakelab.cafe.domain.order;

import org.pancakelab.cafe.domain.user.User;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.StringJoiner;

public class Delivery implements Serializable {

    private Long id;
    private Order order;
    private User courier;
    private LocalDateTime createdTimestamp;
    private LocalDateTime updatedTimestamp;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public User getCourier() {
        return courier;
    }

    public void setCourier(User courier) {
        this.courier = courier;
    }

    public LocalDateTime getCreatedTimestamp() {
        return createdTimestamp;
    }

    public void setCreatedTimestamp(LocalDateTime createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }

    public LocalDateTime getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public void setUpdatedTimestamp(LocalDateTime updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Delivery delivery = (Delivery) o;
        return Objects.equals(id, delivery.id) && Objects.equals(order, delivery.order) && Objects.equals(courier, delivery.courier) && Objects.equals(createdTimestamp, delivery.createdTimestamp) && Objects.equals(updatedTimestamp, delivery.updatedTimestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, order, courier, createdTimestamp, updatedTimestamp);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Delivery.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("order=" + order)
                .add("courier=" + courier)
                .add("createdTimestamp=" + createdTimestamp)
                .add("updatedTimestamp=" + updatedTimestamp)
                .toString();
    }
}
