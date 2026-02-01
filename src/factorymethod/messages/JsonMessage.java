package factorymethod.messages;

public class JsonMessage extends Message {
    @Override
    public String getContent(){
        return  "{\"Json]\":[]}";
    }
}
