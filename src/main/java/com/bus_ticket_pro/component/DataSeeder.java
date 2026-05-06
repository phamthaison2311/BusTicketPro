package com.bus_ticket_pro.component;

import com.bus_ticket_pro.model.entity.Province;
import com.bus_ticket_pro.model.entity.Route;
import com.bus_ticket_pro.repository.ProvinceRepository;
import com.bus_ticket_pro.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final ProvinceRepository provinceRepo;
    private final RouteRepository routeRepo;

    @Bean
    public CommandLineRunner seedData() {
        return args -> {

            if (provinceRepo.count() > 0) return;

            Province hanoi = provinceRepo.save(new Province(null, "Hà Nội"));
            Province hcm = provinceRepo.save(new Province(null, "TP.HCM"));
            Province danang = provinceRepo.save(new Province(null, "Đà Nẵng"));

            routeRepo.save(Route.builder()
                    .fromProvince(hanoi)
                    .toProvince(hcm)
                    .distance(1700.0)
                    .build());

            routeRepo.save(Route.builder()
                    .fromProvince(hanoi)
                    .toProvince(danang)
                    .distance(800.0)
                    .build());
        };
    }
}
