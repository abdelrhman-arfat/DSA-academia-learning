package Alogs.Binary_search_tree;

public class Main {
  
  public static void main(String[] args) {
    BinarySearchTree<Integer> bst = new BinarySearchTree<>();

    bst.insert(50);
    bst.insert(30);
    bst.insert(70);
    bst.insert(20);
    bst.insert(40);
    bst.insert(60);
    bst.insert(80);
    System.out.println(bst.toString());

    bst.delete(20);
    System.out.println(bst.toString());

    bst.delete(30);
    System.out.println(bst.toString());

    bst.delete(50);
    System.out.println(bst.toString());
  }
  
}