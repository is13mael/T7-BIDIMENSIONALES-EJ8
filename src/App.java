public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca la posición del alfil: ");
        String posicion = System.console().readLine();

        //Extraemos filas y columnas de la posición
        char columna = posicion.charAt(0);
        int fila = Character.getNumericValue(posicion.charAt(1));

        int columnaNumero = columna - 'a' + 1;

        System.out.println("El álfil puede moverse a las siguientes posiciones:");

        //Arrays para almacenar movimientos
        String[] movimientos = new String[13];
        int contador = 0;

        //Diagonal arriba-derecha
        int tempFila = fila + 1;
        int tempColumna = columnaNumero + 1;
        while (tempFila <=8 && tempColumna <=8) {
            movimientos[contador] = (char)('a' + tempColumna -1)+ ""+ tempFila;
            contador++;
            tempFila++;
            tempColumna++;            
        }

        //Diagonal arriba-izquierda
        tempFila = fila + 1;
        tempColumna = columnaNumero - 1;
        while (tempFila <= 8 && tempColumna <=8) {
            movimientos[contador] = (char)('a' + tempColumna - 1)+ ""+ tempFila;
            contador++;
            tempFila++;
            tempColumna--;
        }

        //Diagonal abajo-derecha
        tempFila = fila - 1;
        tempColumna = columnaNumero + 1;
        while (tempFila >=1 && tempColumna <=8) {
            movimientos[contador] = (char)('a' + tempColumna - 1)+ "" + tempFila;
            contador++;
            tempFila--;
            tempColumna++;
        }

        //Diagonal abajo-izquierda
        tempFila = fila - 1;
        tempColumna = columnaNumero - 1;
        while (tempFila >= 1 && tempColumna >= 1) {
            movimientos[contador] = (char)('a' + tempColumna - 1)+ "" + tempFila;
            contador++;
            tempFila--;
            tempColumna--;
        }

        //Ver todos los movimientos
        for(int i = 0; i < contador; i++){
            System.out.print(movimientos[i] + " ");
        }
        System.out.println();
    }
}
