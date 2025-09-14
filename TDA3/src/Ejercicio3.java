import java.util.Stack;

//Declarar variables y usar constructores
class Accione {
    int id;
    String accion;

    public Accione (int id, String accion) {
        this.id = id;
        this.accion = accion;
    }
    
    //ID
    //Recuerda con get sin void
    public int getId(){
        return id;
    }
    //set con void
    public void setId(int id) {
        this.id = id;
    }

    //Accion
    public String getAccion(){
        return accion;
    }
    public void setAccion(String accion) {
        this.accion = accion;
    }

    @Override //= a Sobreescribir
    public String toString() {
        return "Informacion: Id= " +id+ " Accion = " +accion;
    }
}

//------------------------------------------------
//Accione es la clase de arriba
//accion es la variable que voy a meter
//acci es la lista
//accio es la que coy a llamar para el for para que salga como lista
//------------------------------------------------

public class Ejercicio3 {
    public static void main (String []args) throws Exception  {
        Stack<Accione> acci = new Stack<> ();
        //Info que se mete al Stack (Creando variables)
        Accione accion1 = new Accione (1, "Escribir Titulo");
        Accione accion2 = new Accione (2, "Escribir Parrafo");
        Accione accion3 = new Accione (3, "Borar Parrafo");

        //push = Meter info que cree hace rato al stack 
        acci.push(accion1);
        acci.push(accion2);
        acci.push(accion3);

        //Mostrar info (Recordatorio: si se llama de otra Clase, poner primero clase, luego variable para pila : valores que quieres llamar)
        //luego el Sout con la variable para pila (NO LA QUE QUIERES LLAMAR, si no no funciona el for)
        System.out.println("----------------------------------");
        System.out.println("Hay: ");
        for (Accione accio : acci) {
            System.out.println(accio);
        }
        System.out.println("----------------------------------");
        System.out.println("Se borro: " + acci.pop()); //pop = Borrar
        System.out.println("----------------------------------");
        System.out.println("Se borrará " + acci.peek());//peek (no peak) = Ver hasta arriba
        System.out.println("----------------------------------");
        System.out.println("Quedan: ");
        for (Accione accio : acci) {
            System.out.println(accio);
        }
        System.out.println("----------------------------------");
    }
}