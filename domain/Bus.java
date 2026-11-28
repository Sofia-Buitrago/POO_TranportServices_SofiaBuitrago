package Domain1.domain;

public class Bus extends TransportService {

    private double farePerPassenger;
    private int passengers;

    public Bus(int id, double farePerPassenger, int passengers) {
        super(id);
        setFarePerPassenger(farePerPassenger);
        setPassengers(passengers);
    }

    public double getFarePerPassenger() {
        return farePerPassenger;
    }

    public void setFarePerPassenger(double farePerPassenger) {
        if (farePerPassenger < 0) {
            throw new IllegalArgumentException("La tarifa por pasajero no puede ser negativa");
        }
        this.farePerPassenger = farePerPassenger;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        if (passengers <= 0) {
            throw new IllegalArgumentException("El número de pasajeros debe ser mayor que cero");
        }
        this.passengers = passengers;
    }

    @Override
    public double calculateFare() {
        return farePerPassenger * passengers;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tarifa por pasajero: " + farePerPassenger
                + " | Pasajeros: " + passengers;
    }
}