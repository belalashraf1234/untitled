package prototype;

public class Swordman extends GameUnit

{
    private String state="idle";
    public void attact(){
        this.state="Attacking";
    }
    @Override
    public String toString(){
        return "Swordman" + state + "@" + getPosition().toString();
    }
    @Override
    protected void reset(){
        this.state="Idle";
    }


}
