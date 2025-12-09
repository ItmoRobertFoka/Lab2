package Moves.StatusMoves;
import ru.ifmo.se.pokemon.*;
public class WillOWisp extends StatusMove{
    private boolean isBurn = false;
    public WillOWisp(){
        super(Type.FIRE,0,75);
    }
    protected void applyOppEffects(Pokemon p){
        if (Math.random() <= 0.75) {
            Effect.burn(p);
            isBurn = true;
        }
    }
    protected String describe(){
        return "Использует атаку Will-O-Wisp: цель горит?  " + isBurn;
    }
}
