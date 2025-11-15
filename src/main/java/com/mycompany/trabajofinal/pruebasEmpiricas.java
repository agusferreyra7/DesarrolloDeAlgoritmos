/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trabajofinal;

import java.util.Random;


class pruebasEmpiricas {
    public static void main(String[] args) {
        int [] arr = new int[100000];
        Random r = new Random();
        for(int i =0;i<arr.length;i++){
            arr[i]= r.nextInt(100000);
        }
        mergeSort(arr,0,arr.length-1);
        //seleccion(arr);
        
    }
    
    public static void mergeSort(int[] arr, int ini, int fin) {
        if (ini < fin) {
            int m = (ini + fin) / 2;
            mergeSort(arr, ini, m);
            mergeSort(arr, m + 1, fin);
            merge(arr, ini, m, fin);
        }
    }

    public static void merge(int[] arr, int izq, int med, int der) {
        int mitad1 = med - izq + 1;
        int mitad2 = der - med;
        int[] auxI = new int[mitad1];
        int[] auxR = new int[mitad2];
        for(int i=0; i<mitad1;++i) {
            auxI[i]=arr[izq+i];
        }
        for(int j=0;j<mitad2;++j){
            auxR[j]=arr[med+1+j];
        }
        int i=0,j=0,k=izq;
        while(i<mitad1&&j<mitad2) {
            if (auxI[i]<=auxR[j]) {
                arr[k]=auxI[i];
                i++;
            }else{
                arr[k]=auxR[j];
                j++;
            }
            k++;
        }
        while(i<mitad1){
            arr[k]=auxI[i];
            i++;
            k++;
        }
        while(j<mitad2){
            arr[k] = auxR[j];
            j++;
            k++;
        }
    }

    public static void seleccion(int [] arr){
            int i, j, iMin, n;
            boolean cambio = false;
            
            n = arr.length;
            
            for(i = 0; i<= n-2; i++){
                iMin = i;
                for (j= i+1; j<= n-1; j++){
                    if(arr[j] < arr[iMin]){
                        iMin = j;
                        cambio = true;
                    }
                }
                if(cambio = true){
                    intercambio(arr, i, iMin);
                    cambio = false;
                }
            }
        }
            
    
    
        public static void intercambio (int[] arr, int i, int j){
                int aux;
                aux = arr[i];
                arr[i] = arr[j];
                arr[j] = aux;
            
}

}
   


