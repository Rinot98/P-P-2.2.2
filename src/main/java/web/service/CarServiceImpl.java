package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = new ArrayList<>();

    public CarServiceImpl() {
        cars.add(new Car("BMW", 2010, 100000));
        cars.add(new Car("Audi", 2011, 150000));
        cars.add(new Car("Mercedes", 2012, 200000));
        cars.add(new Car("Volvo", 2013, 250000));
        cars.add(new Car("Ford", 2014, 300000));
    }

    @Override
    public List<Car> getCars(int count) {
        return cars.stream()
                .limit(count)
                .collect(Collectors.toList());
    }

}
