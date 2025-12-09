package Pokemons;

import ru.ifmo.se.pokemon.*;
import Moves.SpecialMoves.IceBeam;
import Moves.StatusMoves.Swagger;
import Moves.SpecialMoves.FrostBreath;
import Moves.SpecialMoves.PowderSnow;


public final class Articuno extends Pokemon{

    public Articuno(String name, int level){

        setType(Type.ICE,Type.FLYING);
        setStats(90,80,10,95,125,85);
        if (level >= 5) {
            this.addMove(new PowderSnow());
            if (level >= 45) {
                this.addMove(new IceBeam());
            }
        }

        this.addMove(new Swagger());
        this.addMove(new FrostBreath());


    }
}