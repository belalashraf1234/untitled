package solids.Liskove_Substitutaion_principle;

public class Square extends Rectangle {
    private int side;
    public Square(int side) {
        super(side, side);
        this.side = side;
    }
    public int getSide() {
        return side;
    }
    public void setSide(int side) {
        this.side = side;
    }
    public int getArea(){
        return side*side;
    }
   


}
