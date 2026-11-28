package Domain1.domain;

public abstract class TransportService {

    private int id;

    public TransportService(int id) {
        setId(id);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser un número positivo");
        }
        this.id = id;
    }

    public abstract double calculateFare();

    @Override
    public String toString() {
        return "Id: " + id + " | Tipo: " + getClass().getSimpleName();
    }
}