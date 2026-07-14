package org.pancakelab.cafe.domain.order;

import org.pancakelab.cafe.domain.user.User;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public class Order implements Serializable {
    private Long id;
    private Address address;
    private User user;
    private List<Detail> details;
    private Status status;
    private LocalDateTime createdTimestamp;
    private LocalDateTime updatedTimestamp;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Detail> getDetails() {
        if(Objects.isNull(details)){
            details = new ArrayList<>();
        }
        return details;
    }

    public void setDetails(List<Detail> details) {
        this.details = details;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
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

    public static class Detail implements Serializable{
        private Pancake pancake;
        private Integer quantity;

        public Pancake getPancake() {
            return pancake;
        }

        public void setPancake(Pancake pancake) {
            this.pancake = pancake;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Detail detail = (Detail) o;
            return Objects.equals(pancake, detail.pancake) && Objects.equals(quantity, detail.quantity);
        }

        @Override
        public int hashCode() {
            return Objects.hash(pancake, quantity);
        }

        @Override
        public String toString() {
            return new StringJoiner(", ", Detail.class.getSimpleName() + "[", "]")
                    .add("pancake=" + pancake)
                    .add("quantity=" + quantity)
                    .toString();
        }
    }

    public enum Status {
        DRAFT,
        CONFIRMED,
        COOKING,
        READY,
        DELIVERING,
        COMPLETED
    }
}
