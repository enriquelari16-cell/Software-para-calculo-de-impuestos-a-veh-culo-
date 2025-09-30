// Clase DiscountManager: maneja el calculo de descuentos en orden especifico
public class DiscountManager {
    // Constantes para descuentos
    public static final double EARLY_PAYMENT_PERCENT = 0.05; // 5%
    public static final double PUBLIC_SERVICE_FIXED = 100000.0; // Valor fijo
    public static final double ACCOUNT_TRANSFER_PERCENT = 0.10; // 10%, mayor que early payment

    // Metodo para calcular el valor final con descuentos aplicados
    public static double calculateDiscountedValue(double initialValue, boolean applyEarlyPayment, boolean applyPublicService, boolean applyAccountTransfer) {
        double currentValue = initialValue;

        if (applyEarlyPayment) {
            double discount = currentValue * EARLY_PAYMENT_PERCENT;
            currentValue -= discount;
            System.out.println("Descuento pronto pago: " + discount + ", Valor actual: " + currentValue);
        }

        if (applyPublicService) {
            currentValue -= PUBLIC_SERVICE_FIXED;
            System.out.println("Descuento servicio publico: " + PUBLIC_SERVICE_FIXED + ", Valor actual: " + currentValue);
        }

        if (applyAccountTransfer) {
            double discount = currentValue * ACCOUNT_TRANSFER_PERCENT;
            currentValue -= discount;
            System.out.println("Descuento traslado cuenta: " + discount + ", Valor actual: " + currentValue);
        }

        return currentValue;
    }
}