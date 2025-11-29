package Moves.SpecialMoves;
import ru.ifmo.se.pokemon.*;
public class Psychic extends SpecialMove{
    private boolean defenceReduce = false;
    public Psychic(){
        super(Type.PSYCHIC,90,100);
    }
    @Override
    protected void applyOppEffects(Pokemon p){
        if (Math.random() <= 0.1){
            p.setMod(Stat.DEFENSE,-1);
            defenceReduce = true;
        }
    }
    @Override
    protected String describe(){
        return "Использует атаку Psychic: защита понижена? " + defenceReduce;
    }
}
