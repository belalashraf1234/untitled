package prototype;

public class General extends GameUnit {
    private String state="idle";

    public void boostMorale(){
        state="boostMorale";
    }
    public String toString(){
        return "General" + state + "@" + getPosition().toString();

    }
    @Override
    public GameUnit clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Not implemented yet");

    }
    @Override
    protected void reset(){
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
