package org.example.model;

import org.example.enums.CarType;
import org.example.enums.SeatbeltStatus;

import java.time.LocalDateTime;

public class RadarObservation {

    private final String plateNumber;
    private final LocalDateTime dateTime;
    private final CarType carType;
    private final short speed;      // I Think short is enough because speed range in KM (0 -> 300)
    private final SeatbeltStatus seatbeltStatus;

    public RadarObservation(String plateNumber, LocalDateTime dateTime, CarType carType, short speed, SeatbeltStatus seatbeltStatus) {
        this.plateNumber = plateNumber;
        this.dateTime = dateTime;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltStatus = seatbeltStatus;
    }

    public String getPlateNumber() { return plateNumber; }
    public LocalDateTime getDateTime() { return dateTime; }
    public CarType getCarType() { return carType; }
    public short getSpeed() { return speed; }
    public SeatbeltStatus getSeatbeltStatus() { return seatbeltStatus; }

    public String toString() {
        return "RadarObservation{" +
                "plateNumber='" + plateNumber + '\'' +
                ", dateTime=" + dateTime +
                ", carType=" + carType +
                ", seatbeltStatus=" + seatbeltStatus +
                ", speed=" + speed +
                '}';
    }
}
