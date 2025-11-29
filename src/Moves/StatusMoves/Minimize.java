package Moves.StatusMoves;
import ru.ifmo.se.pokemon.*;
public class Minimize extends StatusMove{
    public Minimize(){
        super(Type.NORMAL,0,1);
    }
    @Override
    protected void applySelfEffects(Pokemon p){
        p.setMod(Stat.EVASION,+2);
    }
    @Override
    protected String describe(){
        return "Использует атаку Minimize: повышает уклонение покемона на 2";
    }
}
