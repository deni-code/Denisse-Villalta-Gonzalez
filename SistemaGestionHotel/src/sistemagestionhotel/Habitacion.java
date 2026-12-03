   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestionhotel;

  

    private Habitacion[][] habitaciones;
    private boolean numero;

    private static class Habitacion {

        private String estado;
        private double precio;
        private String tipo;
        private int numero;

        

      
         public class SistemaHotel {

        private String nombreHotel;
        private Habitacion[][] habitaciones;

        public SistemaHotel(String nombreHotel) {
            this.nombreHotel = nombreHotel;
            this.habitaciones = new Habitacion[5][5];
            automatizacionHabitaciones(); // Llena la matriz automáticamente al crear el hotel
        }

// Aca se dara una automatizacion para la seleccion de las habitaciones
        public void automatizacionHabitaciones() {
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    int numero = (i + 1) * 100 + (j + 1);
                    String tipo = (j % 2 == 0) ? "Simple" : "Doble";
                    double precio = (i == 0) ? 30 : 40;
                    String estado = (j == 4) ? "Sucia" : "Libre";

                }
            }
        }
    }
// Aca se obtiene el reporte de todas las habitaciones

    public String obtenerHabitaciones() {
        String reporte = "";
        for (int i = 0; i < 5; i++) {
            reporte += "\nPiso " + (i + 1) + ":\n";
            for (int j = 0; j < 5; j++) {
                Habitacion h = habitaciones[i][j];
                reporte += h.numero + " - " + h.estado + " -" + h.tipo + " - $" + h.precio + "\n";
            }
        }
        return reporte;
    }

    // La opciones para modificar una habitación por su número
    public String modificarHabitacion(int numBuscado, String nuevoEstado, String nuevoTipo, double nuevoPrecio) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (habitaciones[i][j].numero() == numBuscado) {
                    habitaciones[i][j].estado = nuevoEstado;
                    habitaciones[i][j].tipo = nuevoTipo;
                    habitaciones[i][j].precio = nuevoPrecio;
                    return "Habitacion actualizada.";
                }
            }
        }
        return "No se encontro esa habitacion.";
    }

    // Un resumillo del estados, porcentajes y ganancia actual
    public String obtenerResumen() {
        int libres = 0;
        int ocupadas = 0;
        int sucias = 0;
        double ganancia = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                Habitacion h = habitaciones[i][j];
                if ("Libre".equalsIgnoreCase(h.estado)) {
                    libres++;
                } else if ("Ocupada".equalsIgnoreCase(h.estado)) {
                    ocupadas++;
                    ganancia += h.precio;
                } else if ("Sucia".equalsIgnoreCase(h.estado)) {
                    sucias++;
                }
            }
        }

        double porcLibres = (libres * 100.0) / 25;
        double porcOcupadas = (ocupadas * 100.0) / 25;
        double porcSucias = (sucias * 100.0) / 25;

        return "Libres: " + libres + " (" + porcLibres + "%)\n"
                + "Ocupadas: " + ocupadas + " (" + porcOcupadas + "%)\n"
                + "Sucias: " + sucias + " (" + porcSucias + "%)\n"
                + "Ganancia actual: $" + ganancia;
    }


    

   
     
  } 
