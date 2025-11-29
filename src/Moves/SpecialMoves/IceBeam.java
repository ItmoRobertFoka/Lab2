package Moves.SpecialMoves;
import ru.ifmo.se.pokemon.*;

public class IceBeam extends SpecialMove {
    private boolean isFreezed = false;
    public IceBeam(){
        super(Type.ICE,90,100);
    }
    @Override
    protected void applyOppEffects(Pokemon p){
        if (Math.random() <= 0.1) {
            Effect.freeze(p);
            isFreezed = true;
        }
    }
    @Override
    protected String describe(){
        return "Использует атаку Ice Beam: цель заморожена? " + isFreezed;
    }
}