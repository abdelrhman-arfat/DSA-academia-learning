package Alogs.Binary_search_tree;

class Node<T> {
    T value;
    Node<T> left;
    Node<T> right;

    public Node(T value) {
        this.value = value;
        left = null;
        right = null;
    }
}