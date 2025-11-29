package Pokemons;

import ru.ifmo.se.pokemon.*;
import Moves.PhysicalMoves.AerialAce;
import Moves.StatusMoves.WillOWisp;
import Moves.SpecialMoves.Psychic;

public class Misdreavus extends Pokemon{
    public Misdreavus(String name,int level){
        super(name,level);
        setType(Type.GHOST);
        setStats(60,60,60,85,85,85);
        addMove(new AerialAce());
        addMove(new WillOWisp());
        addMove(new Psychic());
    }
}
