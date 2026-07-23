package org.example.service;

import org.example.model.RadarObservation;
import org.example.model.TrafficFine;
import org.example.model.TrafficViolation;
import org.example.rule.RadarRule;
import org.example.rule.SeatbeltRule;
import org.example.rule.SpeedRule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RadarServiceImpl implements RadarService{

    private final List<RadarRule> rules = List.of(
            new SpeedRule(),
            new SeatbeltRule()
    );

    private final List<TrafficFine> issuedFines = new ArrayList<>();
    private final Map<String, Long> violatedRulesCount = new HashMap<>();

    @Override
    public void processObservation(RadarObservation observation) {

        if (observation != null) {

            List<TrafficViolation> observationViolations = new ArrayList<>();
            for (RadarRule rule : rules) {

                rule.evaluate(observation).ifPresent(violation -> {

                    observationViolations.add(violation);
                    violatedRulesCount.put(violation.getRuleName(), violatedRulesCount.getOrDefault(violation.getRuleName(), 0L) + 1);

                });

            }


            if (!observationViolations.isEmpty()) {

                TrafficFine fine = new TrafficFine(observation.getPlateNumber(), observationViolations);
                issuedFines.add(fine);
                fine.printFine();

            }

        }

    }

    @Override
    public List<TrafficFine> getAllFines() {
        return new ArrayList<>(issuedFines);
    }

    @Override
    public Map<String, Long> getViolatedRulesCount() {
        return violatedRulesCount;
    }


}
