package ua.edu.nuos.bk9_lab6_server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.edu.nuos.bk9_lab6_server.data.Car;

public interface CarRepository extends JpaRepository<Car, Integer> {
}
