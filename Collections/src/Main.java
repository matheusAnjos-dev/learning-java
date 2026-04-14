import java.util.*;

public class Main {
    public static void main(String[] args) {

        //List : Cria uma lista que pode ser tanto dinamica ou estatica, dinica usa List<> lista = new ArrayList<>();

        List<String> list = new ArrayList<>();
        list.add("Matheus");
        list.add("Maria");
        list.add("Gustavo");
        list.add("Lucas");

        for(String l : list){
            System.out.println(l);
        }

        //Set funciona como uma lista mas não permite duplicatas
        System.out.println("---------------------------");
        Set<String> setString = new HashSet<>();
        setString.add("Matheus");
        setString.add("Matheus");
        setString.add("Maria");
        for(String s : setString){
            System.out.println(s);
        }

        //Map
        System.out.println("---------------------------");
        Map<String, String> map = new HashMap<>();
        map.put("name", "matheus");
        map.put("surname", "Dos Anjos");

        System.out.println(map.get("surname"));
        System.out.println("---------------------------");
        //Queue
        Queue<String> queue = new LinkedList<>();
        queue.add("Matheus");
        queue.add("Dos Anjos");
        System.out.println(queue);
        System.out.println(queue.poll());
        System.out.println(queue);
    }
}
