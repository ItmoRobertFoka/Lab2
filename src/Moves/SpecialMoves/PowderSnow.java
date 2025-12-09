package Moves.SpecialMoves;
import ru.ifmo.se.pokemon.*;
public class PowderSnow extends SpecialMove{
    private boolean isFreezed = false;
    public PowderSnow(){
        super(Type.ICE,60,100);
    }
    @Override
    protected void applyOppEffects(Pokemon p){
        if (Math.random() <= 0.1){
            Effect.freeze(p);
            isFreezed = true;
        }
    }
    @Override
    protected String describe(){
        return "Использует атаку Powder Snow: цель заморожена? "+isFreezed;
    }
}
