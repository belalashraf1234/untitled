package singleton;

public class EagerRegistery {

    private EagerRegistery(){

    }
    private static final EagerRegistery instance=new EagerRegistery();
    public static EagerRegistery getInstacne(){
        return instance;
    }

}
