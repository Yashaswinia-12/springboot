package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.beans.Transient;

@Entity
@Data
public class Laptops {
    @Id
    int id;
    int price;
    int ram;

}
