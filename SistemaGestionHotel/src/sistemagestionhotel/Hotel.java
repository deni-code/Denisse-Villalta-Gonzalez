/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionhotel;

import javax.swing.JOptionPane;

/**
 *
 * @author devig
 */
public class Hotel {   
}
while (opcion != 4) {
// Menu para el menu principal del hotel
  String menu = "1. Ver habitaciones\n"
                        + "2. Modificar habitacion\n"
            + "3. Ver resumen del hotel\n"
            + "4. Salir";
// JopionPane y sus mensajes para el hotel
    opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
    Hotel miHotel = new Hotel();
    int opcion = 0;
    if Hotel  {
        miHotel = new Hotel();
    }
    int opcion = 0;(opcion == 1) {
        JOptionPane.showMessageDialog(null, miHotel.obtenerHabitaciones());

    }else if (opcion == 2) {
                int numero = Integer.parseInt(JOptionPane.showInputDialog("Numero de habitacion:"));
                String estado = JOptionPane.showInputDialog("Nuevo estado (Libre / Ocupada / Sucia):");
                String tipo = JOptionPane.showInputDialog("Nuevo tipo (Simple / Doble):");
                double precio = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:"));

                String resultado = miHotel.modificarHabitacion(num, estado, tipo, precio);
                JOptionPane.showMessageDialog(null, resultado);

            } else if (opcion == 3) {
                JOptionPane.showMessageDialog(null, miHotel.obtenerResumen());
            }
}
