import java.util.Scanner;

public class JinaUser {
    public static void main(String[] args) {

        // Kuunda Scanner kwa ajili ya kupokea input
        Scanner input = new Scanner(System.in);

        // Kumwomba user aingize jina
        System.out.print("Ingiza jina lako: ");

        // Kupokea jina
        String jina = input.nextLine();

        // Kuchapisha jina
        System.out.println("Karibu " + jina);

        // Kufunga Scanner
        input.close();
    }
}