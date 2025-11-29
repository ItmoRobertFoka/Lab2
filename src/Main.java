import Pokemons.*;
import ru.ifmo.se.pokemon.*;
public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Pokemon p1 = new Articuno("Articuno", 1);
        Pokemon p2 = new Misdreavus("Misdreavus", 1);
        Pokemon p3 = new Mismagius("Mismagius", 1);
        Pokemon p4 = new Litwick("Litwick", 1);
        Pokemon p5 = new Lampent("Lampent", 1);
        Pokemon p6 = new Chandelure("Chandelure", 1);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);
        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);
        b.go();
    }
}