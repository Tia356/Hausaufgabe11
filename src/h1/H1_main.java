package h1;

public class H1_main {

	public static void main(String[] args) {
		//
	        Node e = new Node(null);
	        Node d = new Node(e);
	        Node c = new Node(d);
	        Node b = new Node(c);
	        Node a = new Node(b);

	        System.out.println(distance(a, a)); // 0
	        System.out.println(distance(a, b)); // 1
	        System.out.println(distance(a, d)); // 3
	        System.out.println(distance(b, e)); // 3
	    }

	public static int distance(Node x, Node y) {
        int dist = 0;
        Node current = x;

        while (current != null) {
            if (current == y) {
                return dist;
            }
            current = current.getNext(); 
            dist++;
        }

        return -1;  
	}

} 
