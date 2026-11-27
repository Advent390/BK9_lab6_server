package ua.edu.nuos.bk9_lab6_server.service;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.edu.nuos.bk9_lab6_server.converters.CarConvertor;
import ua.edu.nuos.bk9_lab6_server.data.Car;
import ua.edu.nuos.bk9_lab6_server.dto.CarDto;
import ua.edu.nuos.bk9_lab6_server.repository.CarRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class CarService {
    private final CarConvertor carConvertor = new CarConvertor();
    private final CarRepository carRepository;

    public List<CarDto> getCars() {
        return carRepository.findAll(Sort.by("id"))
                .stream()
                .map(carConvertor::convert)
                .toList();
    }

    // повертає збережений запис (з id), щоб REST API міг віддати його клієнту
    @Transactional
    public CarDto saveCar(CarDto carDto) {
        Car saved = carRepository.save(carConvertor.convert(carDto));
        return carConvertor.convert(saved);
    }

    @Transactional
    public void deleteById(Integer id) {
        if (id == null) throw new IllegalArgumentException("Car id cannot be null");
        carRepository.deleteById(id);
    }

    @Transactional
    public CarDto findById(Integer id) {
        if (id == null) throw new IllegalArgumentException("Car id cannot be null");
        return carRepository.findById(id)
                .map(carConvertor::convert)
                .orElse(null);
    }

    public boolean existsById(Integer id) {
        return id != null && carRepository.existsById(id);
    }
}
