package solids;

import solids.Liskove_Substitutaion_principle.Rectangle;

public class Main {
    public static void main(String[] args) {
        useRectangle(new Rectangle(10,20));
    }
    public static void useRectangle(Rectangle rectangle){
        rectangle.setWidth(10);
        rectangle.setHeight(20);
        int area=rectangle.getArea();
        assert rectangle.getHeight()==20:"hetight is not true";
        assert rectangle.getWidth()==10:"width is not true";
        assert area==200:"area is not true";
    }
}
