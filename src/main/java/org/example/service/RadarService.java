package org.example.service;

import org.example.model.RadarObservation;
import org.example.model.TrafficFine;
import org.example.model.TrafficViolation;

import java.util.List;
import java.util.Map;

public interface RadarService {

    void processObservation(RadarObservation observation);

     List<TrafficFine> getAllFines();

    Map<String, Long> getViolatedRulesCount();

}
