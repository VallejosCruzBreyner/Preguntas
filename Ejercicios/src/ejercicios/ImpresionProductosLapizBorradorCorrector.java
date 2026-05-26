/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios;

/**
 *
 * @author BREYNER
 */
public class ImpresionProductosLapizBorradorCorrector {
    public static void main(String[] args) {
        String[] producto = {"Lápiz", "Lapicero", "Borrador", "Corrector"};
        int[] cantidad = {12, 30, 40, 50};
        double[] precio = {1.5, 1.0, 1.6, 4.0};
        
        StringBuilder sb = new StringBuilder();
        double totalGeneral = 0.0;
        String separador = "#######################################\n";
        
        sb.append(separador);
        sb.append(String.format("%-12s %-9s %-8s %s\n", "Nombre", "Cantidad", "Precio", "Total"));
        sb.append(separador);
        
        for (int i = 0; i < producto.length; i++) {
            double total = cantidad[i] * precio[i];
            totalGeneral += total;
            sb.append(String.format("%-12s %-9d %-8.1f %.1f\n", producto[i], cantidad[i], precio[i], total));
        }
        sb.append(separador);
        sb.append(String.format("%-32s %.1f\n", "Total General:", totalGeneral));
        sb.append(separador);
        
        System.out.println(sb.toString());
    }
}
