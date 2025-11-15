package com.mycompany.trabajofinal;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class TestAlumno {
    public static void main(String[] args){
        //declaracion de variables
        Scanner sc = new Scanner(System.in);
        int opcion;
        int[] repitentes,cantAlumnos= new int[7];
        alumno [] ingresantes,egresados=new alumno [500];
        boolean repetir=true;
        alumno[][] lista,nuevaLista;
        //ejecucion
        lista= cargarListado();
        repitentes = cargarDesaprobados();
        ingresantes = cargarIngresantes();
        contarAlumnosMatriz(cantAlumnos,lista);
        //mostrarMatriz(lista,cantAlumnos);         //si quiero ver la matriz original cargada
        //mostrarArregloEntero(repitentes);         //si quiero ver el arreglo de repitentes cargado
        //mostrarArreglo(ingresantes);              //si quiero ver el arreglo de ingresantes cargado
        //mostrarArregloEntero(cantAlumnos);        //si quiero ver la cantidad de alumnos
        while(repetir){  
            opcion= elegirOpcion();
            switch(opcion){
                case 0:repetir=false;break;
                
                
                case 1:{
                    nuevaLista=pasarGrado(lista,ingresantes,cantAlumnos,egresados,repitentes);
                    contarAlumnosMatriz(cantAlumnos,nuevaLista);
                    System.out.println("La nueva matriz es: ");
                    mostrarMatriz(nuevaLista,cantAlumnos);
                    System.out.println();
                    System.out.println("El arreglo de egresados es: ");
                    System.out.println();
                    mostrarArreglo(egresados);
                    mostrarArregloEntero(cantAlumnos);
                    lista=nuevaLista;
                }break;
                
                
                case 2:{
                    double[] promedios = new double[7];
                    calcularPromedioGeneral(lista,promedios,0);
                    mostrarArregloReales(promedios);
                };break;
                
                
                case 3:{
                    System.out.println("Ingrese el grado que desea ordenar");
                    int grado = sc.nextInt()-1;
                    if(grado>=0 && grado <7){
                        alumno[] unGrado = cargarGrado(lista,cantAlumnos,grado);   //extraigo un grado de la matriz principal
                        ordenarGradoSeleccion(unGrado);
                        mostrarArreglo(unGrado);
                    }else{
                        System.out.println("No ingreso un grado valido");
                    }
                };break;
                
                
                case 4:{
                    int cant=contarAlumnos(egresados);
                    alumno[] egreAux=llenarArreglo(egresados,cant);  // creo un arreglo nuevo que no tenga posiciones vacias
                    mergeSort(egreAux,0,egreAux.length-1);
                    //ordenarArregloBurbuja(egresados,cant);    //si quiero ordenarlo usando burbuja
                    mostrarArreglo(egreAux);
                };break;
                
                
                case 5:{
                    int vacantes = contarVacantes(lista,0);  //primer llamado con el grado 1
                    System.out.println("La cantidad total de vacantes del colegio es: "+vacantes);
                };break;
                
                
                case 6:{
                    System.out.println("Ingrese el grado al que desea ingresar un alumno");
                    int grad = sc.nextInt()-1; // -1 ya que grado 1 = posicion 0
                    if(cantAlumnos[grad]<30){
                        cargarNuevoAlumno(lista,cantAlumnos,grad);
                        if(lista[grad][cantAlumnos[grad]-1].getPromedio()<6){  //guardo el nuevo alumno en la lista de repitentes si su promedio es menor a 6
                            guardarNuevoRepitente(lista[grad][cantAlumnos[grad]-1].getLegajo(),repitentes);
                        }
                    }else{
                        System.out.println("No se puede cargar un alumno ya que el grado esta lleno");
                    }
                };break;
                case 7:{
                    
                    
                    int posicion = buscarAlumno(lista);
                    if(posicion>=0){
                        System.out.println("El alumno se encuentra en la posicion "+posicion+" de la fila");
                    }else{
                        System.out.println("El alumno no se encuentra inscripto en la escuela");
                    }
                }break;     
                
                default:System.out.println("El numero ingresado es incorrecto\nIngrese un nuevo numero ");break;
            }
        }
    }
//--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    // CARGA DE ARCHIVOS

    public static alumno[][] cargarListado(){
        //modulo para leer el archivo de texto de los alumnos y guardarlo en una matriz de alumnos
        alumno[][] lista = new alumno [7][30];   //7 grados 30 alumnos por grado
        String[] linea = new String[5];  //el arreglo donde voy a guardar los datos del alumno
        
        FileReader archivo;
        BufferedReader lector;
        try{
            archivo=new FileReader("ListaAlumnos.txt");
            if(archivo.ready()){
                lector = new BufferedReader(archivo);
                String cadena;
                
                while((cadena=lector.readLine())!=null){
                    leerLinea(cadena+";",linea);
                    cargarLista(lista,linea);
                    
                }
            }
        }catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage() + "\nSignifica que el archivo del "
                    + "que queriamos leer no existe.");
        }
        catch (IOException ex) {
            System.err.println("Error leyendo o escribiendo en algun archivo.");
        }
        return lista;
    }
    
    public static void leerLinea(String cad, String[] arr) {
        //guardo los datos de un renglon de la lista buscando la separacion (;)
        int aux=0,i,j=0;
        for( i=0;i<cad.length();i++){
            if(cad.charAt(i)==';'){
                arr[j]=cad.substring(aux, i);
                aux=i+1;
                j++;
            }
        }
    }

    public static void cargarLista(alumno[][] lista, String[] linea) {
        //utiliza el arreglo de String para crear un alumno y luego guardarlo en el grado que corresponda
        String apellido,nombre; 
        int legajo,grado,i=0;       
        boolean guardado=false;      
        double promedio;
        
        apellido = linea[0];
        nombre = linea[1];
        legajo = Integer.parseInt(linea[2]);
        grado = Integer.parseInt(linea[3]);
        promedio = Integer.parseInt(linea[4]);
        while(!guardado&&i<lista[0].length){  //busco una posicion vacia para guardar al alumno
            if(lista[grado-1][i]==null){  //-1 ya que la posicion 0 equivale al grado 1
                lista[grado-1][i]= new alumno (apellido,nombre,legajo,grado,promedio);
                guardado=true;
            }
            i++;
        }
    }

    public static int[] cargarDesaprobados(){
        //carga el archivo de texto que tiene los desaprobados en un arreglo de enteros
        int[] arr= new int [150];  //creo un arreglo sobredimensionado
        int i=0;
        FileReader archivo;
        BufferedReader lector;
        try{
            archivo=new FileReader("ListaDesaprobados.txt");
            if(archivo.ready()){
                lector = new BufferedReader(archivo);
                String reg;
                while((reg=lector.readLine())!=null){
                    arr[i]=Integer.parseInt(reg);
                    i++;
                }
                
            }
        }catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage() + "\nSignifica que el archivo del "
                    + "que queriamos leer no existe.");
        }
        catch (IOException ex) {
            System.err.println("Error leyendo o escribiendo en algun archivo.");
        }
        return arr;
        }

    public static alumno[] cargarIngresantes(){
        //lee el archivo de ingresantes y lo carga en un arreglo de alumnos
        alumno[] arr = new alumno [200];  //creo un arreglo sobredimensionado
        String[] linea = new String[5];
        
        FileReader archivo;
        BufferedReader lector;
        try{
            archivo=new FileReader("ListaIngresantes.txt");
            if(archivo.ready()){
                lector = new BufferedReader(archivo);
                String cadena;
                
                while((cadena=lector.readLine())!=null){
                    leerLinea(cadena+";",linea);
                    cargarListaIngresantes(arr,linea);
                    
                }
            }
        }catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage() + "\nSignifica que el archivo del "
                    + "que queriamos leer no existe.");
        }
        catch (IOException ex) {
            System.err.println("Error leyendo o escribiendo en algun archivo.");
        }
        return arr;
    }

    public static void cargarListaIngresantes(alumno[] arr, String[] linea) {
        //utilizo el arreglo de String y convierto cada posicion en un dato del alumno
        String apellido,nombre;
        int legajo,grado,i=0;  
        boolean guardado=false;      
        double promedio;

                apellido = linea[0];
                nombre = linea[1];
                legajo = Integer.parseInt(linea[2]);
                grado = Integer.parseInt(linea[3]);
                promedio = Integer.parseInt(linea[4]);
        while(!guardado&&i<arr.length){   //busco una posicion vacia para guardar al alumno
            if(arr[i]==null){
                arr[i]= new alumno (apellido,nombre,legajo,grado,promedio);
                guardado=true;
            }
            i++;
        }
    }
    
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //MOSTRAR MENU
    public static int elegirOpcion() {
        //Modulo para mostrar el menu de opciones y que el usuario decida que desea realizar
        Scanner sc = new Scanner(System.in);
        int opc;
        System.out.println("Ingrese 0 si desea finalizar");
        System.out.println("Ingrese 1 si desea pasar de grado a los alumnos");
        System.out.println("Ingrese 2 si desea calcular el promedio de los grados");
        System.out.println("Ingrese 3 si desea ver los alumnos de un grado ordenados por apellido y nombre de manera ascendente");
        System.out.println("Ingrese 4 si desea ver los alumnos egresados ordenados por promedio de manera descendente");
        System.out.println("Ingrese 5 si desea ver la cantidad de vacantes del colegio");
        System.out.println("Ingrese 6 si desea cargar un nuevo alumno");
        System.out.println("Ingrese 7 si desea ver un alumno en particular");
        opc= sc.nextInt();
        return opc;
    }   

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //PASAR DE GRADO
    public static alumno[][] pasarGrado(alumno[][] lista, alumno[] ingre, int[] cantAlumn, alumno[] egre,int[]rep) {
        //pasa de grado a los alumnos que cumplen con las condiciones dadas
        alumno[][] mat = new alumno[7][30];   //creo la nueva matriz
        int i;
        int[] nuevaCant = new int [7];  //arreglo auxiliar para contar los alumnos de la nueva matriz
        for(i=0;i<lista.length;i++){   //recorro todos los grados
            if(i!=6){
                pasarAlumnos(lista,mat,cantAlumn[i],i,rep);  
            }
            else{
                pasarUltimoGrado(lista,egre,cantAlumn[i],rep);  
            }
        }   
        contarAlumnosMatriz(nuevaCant,mat);                     //cuento la cantidad de alumnos que tiene cada grado luego de pasar de grado a los alumnos
        guardarRepitentes(lista,mat,cantAlumn,nuevaCant,rep);   //agrego a los repitentes   
        contarAlumnosMatriz(nuevaCant,mat);                     //vuelvo a contar ahora con los repitentes
        agregarAlumnos(mat,nuevaCant,ingre,rep);                //agrego a los ingresantes           
        return mat;
    }

    public static void pasarAlumnos(alumno[][] lista, alumno[][] mat, int cant,int i, int[]rep) {
        //guarda en la nueva matriz a los alumnos que no se encuentren en la lista de desaprobados 
        int aux=0,j=0;
        boolean encontrado,guardado;
        while(aux<cant){
            encontrado=(esRepitente(rep,lista[i][aux].getLegajo()));
            if(!encontrado){
                lista[i][aux].aumentarGrado();
                guardado=false;
                while(!guardado && j<mat[0].length){
                    if(mat[i+1][j]==null){
                        mat[i+1][j]=lista[i][aux]; 
                        guardado=true;
                    }
                    j++;
                }
            }
            aux++;
        }
    }
    
    public static void pasarUltimoGrado(alumno[][] lista, alumno[] egre, int cant,int[]rep) {
        //guarda los alumnos que pasaron de grado y se encontraban en 7mo en el arreglo de egresados
        int i=0,egresados;
        egresados=contarAlumnos(egre); //busco la primer posicion vacia de la lista de egresados
        boolean encontrado;
        while(i<cant){
            encontrado=(esRepitente(rep,lista[6][i].getLegajo()));  
            if(!encontrado){
                egre[egresados]=lista[6][i];
                egresados++;
            }
            i++;
        }
    }
    
    public static void guardarRepitentes(alumno[][] lista, alumno[][] mat, int[] cant,int[]cantNueva, int[] rep) {
        //guarda los repitentes en la nueva matriz en el grado que estaban
        int i,j,aux;
        boolean repi;
        for(i=0;i<lista.length;i++){
            
            for(j=0;j<cant[i];j++){
                aux=cantNueva[i];
                repi=esRepitente(rep,lista[i][j].getLegajo());
                if(repi && cantNueva[i]<30){
                    mat[i][aux]=lista[i][j];
                    aux++;
                    cantNueva[i]++;
                }
            }
        }
    }
    
    public static void agregarAlumnos(alumno[][] mat, int[] nuevaCant, alumno[] ingre,int[]rep) {
        //agrega alumnos de la lista de ingresantes a la nueva matriz
        int i;
        for(i=0;i<mat.length;i++){
            if(nuevaCant[i]<30){ //chequeo la cantidad de alumnos para ver si puedo cargar mas
                if(i==0){
                    agregarPrimerGrado(mat,nuevaCant[0],ingre,rep);
                    
                }else{
                    agregarOtroGrado(mat,nuevaCant[i],ingre,i,rep); //debo pasarle i ya que necesito saber la fila, le paso i-1 ya que grado 1=pos0
                }
            }
        }
    }
    
    public static void agregarPrimerGrado(alumno[][] mat, int cant, alumno[] ingre,int[]rep) {
        //agrega alumnos en la primer fila de la matriz hasta que no quede lugar
        int i=0; 
        while(cant<30 && i<ingre.length){ 
            if(ingre[i]!=null){
                if(ingre[i].getGrado()==1){
                    mat[0][cant]=ingre[i];
                    cant++;
                    if(ingre[i].getPromedio()<6){  //si el promedio del alumno que ingresa es <6 lo cargo en la lista de repitentes
                        guardarNuevoRepitente(ingre[i].getLegajo(),rep);  
                    }
                    ingre[i]=null;   //elimino al alumno cargado de la lista de ingresantes
                }
            }
            i++;
        }
    }
    
    public static void agregarOtroGrado(alumno[][] mat, int cant, alumno[] ingre, int i,int[]rep) {
        //agrega como maximo 3 alumnos si hay espacio en el grado
        int j=0,guardados=0;
        while(cant<30 && j<ingre.length && guardados<3){
            if(ingre[j]!=null){
                if(ingre[j].getGrado()==i+1){   //i+1 ya que si i=1 el grado es 2
                    mat[i][cant]=ingre[j];   
                    guardados++;
                    cant++;
                    if(ingre[j].getPromedio()<6){
                        guardarNuevoRepitente(ingre[j].getLegajo(),rep);
                    }
                    ingre[j]=null;
                }
            }
            j++;
        }
    }

    public static void guardarNuevoRepitente(int legajo, int[] rep) {
        //guarda un alumno en la lista de repitentes
        int i=0;
        boolean guardado=false;
        while(i<rep.length && !guardado){
            if(rep[i]==0){
                rep[i]=legajo;
                guardado=true;
            }
            i++;
        }
    }
    
    public static boolean esRepitente(int[] rep,int leg) {
        //busca el legajo del alumno en la lista de repitentes
        boolean es=false;
        int i=0;
        while(!es && i<rep.length){
            if(rep[i]==leg){
                es=true;
            }
            i++;
        }
        return es;
    }

   //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //BUSCAR UN ALUMNO
    public static int buscarAlumno(alumno[][] mat) {
        //modulo para buscar un alumno particular en la lista
        Scanner sc = new Scanner(System.in);
        boolean encontrado=false;
        int pos=-1,legajo,grado,i=0;
            System.out.println("Ingrese el legajo del alumno que desea ver");
            legajo= sc.nextInt();
            System.out.println("Ingrese el grado del alumno que desea ver");
            grado= sc.nextInt()-1;
            while(!encontrado && i<mat[0].length &&mat[grado][i]!=null){
                
                    if(mat[grado][i].getLegajo()==legajo){
                        encontrado=true;
                        pos=i;
                    }
                

                i++;
            }
            return pos;
    }
    
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //CALCULAR PROMEDIO
    public static void calcularPromedioGeneral(alumno[][] lista, double[] promedios, int grado) {
        //calcula el promedio de todos los grados de manera recursiva 
        promedios[grado]=0;
        if(grado<lista.length-1){
            calcularPromGrado(lista,promedios,0,grado);
            calcularPromedioGeneral(lista,promedios,grado+1);
        }else{
            calcularPromGrado(lista,promedios,0,grado);
        }
    }

    public static void calcularPromGrado(alumno[][] lista, double[] promedio, int cantAl,int grado) {
        //calcula el promedio de un grado en particular de manera recursiva y luego lo guarda en un arreglo de enteros
        if(lista[grado][cantAl]!=null){
            promedio[grado]+=lista[grado][cantAl].getPromedio();
            cantAl++;
            if(cantAl<lista[0].length){
                calcularPromGrado(lista,promedio,cantAl,grado);
            }
        }else{
            promedio[grado] = (promedio[grado] / cantAl);

            
        }
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //CARGAR UN ALUMNO
    public static void cargarNuevoAlumno(alumno[][] lista,int[]cantAlum, int grado) {
        //permite al usuario cargar un nuevo alumno
        Scanner sc = new Scanner(System.in);
        int legajo;
        double promedio;
        String apellido,nombre;
        System.out.println("Ingrese el legajo del alumno");
        legajo = sc.nextInt();
        System.out.println("Ingrese el apellido del alumno");
        apellido = sc.next();
        System.out.println("Ingrese el nombre del alumno");
        nombre = sc.next();
        System.out.println("Ingrese el promedio del alumno");
        promedio = sc.nextDouble();
        lista[grado][cantAlum[grado]]=new alumno (apellido,nombre,legajo,grado,promedio);
        cantAlum[grado]++;
    }
    
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //VACANTES
    public static int contarVacantes(alumno[][] mat, int grado) {
        //cuenta las vacantes totales de la escuela de forma recursiva
        int vacantesT=contarVacantesGrado(mat,grado,0);
        if(grado<mat.length-1){
            vacantesT+=contarVacantes(mat,grado+1);
        }
        return vacantesT;
    }
    
    public static int contarVacantesGrado(alumno[][] mat, int grado,int alum){
        //cuenta las vacantes de un grado de manera recursiva
        int vacantesG=0;
        if(mat[grado][alum]==null){
                vacantesG=vacantesG+1;
            }
        if(alum<mat[0].length-1){
            vacantesG+=contarVacantesGrado(mat,grado,alum+1);
        }
        return vacantesG;
    }
    
    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //ORDENAMIENTO
     public static void ordenarGradoSeleccion(alumno[] arr){
         //ordena un grado con el metodo de seleccion
            int i, j, iMin, n;
            boolean cambio = false;
            n = arr.length;
            for(i=0;i<=n-2;i++){
                iMin = i;
                for (j=i+1; j<= n-1;j++){
                    if(arr[j].ApeyNom().compareToIgnoreCase(arr[iMin].ApeyNom())<0 ){   //utilizo el propio del tipo ApeYNom que me devuelve concatenados el apellido y nombre del alumno
                        iMin=j;
                        cambio=true;
                    }
                }
                if(cambio=true){
                    intercambio(arr,i,iMin);
                    cambio=false;
                }
            }
        }

    public static void intercambio (alumno[] arr, int i, int j){
        //intercambia 2 posiciones de un arreglo
        alumno aux;
        aux = arr[i];
        arr[i] = arr[j];
        arr[j] = aux;
}

    public static void ordenarArregloBurbuja(alumno[] arr,int cant) {
        //ordena el arreglo de egresados con el metodo burbuja
         int i , j;
        for (i=0;i< cant-1;i++){
            for(j=0; j<=cant-i-2;j++){
                if (arr[j].getPromedio()<arr[j+1].getPromedio()){
                    intercambio(arr,j,j+1);
                }
            }
        }

    }

    public static void merge(alumno[] arr, int izq, int med, int der) {
        //ordena el arreglo con el metodo merge soft 
        int aux1,aux2,i,j,k;
        aux1 = med - izq + 1;
        aux2 = der - med;
        //creo los arreglos temporales
        alumno[] izquierdo = new alumno[aux1];
        alumno[] derecho = new alumno[aux2];
        for(i=0;i<aux1;++i){  //lleno el arreglo izquierdo
            izquierdo[i]=arr[izq+i];
        }
        for( j=0;j<aux2;++j){   //lleno el arreglo derecho
            derecho[j]=arr[med+1+j];
        }
        j=0;
        i=0; //indices iniciales de los arreglos aux
        k=izq;
        while(i<aux1 && j<aux2){   //combina los arreglos en el arreglo principal
            if(izquierdo[i].getPromedio() >= derecho[j].getPromedio()){  //comparo los promedios
                arr[k]=izquierdo[i];
                i++;
            }else{
                arr[k]=derecho[j];
                j++;
            }
            k++;
        }
        while(i<aux1){  //copia los elementos restantes
            arr[k]=izquierdo[i];
            i++;
            k++;
        }
        while(j<aux2){  //copia los elementos restantes
            arr[k]=derecho[j];
            j++;
            k++;
        }
    }

    public static void mergeSort(alumno[] arr, int izq, int der) {
        //se llama recursivamente con 2 mitades (izq y der)
        if (izq < der) {
            int medio = (izq + der) / 2;
            mergeSort(arr, izq, medio);
            mergeSort(arr, medio + 1, der);
            merge(arr, izq, medio, der);
        }
    }

    //--------------------------------------------------------------------------------------------------------------------------------------------------------------------------//
    //UTILIDADES VARIAS
    public static int contarAlumnos(alumno[] arr) {
        //modulo para contar la cantidad de alumnos de un arreglo
        int i=0,cant=0;
        for(i=0;i<arr.length;i++){
            if(arr[i]!=null){
                cant++;
            }
        }
        return cant;
    }
    
    public static void contarAlumnosMatriz(int[] cantAlumnos,alumno[][]mat) {
        //cuenta la cantidad de alumnos por grado y la guarda en un arreglo 
        int i,j;
        for(i=0;i<mat.length;i++){
            cantAlumnos[i]=0;
            for(j=0;j<mat[0].length;j++){
                if(mat[i][j]!=null){
                    cantAlumnos[i]++;
                }
            }
        }
    }

     public static void mostrarMatriz(alumno[][] mat,int[]cant) {
        //muestra los alumnos por grado
        int i,j;
        for(i=0;i<mat.length;i++){  
            System.out.println();
            for(j=0;j<cant[i];j++){
                    System.out.println(mat[i][j].toString());
            }
        }
    }

    public static void mostrarArreglo(alumno[] arr) {
        //muestra los alumnos almacenados en un arreglo
        int i=0;
        while(i<arr.length && arr[i]!=null){
            if(arr[i]!=null){
                System.out.println(arr[i].toString());
            }
            i++;
        }
    }

    public static void mostrarArregloEntero(int[] arr) {
        //muestra un arreglo de enteros
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println();
    }
    
    public static void mostrarArregloReales(double[] promedios) {
        //muestra un arreglo de numeros reales
        for(int i=0;i<promedios.length;i++){
            System.out.println("Promedio del grado "+ (i+1));
            System.out.println(promedios[i]);
        }
    }
    
    private static alumno[] llenarArreglo(alumno[] arr, int cant) {
        //llena un arreglo auxiliar de alumnos sin espacios nulos
        alumno[]egresa= new alumno[cant];
        for(int i=0;i<cant;i++){
            egresa[i]=arr[i];
        }
        return egresa;
    }
    
    public static alumno[] cargarGrado(alumno[][] lista, int[] cantAlumnos,int grado) {
        //extrae una fila de la matriz y la devuelve como arreglo
        alumno[] gra = new alumno[cantAlumnos[grado]];  //trabajo con la cantidad de alumnos por lo tanto nunca apunto a una posicion nula
        for(int i=0;i<cantAlumnos[grado];i++){
            gra[i]=lista[grado][i];
        }
        return gra;
    }
    
}
