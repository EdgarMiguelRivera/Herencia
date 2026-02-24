public class Hijo extends Papa{
    protected String escuela;
    protected String hobbies;

    public Hijo(String name,String trabajo,int edad,String escuela,String hobbies){
        super(name,trabajo,edad);

        this.escuela=escuela;
        this.hobbies=hobbies;
    }

    //Polimorfismo

    @Override
    public void saludar(){
        System.out.println("Hola soy el hijo");
        System.out.println("Nombre "+this.name);
        System.out.println("Edad "+this.edad);
        System.out.println("Trabajo "+this.trabajo);
        System.out.println("Escuela "+this.escuela);
        System.out.println("Hobbies "+this.hobbies);

    }
}