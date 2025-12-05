package DS.DoubleLinkedList;


public class Main {
  public static void main(String[] args) {
    DoubleLinkedList<Integer> list = new DoubleLinkedList<>();
    list.insert(1);
    list.insert(2);
    list.insert(3);
    System.out.println(list); // 1 2 3

    list.delete(2);
    System.out.println(list); // 1 3

    list.delete(1);
    System.out.println(list); // 3

    list.delete(3);
    System.out.println(list); 
}
}
