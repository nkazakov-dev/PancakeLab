package org.pancakelab.cafe.domain.order;

import java.io.Serializable;
import java.util.Objects;
import java.util.StringJoiner;

public class Address implements Serializable {
    private Long id;
    private String name;
    private Integer building;
    private Integer room;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getBuilding() {
        return building;
    }

    public void setBuilding(Integer building) {
        this.building = building;
    }

    public Integer getRoom() {
        return room;
    }

    public void setRoom(Integer room) {
        this.room = room;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(id, address.id) && Objects.equals(name, address.name) && Objects.equals(building, address.building) && Objects.equals(room, address.room);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, building, room);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Address.class.getSimpleName() + "[", "]")
                .add("id=" + id)
                .add("name='" + name + "'")
                .add("building=" + building)
                .add("room=" + room)
                .toString();
    }
}
