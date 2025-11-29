package Moves.SpecialMoves;
import ru.ifmo.se.pokemon.*;

public class FrostBreath extends SpecialMove {
    public FrostBreath(){
        super(Type.ICE,80,90); // поставил 80 вместо 40 тк FrostBreath вызывает 100% критический урон
    }
    @Override
    protected String describe(){
        return "Использует атаку FrostBreath: 100% критический удар";
    }
}
