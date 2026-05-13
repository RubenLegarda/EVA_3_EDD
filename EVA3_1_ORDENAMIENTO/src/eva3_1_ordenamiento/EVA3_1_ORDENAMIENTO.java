package eva3_1_ordenamiento;


public class EVA3_1_ORDENAMIENTO {

    public static void main(String[] args) {
        int[] datos = new int [10];
        long ini, fin, tiempo;
        llenar(datos);
        imprimir(datos);
        /*ini = System.nanoTime();
        fin = System.nanoTime();
        imprimir(datos);
        tiempo = fin - ini; //tiempo en hacer el proceso
        System.out.println("Tiempo en llenar el algoritmo: " + tiempo);*/
        //SELECTION SORT
        System.out.println("*****SELECTION SORT*****");
        int[] selection = copiar(datos);//crear una copia exacta para comparar
        ini = System.nanoTime(); //tomamos tiempo
        selectionSort(selection); //ordenamos el arreglo
        fin = System.nanoTime();
        tiempo = fin - ini;             //tiempo en nanosegundos para ordenar
        imprimir(selection);                //imprimir el arreglo ordenado (para verificar)
        System.out.println("Tiempo SelectionSort: " + tiempo);
        
        System.out.println("*****INSERTION SORT*****");
        int[] insertion = copiar(datos);
        ini = System.nanoTime(); 
        insertionSort(insertion); 
        fin = System.nanoTime();
        tiempo = fin - ini;   
        insertionSort(insertion);
        imprimir(insertion);
        System.out.println("Tiempo InsertionSort: " + tiempo);
        
        System.out.println("*****BUBBLE SORT*****");
        int[] bubble = copiar(datos);
        ini = System.nanoTime(); 
        bubbleSort(bubble); 
        fin = System.nanoTime();
        tiempo = fin - ini;   
        bubbleSort(bubble);
        imprimir(bubble);
        System.out.println("Tiempo BubbleSort: " + tiempo);
        
    }
    
    public static void llenar(int[] arreglo){
        //0 - 99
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
    //DEPENDE DE VARIAS COSAS LA ELECCION DE UN ALGORITMO:
    //COMPARACIONES VS INTERCAMBIOS
    //CANTIDAD DE ELEMENTOS
    //O(NM)
    //COMPARACIOENS O(N2)
    //INTERCAMBIOS O(N)
    public static void selectionSort(int[] arreglo){
    for(int i = 0; i < arreglo.length; i++){
        int min = i;
        for(int j = i + 1; j < arreglo.length; j++){
           if(arreglo[j] < arreglo [min]) //buscamos el valor mas pequeno del arreglo
               min = j; //nuevo minimo
        } //terminamos de comparar todo el arreglo
        //intercambio --> swap
        int temp = arreglo[min];
        arreglo[min] = arreglo[i];//movemos al minimo al inicio del arreglo desorden
        arreglo[i] = temp;
    }
    
    }
    
    //O(N2)
    //COMPARACIONES O(N2) --> PERO NO TANTAS COMO SELECTION
    public static void insertionSort(int[] arreglo){

    for(int i = 1; i < arreglo.length; i++){

        int temp = arreglo[i];
        int insP = i;
        for(int j = i; j>0; j--){

            if(arreglo[j-1]> temp){
            arreglo[j] = arreglo[j - 1];
            insP--;

        }else{
                break;}
        }
    }
}
    //O(N)
    public static void bubbleSort (int[] arreglo){
        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length; j++) {
                if(arreglo[j] > arreglo[j+1]){
                int temp = arreglo[j];
                arreglo[j] = arreglo[j+i];
                arreglo[j + 1] = temp;
                }
                
            }
            
        }
    }
    //O(N)
    public static void quickSort(int[] arreglo, int ini, int fin) {
        int i = ini;
        int j = fin;
        int pivote = arreglo[(ini + fin) / 2];
        while (i <= j) {
            while (arreglo[i] < pivote) {
                i++;
            }
            while (arreglo[j] > pivote) {
                j--;
            }
            if (i <= j) {
                int temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
                i++;
                j--;
            }
        }
        if (ini < j) {
            quickSort(arreglo, ini, j);
        }
        if (i < fin) {
            quickSort(arreglo, i, fin);
        }
    }    
    }
    
