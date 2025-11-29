package Moves.StatusMoves;
import ru.ifmo.se.pokemon.*;
public class Rest extends StatusMove{
    public Rest(){
        super(Type.PSYCHIC,0,1);
    }
    @Override
    protected void applySelfEffects(Pokemon p){
        p.restore();
        Effect effect = new Effect();
        effect.turns(2).sleep(p);
    }
    @Override
    protected String describe(){
        return "Использует атаку Rest: восстанавливает свое здоровье и засыпает на 2 хода";
    }
}
