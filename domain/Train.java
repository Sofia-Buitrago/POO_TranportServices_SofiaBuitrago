package Domain1.domain;

public class Train extends TransportService {

    private double ratePerKm;
    private double distance;
    private double fixedCharge;

    public Train(int id, double ratePerKm, double distance, double fixedCharge) {
        super(id);
        setRatePerKm(ratePerKm);
        setDistance(distance);
        setFixedCharge(fixedCharge);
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

    public double getFixedCharge() {
        return fixedCharge;
    }

    public void setFixedCharge(double fixedCharge) {
        if (fixedCharge < 0) {
            throw new IllegalArgumentException("El cargo fijo no puede ser negativo");
        }
        this.fixedCharge = fixedCharge;
    }

    @Override
    public double calculateFare() {
        return (ratePerKm * distance) + fixedCharge;
    }

    @Override
    public String toString() {
        return super.toString() + " | Valor por km: " + ratePerKm
                + " | Distancia: " + distance
                + " | Cargo fijo: " + fixedCharge;
    }
}