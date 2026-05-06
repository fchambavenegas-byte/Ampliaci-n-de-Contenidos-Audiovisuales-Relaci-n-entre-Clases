public class Prueba {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN AUDIOVISUAL (ETAPA 5) ===");
        System.out.println("Hello from Eclipse!\n");

        Pelicula avatar = new Pelicula("Avatar", 125, "Accion", "20th Century Studios");
        SerieDeTV got = new SerieDeTV("Game of Thrones", 60, "Fantasy", "Drama Medieval");
        Documental cosmos = new Documental("Cosmos", 45, "Science", "Astronomy");
        Facebook postFb = new Facebook("Trailer Oficial", 3, "Promo", "CineLatam", 250);
        Instagram postIg = new Instagram("Detrás de cámaras", 1, "Blog", "Israel_Dev", 800);

        ContenidoAudiovisual[] contenidos = {avatar, got, cosmos, postFb, postIg};

        for (ContenidoAudiovisual c : contenidos) {
            c.mostrarDetalles();
            System.out.println("---------------------------------------");
        }
        System.out.println("✅ Ejecución finalizada con éxito.");
    }
}