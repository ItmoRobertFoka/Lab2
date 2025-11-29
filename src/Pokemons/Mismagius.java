package Pokemons;

import Moves.SpecialMoves.EnergyBall;
import ru.ifmo.se.pokemon.*;

public final class Mismagius extends Misdreavus{
    public Mismagius(String name, int level){
        super(name,level);
        setType(Type.GHOST);
        setStats(60,60,60,105,105,105);
        this.addMove(new EnergyBall());
    }
}
