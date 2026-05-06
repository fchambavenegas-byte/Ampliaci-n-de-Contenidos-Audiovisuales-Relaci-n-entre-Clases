import java.util.ArrayList;
import java.util.List;

public class Instagram extends ContenidoAudiovisual {
    private String usuario;
    private int likes;
    private List<Actor> colaboradores; 

    public Instagram(String titulo, int duracionEnMinutos, String genero, String usuario, int likes) {
        // Esto es lo que DEBE coincidir con tu clase ContenidoAudiovisual
        super(titulo, duracionEnMinutos, genero); 
        this.usuario = usuario;
        this.likes = likes;
        this.colaboradores = new ArrayList<>();
    }

    public void agregarColaborador(Actor actor) {
        this.colaboradores.add(actor);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de Instagram [ID: " + getId() + "]");
        System.out.println("Título: " + getTitulo());
        System.out.println("Usuario: @" + usuario);
        System.out.println("Likes: " + likes);
        
        if (!colaboradores.isEmpty()) {
            System.out.println("Colaboradores:");
            for (Actor a : colaboradores) {
                System.out.println("- " + a.getNombre());
            }
        }
        System.out.println("-------------------------------");
    }
}