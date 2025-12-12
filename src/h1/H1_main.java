package h1;

public class H1_main {
    public static void main(String[] args) {

        Bruch a = new Bruch(24, 0);
        a.shorten();
        System.out.println(a.zaehler + "/" + a.nenner); 

        Bruch b = new Bruch(8, 12);
        b.shorten();
        System.out.println(b.zaehler + "/" + b.nenner); 

        Bruch c = new Bruch(4, 3);
        c.shorten();
        System.out.println(c.zaehler + "/" + c.nenner);  

        Bruch x = new Bruch(5, 3);
        Bruch y = new Bruch(15, 9);
        System.out.println(x.hasSameValueAs(y)); 
    }
}
