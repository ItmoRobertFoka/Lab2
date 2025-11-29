package Moves.SpecialMoves;
import ru.ifmo.se.pokemon.*;
public class EnergyBall extends SpecialMove{
    private boolean defenceReduce = false;
    public EnergyBall(){
        super(Type.GRASS,80,100);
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
        return "Использует атаку Energy Ball: снижает защиту? " + defenceReduce;
    }
}
