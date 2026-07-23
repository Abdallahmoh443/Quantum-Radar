package org.example.rule;

import org.example.enums.CarType;
import org.example.model.RadarObservation;
import org.example.model.TrafficViolation;

import java.util.Map;
import java.util.Optional;


public class SpeedRule implements RadarRule{

    private final Map<CarType, Double> speedLimits= Map.of(
            CarType.TRUCK, 60.0,
            CarType.PRIVATE, 80.0,
            CarType.BUS, 80.0
    );
    private final double SPEED_FINE = 300;

    @Override
    public Optional<TrafficViolation> evaluate(RadarObservation observation) {
        CarType carType = observation.getCarType();
        short speed = observation.getSpeed();

        Double speedLimit = speedLimits.get(carType);

        if (speedLimit != null && speed > speedLimit) {

            String description = "speed of " + speed + " exceeded max allowed " + speedLimit;
            return Optional.of(new TrafficViolation(description, SPEED_FINE , "Speed Violation"));

        }

        return Optional.empty();
    }
}
