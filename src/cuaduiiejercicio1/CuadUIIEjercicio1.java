package cuaduiiejercicio1;

/**
 * Cuadernillo Unidad II Ejercicio 1
 * Lizbeth Rodriguez Avelar
 */
public class CuadUIIEjercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int salarioNeto;
        int pagoXHoras = 20, horasTrabajadas = 35;
        
        if (horasTrabajadas >= 40){
            salarioNeto = (pagoXHoras * horasTrabajadas) + 500;
        }else{
            salarioNeto = pagoXHoras * horasTrabajadas;
        }
        System.out.println( "El salario del empleado es " + salarioNeto);
    }
    
}
