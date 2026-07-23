package org.example.rule;

import org.example.model.RadarObservation;
import org.example.model.TrafficViolation;

import java.util.Optional;

public interface RadarRule {

    Optional<TrafficViolation> evaluate(RadarObservation observation);

}
