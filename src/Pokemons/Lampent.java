package Pokemons;

import ru.ifmo.se.pokemon.*;
import Moves.StatusMoves.Minimize;

public class Lampent extends Litwick{
    public Lampent(String name, int level){
        super(name,level);
        setType(Type.GHOST,Type.FIRE);
        setStats(60,40,60,95,60,55);
        this.addMove(new Minimize());
    }
}
