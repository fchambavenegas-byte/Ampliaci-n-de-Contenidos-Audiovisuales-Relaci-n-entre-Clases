/**
 * Class Documental
 */


public class Documental extends ContenidoAudiovisual {
	private String tema;
    private Investigador investigador; 

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    public void setInvestigador(Investigador investigador) {
        this.investigador = investigador;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Documental:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + tema);
        
     
        if (investigador != null) {
        	System.out.println("Investigador a cargo: " + investigador.getNombre());
        } else {
            System.out.println("Investigador: No asignado.");
        }
        System.out.println();
        System.out.println();
    } 
} 