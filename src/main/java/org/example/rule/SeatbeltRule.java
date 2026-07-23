package org.example.rule;

import org.example.enums.SeatbeltStatus;
import org.example.model.RadarObservation;
import org.example.model.TrafficViolation;

import java.util.Optional;

public class SeatbeltRule implements RadarRule{

    private final double SEATBELT_FINE = 100;

    @Override
    public Optional<TrafficViolation> evaluate(RadarObservation observation) {

        if(observation.getSeatbeltStatus() == SeatbeltStatus.NOT_FASTENED){

            String description = "Seatbelt not fastened : " ;
            return Optional.of(new TrafficViolation(description, SEATBELT_FINE,"Seatbelt Violation"));
        }

        return Optional.empty();
    }
}
