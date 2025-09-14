import java.util.ArrayDeque;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<String> documentos= new ArrayDeque<>();
        documentos.offer("Documento1");
        documentos.offer("Documento2");
        documentos.offer("Documento3");

        System.out.println(documentos.poll());
       
        documentos.offer("Documento4");
        
        for (String a : documentos) {
            System.out.println(a);
        }
         
    }
}
