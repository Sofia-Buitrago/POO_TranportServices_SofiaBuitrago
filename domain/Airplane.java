package Domain1.domain;

public class Airplane extends TransportService {

    private double baseFare;
    private double ratePerKg;
    private double luggageWeight;

    public Airplane(int id, double baseFare, double ratePerKg, double luggageWeight) {
        super(id);
        setBaseFare(baseFare);
        setRatePerKg(ratePerKg);
        setLuggageWeight(luggageWeight);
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

    public double getRatePerKg() {
        return ratePerKg;
    }

    public void setRatePerKg(double ratePerKg) {
        if (ratePerKg < 0) {
            throw new IllegalArgumentException("El valor por kilogramo no puede ser negativo");
        }
        this.ratePerKg = ratePerKg;
    }

    public double getLuggageWeight() {
        return luggageWeight;
    }

    public void setLuggageWeight(double luggageWeight) {
        if (luggageWeight < 0) {
            throw new IllegalArgumentException("El peso del equipaje no puede ser negativo");
        }
        this.luggageWeight = luggageWeight;
    }

    @Override
    public double calculateFare() {
        return baseFare + (ratePerKg * luggageWeight);
    }

    @Override
    public String toString() {
        return super.toString() + " | Tarifa base: " + baseFare
                + " | Valor por kg: " + ratePerKg
                + " | Peso del equipaje: " + luggageWeight;
    }
}