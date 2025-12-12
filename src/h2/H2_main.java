package h2;

public class H2_main {

    public static void main(String[] args) {
        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
       	myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        myList.insertAfter(45,4);
        myList.findFirst(45);
        myList.delete(45);
        
        // Ausgabe:
        Node cur = myList.getFirst();
        while (cur != null) {
        	System.out.print(cur.value);       
        	cur = cur.next;
        	if (cur != null) System.out.print(",");
        }
        System.out.println();
    }
}