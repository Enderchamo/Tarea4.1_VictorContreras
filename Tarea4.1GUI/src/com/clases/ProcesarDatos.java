
package com.clases;

/*Clase que permite procesar y almacenar datos básicos de un estudiante.
 *
 * @author Vicma
 */
public class ProcesarDatos {
    
     // Atributos privados de la clase
    private String Nombre;
    private String Apellido;
    private String Matrícula;
    private String Cuatrimenstre;
    
    
    
     /**
     * Constructor por defecto.
     * Inicializa todos los atributos como cadenas vacías.
     */
    public  ProcesarDatos(){
        
        this.Cuatrimenstre="";
        this.Matrícula="";
        this.Nombre="";
        this.Apellido="";
    }
   
    
     /**
     * Métodos SET: permiten asignar valores a los atributos
     */
    public void setCuatrimestre(String Cuatrimestre){

        this.Cuatrimenstre=Cuatrimestre;
    }
    
    public void setNombre(String Nombre){

         this.Nombre=Nombre;
    }
    
    public void setApellido(String Apellido){

         this.Apellido=Apellido;
    }
    
    public void setMatricula(String Matricula){

        this.Matrícula=Matricula;
    }
    
    /**
    * Métodos GET: deben devolver el atributo interno.
    */
    
    
    
    public String getCuatrimestre(String Cuatrimestre){

        return Cuatrimestre;
    }
    
     public String getNombre(String Nombre){

        return Nombre;
    }
    
    public String getMatricula(String Matricula){

        return Matricula;
    }
    
      public String getApellido(String Apellido){

        return Apellido;
    }
    
    /**
     * Método para capturar todos los datos a la vez.
     */
      
    public void capturarDatos(String Nombre,String Apellido,String Matricula,String Cuatrimestre){
    
        this.Cuatrimenstre=Cuatrimestre;
        this.Matrícula=Matricula;
        this.Nombre=Nombre;
        this.Apellido=Apellido;
    
    }
    
    
    /**
     * Método que devuelve los datos formateados en un solo String.
     */
    
    
    public  String presentarDatos(){
    
        return "Nombre:"+this.Nombre+"\nApellido:"+this.Apellido+"\nMatricula:"+this.Matrícula+"\nCuatrimestres:"+this.Cuatrimenstre;
    
    }
    
    
    
}
