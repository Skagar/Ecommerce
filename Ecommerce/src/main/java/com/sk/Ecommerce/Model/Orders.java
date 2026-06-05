package com.sk.Ecommerce.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.NaturalId;

import java.util.Date;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @ManyToOne
    @JsonBackReference
    private  User user;

    private long id;

    private double totalAmount;

    private  String status;

    private Date orderdate;

    @OneToMany(mappedBy = "order",cascade = CascadeType.ALL)
    private List<Orderitem>orderitems;
}
