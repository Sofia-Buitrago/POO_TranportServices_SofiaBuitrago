package Domain1.domain;

public class Boat extends TransportService {

    private double baseFare;
    private double ratePerKm;
    private double distance;
    private double boardingCharge;

    public Boat(int id, double baseFare, double ratePerKm, double distance, double boardingCharge) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKm(ratePerKm);
        setDistance(distance);
        setBoardingCharge(boardingCharge);
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare < 0) {
            throw new IllegalArgumentException("La tarifa base no puede ser negativa");
        }
        this.baseFare = baseFare;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(double ratePerKm) {
        if (ratePerKm < 0) {
            throw new IllegalArgumentException("El valor por kilómetro no puede ser negativo");
        }
        this.ratePerKm = ratePerKm;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("La distancia no puede ser negativa");
        }
        this.distance = distance;
    }

    public double getBoardingCharge() {
        return boardingCharge;
    }

    public void setBoardingCharge(double boardingCharge) {
        if (boardingCharge < 0) {
            throw new IllegalArgumentException("El cargo de embarque no puede ser negativo");
        }
        this.boardingCharge = boardingCharge;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKm * distance) + boardingCharge;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tarifa base: " + baseFare
                + " | Valor por km: " + ratePerKm
                + " | Distancia: " + distance
                + " | Cargo de embarque: " + boardingCharge;
    }
}