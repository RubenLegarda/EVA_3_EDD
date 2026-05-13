package eva3_4_busqueda;

import java.util.Scanner;

public class EVA3_4_BUSQUEDA {
    public static void main(String[] args) {
         int[] datos = new int [10];
        long ini, fin, tiempo;
        
        llenar(datos);
        imprimir(datos);
        selectionSort(datos);
        imprimir(datos);
        Scanner captu = new Scanner(System.in);
        System.out.println("Valor a buscar:");
        int valor = captu.nextInt();
        System.out.println("Resultado: " + busquedaBinaria(datos, 0, datos.length - 1, valor));
        
    }

     public static void llenar(int[] arreglo){
        for(int i = 0; i < arreglo.length; i++){
            arreglo[i] = (int)(Math.random() * 100);
    }
    }
    
    public static void imprimir(int[] arreglo){
    for(int i = 0; i < arreglo.length; i++){
        System.out.println("[" + arreglo[i] + "]");
    }
        System.out.println("");
    }
    
    public static int[] copiar(int[] arreglo){
    int[] copia = new int [arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            copia[i] = arreglo[i];
        }
    return copia;
    }

    public static void selectionSort(int[] arreglo){
    for(int i = 0; i < arreglo.length; i++){
        int min = i;
        for(int j = i + 1; j < arreglo.length; j++){
           if(arreglo[j] < arreglo [min])
               min = j; 
        } 
        int temp = arreglo[min];
        arreglo[min] = arreglo[i];
        arreglo[i] = temp;
    }
    
    }
    
    //0(nlogn) --> en un arreglo ordenado
    public static int busquedaBinaria(int[] arreglo, int ini, int fin, int valor){
    //COMO RESUELVEN EL PROBLEMA
    int resu = -1; //por default no lo encontramos
    if(ini <= fin){
    int mid = (ini + (fin - ini)/2);
    if(valor == arreglo [mid])
        resu = mid;
    else if (valor < arreglo[mid]){//LLAMADA RECURSIVA
        return busquedaBinaria(arreglo, ini, mid - 1, valor);
    }
    else if (valor > arreglo[mid]){//LLAMADA RECURSIVA
        return busquedaBinaria(arreglo, mid + 1, fin, valor);
    }
    }
    return resu;
    }
}

    
