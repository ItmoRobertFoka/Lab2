package Pokemons;

import ru.ifmo.se.pokemon.*;
import Moves.StatusMoves.Rest;


public final class Chandelure extends Lampent{
    public Chandelure(String name, int level){
        super(name,level);
        setType(Type.GHOST,Type.FIRE);
        setStats(90,55,90,145,90,80);
        this.addMove(new Rest());
    }
}
