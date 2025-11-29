package Moves.PhysicalMoves;
import ru.ifmo.se.pokemon.*;
public class AerialAce extends PhysicalMove{
    public AerialAce(){
        super(Type.FLYING,60,100);
    }
    @Override
    protected String describe(){
        return "Использует атаку Aerial Ace: наносит урон 60, не промахиваясь";
    }
}
