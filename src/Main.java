import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       int [] numeros = new int [6];
       numeros[0] = 1;
          numeros[1] = 2;
            numeros[2] = 3;
                numeros[3] = 4;
                    numeros[4] = 5;
                        numeros[5] = 6;


                            System.out.println(Arrays.toString(numeros));
                         int s = 0;
                            for (int x: numeros) {
                                s+=x;
                                System.out.println(s);
                            }

                            String [] nombres = new String[4];
                            nombres[0] = "Bibiana";
                            nombres[1] = "Juan";
                            nombres[2] = "thom";
                            nombres[3] = "Sharith";
                            for (String x: nombres) {

                                System.out.println(x);
                            }

                            for ( int x =0; x < nombres.length; x++) {
                                System.out.println("posicion " + x + " = " + nombres[x]);
                            }

                              int i = 0;
                                  while (i < nombres.length) {
                                      System.out.println(nombres[i]);
                                  i++;
        }
        }
    }
