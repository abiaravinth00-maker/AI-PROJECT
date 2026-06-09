package set;

import java.util.LinkedList;
public class  WALL {
    public static void main(String[] args) {
        LinkedList<String> List =new LinkedList<>();
       List.addFirst("blacky");
        List.add("aravi");
        List.add("santo");
        List.add("abi");
        List.addLast("grow");
        List.remove("abi");
        List.add("abi");

        System.out.print(List);
        System.out.println(List.get(1));
    }
}

