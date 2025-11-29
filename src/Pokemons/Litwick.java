package Pokemons;

import ru.ifmo.se.pokemon.*;
import Moves.SpecialMoves.Psychic;
import Moves.SpecialMoves.EnergyBall;

public class Litwick extends Pokemon{
    public Litwick(String name, int level){
        super(name,level);
        setType(Type.GHOST,Type.FIRE);
        setStats(50,30,55,65,55,20);
        this.addMove(new Psychic());
        this.addMove(new EnergyBall());
    }
}
