package com.bus_ticket_pro.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "routes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "from_province_id")
    private Province fromProvince;

    @ManyToOne
    @JoinColumn(name = "to_province_id")
    private Province toProvince;

    private Double distance;
}