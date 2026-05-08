
class LList {
  private LNode head, tail;

  public LList() {
      head = null;
      tail = null;
  }

  // adds a new node to the very front of the list
  public void add(int n){
    LNode tmp = new LNode(null,n, head);
    if (head != null) {
        head.setPrevious(tmp);
    }

    else {
        tail = tmp;
    }
    head = tmp; 
  }
  // push adds a value to the front
  public void push(int n) {
      // create a new node connected to old head
      LNode tmp = new LNode(null, n, head);

      // if stack already has values
      if (head != null) {
          // old head  back to new node
          head.setPrevious(tmp);
      }
      // if stack was empty
      else {

          // first node is also tail
          tail = tmp;
      }

      // new node = head
      head = tmp;
  }
  // pop removes the top/front value from the stack
  public int pop() {
    // save value before deleting node
    int poppedNum = head.getVal();
    // move head to next node
    head = head.getNext();
    // if list still has nodes
    if (head != null) {
        // remove backwards arrow to deleted node
        head.setPrevious(null);
    }
    // if list became empty
    else {

        tail = null;
    }
    // return removed value
    return poppedNum;
  }
  // enqueue adds a value to the back of the queue
  public void enqueue(int n) {
      // create node connected to old tail
      LNode tmp = new LNode(tail, n, null);
      // if queue already has nodes
      if (tail != null) {
          // old tail points to new node
          tail.setNext(tmp);
      }
      // if queue was empty
      else {
          // first node is also head
          head = tmp;
      }
      // move tail to new last node
      tail = tmp;
  }
  // dequeue removes the first value from the queue
  public int dequeue() {
      // save value before deleting
      int n = head.getVal();
      // move head forward
      head = head.getNext();
      // if list still has nodes
      if (head != null) {
          // remove backwards connection
          head.setPrevious(null);
      }
      // if list became empty
      else {


          tail = null;
      }
      // return removed value
      return n;
  }

  // removes the last node in the list
  public void deleteTail() {
      // move tail backwards
      tail = tail.getPrevious();

      // if list still has nodes
      if (tail != null) {

          // remove old tail connection
          tail.setNext(null);
      }
      // if list became empty
      else {
          head = null;
      }
  }

  

  // deletes one specific node
  public void delete(LNode tmp) {

      LNode previous = tmp.getPrevious();

      LNode next = tmp.getNext();
      // if deleting first node
      if (head == tmp) {

          dequeue();
      }
      // if deleting last node
      else if (tail == tmp) {

          deleteTail();
      }
      // deleting middle node
      else {
          // connect previous node to next node
          previous.setNext(next);

          // connect next node back to previous
          if (next != null) {
              next.setPrevious(previous);
          }
      }
  }
  // removes first node with matching value
  public void delete(int n) {
      // start searching from front
      LNode tmp = head;
      // move through list
      while (tmp != null) {
          // if value matches
          if (tmp.getVal() == n) {

              // delete matching node
              delete(tmp);
              break;
          }

          // move forward
          tmp = tmp.getNext();
      }
  }
  // deletes node at a certain position
  public void deleteAt(int position) {
      // start from front
      LNode tmp = head;
      if (tmp != null) {
          // move to correct position
          for (int i = 0; i < position; i++) {
            tmp = tmp.getNext();
          }
          // delete node at that position
          delete(tmp);
      }
  }
  // removes repeated numbers
  public void removeDuplicates() {
      // first pointer
      LNode tmp = head;
      // go through whole list
      while (tmp != null && tmp.getNext() != null) {
          // value currently being checked
          int currentValue = tmp.getVal();
          // second pointer checks rest of list
          LNode tmp2 = tmp;
          while (tmp2.getNext() != null) {
              // if duplicate found
              if (tmp2.getNext().getVal() == currentValue) {
                  // skip over duplicate node
                  tmp2.setNext(tmp2.getNext().getNext());
              }
              else {
                  // move second pointer forward
                  tmp2 = tmp2.getNext();
              }
          }
          // move first pointer forward
          tmp = tmp.getNext();
      }
  }
  // inserts number into the correct sorted spot
  public void sortedInsert(int n) {
        // create new node
        LNode tmp = new LNode(null, n, null);
        if (head == null || head.getVal() <= n) {
            // connect new node to old head
            tmp.setNext(head);
            if (head != null) {
                // old head points back to new node
                head.setPrevious(tmp);
            }
            else {
                // if list empty
                tail = tmp;
            }
            // move head to new node
            head = tmp;
            return;
        }
        // start lookign from head
        LNode tmp2 = head;
        // find correct spot
        while (tmp2.getNext() != null && tmp2.getNext().getVal() > n) {
            tmp2 = tmp2.getNext();
        }

        // connect new node into list
        tmp.setNext(tmp2.getNext());

        if (tmp2.getNext() != null) {
            tmp2.getNext().setPrevious(tmp);
        }

        else {
            // if inserted at end
            tail = tmp;
        }
        // previous node points to new node
        tmp2.setNext(tmp);
        // new node points back to previous node
        tmp.setPrevious(tmp2);
  }
  // reverses the linked list
  public void reverse() {
    // current node being worked on
    LNode current = head;
    // tracks previous node
    LNode prev = null;
    // tracks next node
    LNode next = null;
    // old head becomes new tail
    tail = head; 
    while (current != null) {
        // save next node before changing arrows
        next = current.getNext();
        // flip next arrow backwards
        current.setNext(prev);
        // flip previous arrow forwards
        current.setPrevious(next);
        // move pointers forward
        prev = current;
        current = next;
    }
    // old tail becomes new head
    head = prev; 
 }
 // creates a copy of the linked list
  public LList clone() {
    // make new empty list
    LList newList = new LList();
    // start from the back
    LNode tmp = tail;
    while (tmp != null) {
        // copy values into new list
        newList.push(tmp.getVal());

        // move backwards
        tmp = tmp.getPrevious();
    }

    // return copied list
    return newList;
  }





@Override
  public String toString() {
      LNode tmp = head;
      StringBuilder ans = new StringBuilder();
      while (tmp != null) {
        ans.append(tmp.getVal()); 
        if (tmp.getNext() != null) {
            ans.append(", ");  
        }
        tmp = tmp.getNext();  
      }
      return "[" + ans.toString() + "]";
  }
}