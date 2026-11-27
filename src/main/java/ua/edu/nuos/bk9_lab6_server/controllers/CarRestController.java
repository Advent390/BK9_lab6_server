package ua.edu.nuos.bk9_lab6_server.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ua.edu.nuos.bk9_lab6_server.dto.CarDto;
import ua.edu.nuos.bk9_lab6_server.exception.CarNotFoundException;
import ua.edu.nuos.bk9_lab6_server.service.CarService;

import java.net.URI;
import java.util.List;

/**
 * REST API для таблиці car.
 *
 * GET    /api/cars            - список авто (необов'язковий фільтр ?brand=BMW)
 * GET    /api/cars/{id}       - одне авто
 * POST   /api/cars            - створити авто
 * PUT    /api/cars/{id}       - оновити авто
 * DELETE /api/cars/{id}       - видалити авто
 */
@RestController
@RequestMapping("/api/cars")
@AllArgsConstructor
public class CarRestController {

    private final CarService carService;

    // READ (all)
    @GetMapping
    public List<CarDto> getAll(@RequestParam(required = false) String brand) {
        List<CarDto> cars = carService.getCars();
        if (brand == null || brand.isBlank()) {
            return cars;
        }
        String q = brand.trim().toLowerCase();
        return cars.stream()
                .filter(c -> c.getBrand() != null && c.getBrand().toLowerCase().contains(q))
                .toList();
    }

    // READ (one)
    @GetMapping("/{id}")
    public CarDto getById(@PathVariable Integer id) {
        CarDto car = carService.findById(id);
        if (car == null) {
            throw new CarNotFoundException(id);
        }
        return car;
    }

    // CREATE -> 201 Created + заголовок Location
    @PostMapping
    public ResponseEntity<CarDto> create(@Valid @RequestBody CarDto carDto) {
        carDto.setId(null); // id генерує БД
        CarDto created = carService.saveCar(carDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    // UPDATE
    @PutMapping("/{id}")
    public CarDto update(@PathVariable Integer id, @Valid @RequestBody CarDto carDto) {
        if (!carService.existsById(id)) {
            throw new CarNotFoundException(id);
        }
        carDto.setId(id); // id беремо з адреси
        return carService.saveCar(carDto);
    }

    // DELETE -> 204 No Content
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        if (!carService.existsById(id)) {
            throw new CarNotFoundException(id);
        }
        carService.deleteById(id);
    }
}
