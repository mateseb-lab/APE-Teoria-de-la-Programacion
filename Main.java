import java.util.Scanner;

//Funcion Main.
public class Main {
  public static void main(String[] args){
    completarMatrices();
  }
  //Funcion Completar Matrices.
  public static void completarMatrices (){
    int fila = 2;
    int columna = 3;

    Scanner entrada = new Scanner(System.in);

    int[][] matriz1;
    matriz1 = new int[fila][columna];
    int[][] matriz2;
    matriz2 = new int[fila][columna];
    //Completar matriz 1.
    System.out.printf("MATRIZ 1:\n");
    for(int i = 0; i < fila; i++){
      for(int j = 0; j < columna; j++){
        System.out.printf("Ingrese los valores de la fila %d y la columna %d\n",i+1, j+1);
        matriz1[i][j] = entrada.nextInt();
      }
    }
    //Completar matriz 2.
    System.out.printf("MATRIZ 2:\n");
    for(int i = 0; i < fila; i++){
      for(int j = 0; j < columna; j++){
        System.out.printf("Ingrese los valores de la fila %d y la columna %d\n",i+1, j+1);
        matriz2[i][j] = entrada.nextInt();
      }
    }
    mostrarResultado(matriz1, matriz2, fila, columna);
  }
  //Funcion Suma Matrices.
  public static int[][] sumaMatrices(int[][] matriz1, int[][] matriz2, int fila, int columna){
    //Operacion suma de dos matrices.
    int[][] sumaMatriz = new int[fila][columna];
    
    for(int i = 0; i < fila; i ++){
      for(int j = 0; j < columna; j ++){
        sumaMatriz[i][j] = matriz1[i][j] + matriz2[i][j]; 
      }
    }
    return sumaMatriz;
  }
  //Funcion Resta Matrices.
  public static int[][] restaMatrices(int[][] matriz1, int[][] matriz2, int fila, int columna){
    //Operacion resta de dos matrices.
    int[][] restaMatriz = new int[fila][columna];

    for(int i = 0; i < fila; i ++){
      for(int j = 0; j < columna; j ++){
        restaMatriz[i][j] = matriz1[i][j] - matriz2[i][j]; 
      }
    }
    return restaMatriz;
  }
  //Funcion Multiplicacion Matrices.
  public static int[][] multiplicacionMatrices(int[][] matriz1, int[][] matriz2, int fila, int columna){
    //Operacion multiplicacion de dos matrices.
    int[][] multiplicacionMatriz = new int[fila][columna];

    for(int i = 0; i < fila; i ++){
      for(int j = 0; j < columna; j ++){
        multiplicacionMatriz[i][j] = matriz1[i][j] * matriz2[i][j]; 
      }
    }
    return multiplicacionMatriz;
  }
  //Funcion Mostrar Resultado.
  public static void mostrarResultado(int[][] matriz1, int[][] matriz2, int fila, int columna){
    //Muestra suma de dos matrices.
    System.out.printf("\nSUMA DE LAS MATRICES:\n");
    for(int i = 0; i < 2; i++){
      System.out.printf("Fila%d: [", i+1);
      for(int j = 0; j < 3; j++){
        System.out.printf(" %d ", sumaMatrices(matriz1, matriz2, fila, columna)[i][j]);
      }
      System.out.printf("]\n");
    }
    //Muestra la resta de dos matrices.
    System.out.printf("\nRESTA DE LAS MATRICES:\n");
    for(int i = 0; i < 2; i++){
      System.out.printf("Fila%d: [", i+1);
      for(int j = 0; j < 3; j++){
        System.out.printf(" %d ", restaMatrices(matriz1, matriz2, fila, columna)[i][j]);
      }
      System.out.printf("]\n");
    }
    //Muestra la multiplicacion de dos matrices.
    System.out.printf("\nMULTIPLICACION DE LAS MATRICES:\n");
    for(int i = 0; i < 2; i++){
      System.out.printf("Fila%d: [", i+1);
      for(int j = 0; j < 3; j++){
        System.out.printf(" %d ", multiplicacionMatrices(matriz1, matriz2, fila, columna)[i][j]);
      }
      System.out.printf("]\n");
    }
  } 
}