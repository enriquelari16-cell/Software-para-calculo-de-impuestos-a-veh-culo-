// Clase Vehiculo: representa un vehiculo con marca, modelo y valor comercial
public class Vehicle {
    private String brand;
    private String model;
    private double commercialValue;

    public Vehicle(String brand, String model, double commercialValue) {
        this.brand = brand;
        this.model = model;
        this.commercialValue = commercialValue;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getCommercialValue() {
        return commercialValue;
    }

    @Override
    public String toString() {
        return "Marca: " + brand + ", Modelo: " + model + ", Valor Comercial: " + commercialValue;
    }
}