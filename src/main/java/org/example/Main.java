package org.example;

import org.example.enums.CarType;
import org.example.enums.SeatbeltStatus;
import org.example.model.RadarObservation;
import org.example.model.TrafficFine;
import org.example.service.RadarService;
import org.example.service.RadarServiceImpl;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class Main {
    static void main(String[] args) {

        RadarService radarService = new RadarServiceImpl();

        // Test processObservation() at different cases
        System.out.println("\n=== PROCESSING RADAR OBSERVATIONS ===\n");

        RadarObservation obs1 = new RadarObservation(
                "Zag1",
                LocalDateTime.now(),
                CarType.PRIVATE,
                (short) 94,
                SeatbeltStatus.NOT_FASTENED
        );
        radarService.processObservation(obs1);

        System.out.println("-----------------------------------");

        RadarObservation obs2 = new RadarObservation(
                "Zag2",
                LocalDateTime.now(),
                CarType.TRUCK,
                (short) 70,
                SeatbeltStatus.FASTENED
        );
        radarService.processObservation(obs2);

        System.out.println("-----------------------------------");

        RadarObservation obs3 = new RadarObservation(
                "Zag3",
                LocalDateTime.now(),
                CarType.BUS,
                (short) 80,
                SeatbeltStatus.FASTENED
        );
        radarService.processObservation(obs3);

        System.out.println("-----------------------------------");

        // Test getAllFines()
        System.out.println("\n=== GET ALL FINES ===\n");
        List<TrafficFine> fines = radarService.getAllFines();
        for (TrafficFine fine : fines) {
            fine.printFine();
            System.out.println("-----------------------------------");
        }


        // Test getViolatedRulesCount()
        System.out.println("\n=== VIOLATED RULES COUNT ===\n");
        Map<String, Long> ruleCounts = radarService.getViolatedRulesCount();
        for (Map.Entry<String, Long> entry : ruleCounts.entrySet()) {
            System.out.println("Rule: " + entry.getKey() + ", Count: " + entry.getValue());
        }
    }
}
