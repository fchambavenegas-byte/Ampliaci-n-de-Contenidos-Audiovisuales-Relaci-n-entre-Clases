import java.util.ArrayList;
import java.util.List;

public class Facebook extends ContenidoAudiovisual {
    private String nombrePagina;
    private int compartidos;
    private List<Actor> colaboradores; 

    public Facebook(String titulo, int duracionEnMinutos, String genero, String nombrePagina, int compartidos) {
        // Pasa los datos a ContenidoAudiovisual
        super(titulo, duracionEnMinutos, genero); 
        this.nombrePagina = nombrePagina;
        this.compartidos = compartidos;
        this.colaboradores = new ArrayList<>();
    }

    public void agregarColaborador(Actor actor) {
        this.colaboradores.add(actor);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de Facebook [ID: " + getId() + "]");
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Página: " + nombrePagina);
        System.out.println("Compartidos: " + compartidos);
        System.out.println("Colaboradores registrados: " + colaboradores.size());
        for (Actor a : colaboradores) {
            System.out.println("- Actor: " + a.getNombre());
        }
        System.out.println("-------------------------------");
    }
}