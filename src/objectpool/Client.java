package objectpool;

public class Client {
    public static final ObjectPool<Bitmap> bitmapPool=new ObjectPool<>(()->new Bitmap("he"), 5);
    
    public static void main(String[] args ){
        Bitmap b1=bitmapPool.get();
        b1.setLocation("hh");
        bitmapPool.release(b1);
    }

}
