package com.test.kata_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wish_list")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WishListItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer userId;

    private Integer productId;
}
