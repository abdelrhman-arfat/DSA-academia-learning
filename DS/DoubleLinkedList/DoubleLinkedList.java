package DS.DoubleLinkedList;

public class DoubleLinkedList<T> {

      Node<T> head;
      Node<T> tail;
      int size;

    /**
     * Inserts a new node at the end of the doubly linked list.
     *
     * Cases:
     * 1) If the list is empty:
     *    head → newNode
     *    tail → newNode
     *
     * 2) If the list is not empty:
     *    tail.next → newNode
     *    newNode.prev → tail
     *    tail → newNode (move tail to the new last node)
     * Example:
     *   Before: A <-> B <-> C
     *   Insert(D):
     *       C.next = D
     *       D.prev = C
     *       tail = D
     * Result: A <-> B <-> C <-> D
     */
      public void insert(T value){
        Node<T> newNode = new Node<T>(value);
        if(isEmpty()){
          head = newNode;
          tail = newNode;
        }else {
          tail.next = newNode;
          newNode.prev = tail;
          tail = newNode;
        }
        size++;
      }

    /**
     * Deletes the first node that contains the given value.
     *
     * How it works:
     * 1) If the list is empty → nothing to delete.
     *
     * 2) If the value is at the head:
     *      - Move head to head.next
     *      - If the list still has nodes → set head.prev = null
     *      - If the list becomes empty → tail = null
     *
     * 3) If the value is at the tail:
     *      - Move tail to tail.prev
     *      - Set tail.next = null
     *
     * 4) If the value is in the middle:
     *      - Connect current.prev.next to current.next
     *      - Connect current.next.prev to current.prev
     *
     * After removing the node, the size of the list is decreased by 1.
     */
    public void delete(T value) {
        if (isEmpty()) return;

        Node<T> current = head;

        while (current != null && !current.value.equals(value)) {
            current = current.next;
        }

        if (current == null) return;

        if (current == head) {
            head = head.next;
            if (head != null) {
              head.prev = null;
            } else {
              tail = null; 
            }
          } 

        else if (current == tail) {
            tail = tail.prev;
            tail.next = null;
        }

        else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }

        size--;
    }

    public boolean isEmpty(){
      return head == null;
    }

    public String toString(){
      String result = "";
      Node<T> current = head;
      while(current != null){
        result += current.value + " ";
        current = current.next;
      }
      return result;
    }

}
