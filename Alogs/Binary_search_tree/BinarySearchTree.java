package Alogs.Binary_search_tree;

public class BinarySearchTree<T> {
    private Node<T> root;

    public BinarySearchTree() {
        root = null;
    }
    public boolean isEmpty() {
        return root == null;
    }

    public void insert(T value) {
        root = insertRec(root, value);
    }

    private Node<T> insertRec(Node<T> current, T value) {
        if (current == null) {
            return new Node<>(value);
        }
        if (!current.value.equals(value)) {
            if (current.left == null) {
                current.left = new Node<>(value);
            } else if (current.right == null) {
                current.right = new Node<>(value);
            } else {
                current.left = insertRec(current.left, value);
            }
        }
        return current;
    }

    public void delete(T value) {
        root = deleteRec(root, value);
    }

    private Node<T> deleteRec(Node<T> current, T value) {
        if (current == null) return null;

        if (current.value.equals(value)) {
            if (current.left == null) return current.right;
            if (current.right == null) return current.left;

            T smallestValue = findMin(current.right);
            current.value = smallestValue;
            current.right = deleteRec(current.right, smallestValue);
        } else {
            current.left = deleteRec(current.left, value);
            current.right = deleteRec(current.right, value);
        }
        return current;
    }

    private T findMin(Node<T> current) {
        while (current.left != null) {
            current = current.left;
        }
        return current.value;
    }

    public String toString() {
        return toStringRec(root).trim();
    }

    private String toStringRec(Node current) {
        if (current == null) return "";
        String result = "";
        result += toStringRec(current.left); 
        result += current.value + " ";
        result += toStringRec(current.right); 
        return result;
    }
}
