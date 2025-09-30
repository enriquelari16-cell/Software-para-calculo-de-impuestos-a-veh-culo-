// Clase TaxCalculator: calcula el impuesto vehicular aplicando descuentos
public class TaxCalculator {

    // Metodo para calcular el impuesto final
    public static double calculateTax(Vehicle vehicle, boolean applyEarlyPayment, boolean applyPublicService, boolean applyAccountTransfer) {
        double initialValue = vehicle.getCommercialValue();
        System.out.println("Valor inicial: " + initialValue);

        double finalValue = DiscountManager.calculateDiscountedValue(initialValue, applyEarlyPayment, applyPublicService, applyAccountTransfer);

        System.out.println("Valor total a pagar: " + finalValue);
        return finalValue;
    }
}