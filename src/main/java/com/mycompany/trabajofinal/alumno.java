package com.mycompany.trabajofinal;
public class alumno {
    private String apellido,nombre;
    private int legajo,grado;
    double promedio;
    
    public alumno(int leg){
        legajo=leg;
        apellido="";
        nombre="";
        grado=0;
        promedio=0;
    }
    public alumno(String ape,String nom,int leg,int grad,double prom){
        apellido=ape;
        nombre=nom;
        legajo=leg;
        grado=grad;
        promedio=prom;
    }
    public String getNombre(){
        return this.nombre;
    }
    public String getApellido(){
        return this.apellido;
    }
    public int getLegajo(){
        return this.legajo;
    }
    public int getGrado(){
        return this.grado;
    }
    public double getPromedio(){
        return this.promedio;
    }
    public void setNombre(String n){
        nombre=n;
    }
    public void setApellido(String ap){
        apellido=ap;
    }
    public void setPromedio(double prom){
        promedio=prom;
    }
    public void setGrado(int gr){
        grado=gr;
    }
    public void aumentarGrado(){
        this.grado=this.grado+1;
    }
    public boolean equals(alumno al){  //considero el legajo como clave primaria por lo tanto es unico para cada alumno
        return this.legajo==al.legajo; //y solo necesito comparar el legajo entre 2 alumnos
    }
    public String toString(){
        return " "+apellido+" "+nombre+" "+legajo+" "+grado+" "+promedio;
    }
    public String mostrarEgresado(){  
        return " "+apellido+" "+nombre+" "+legajo;
    }
    public String ApeyNom(){   
        return apellido+" "+nombre;
    }
    
}
