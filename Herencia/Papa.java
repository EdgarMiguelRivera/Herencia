public class Papa{
    protected String name;
    protected String trabajo;
    protected int edad;

    public Papa (String name,String trabajo,int edad){
        this.name =name;
        this.trabajo =trabajo;
        this.edad =edad;
    }

    public void saludar (){
        System.out.println("Hola soy el papa");
        System.out.println("Nombre "+this.name);
        System.out.println("Edad "+this.edad);
        System.out.println("Trabajo "+this.trabajo);
    }
}

