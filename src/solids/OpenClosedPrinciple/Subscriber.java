package solids.OpenClosedPrinciple;

public abstract class Subscriber {
    private Long subscribeId;
    private String Address;
    private Long PhoneNumber;
    private int baseRate;
    public long getSubscribeId(){
        return subscribeId;
    }
    public void setSubscribeId(Long subscribeId){
        this.subscribeId=subscribeId;
    }
    public String getAddress(){
        return Address;
    }
    public void setAddress(String address){
        Address=address;
    }
    public Long getPhoneNumber(){
        return PhoneNumber;
    }
    public void setPhoneNumber(Long phoneNumber){
        PhoneNumber=phoneNumber;
    }
    public int getBaseRate(){
        return baseRate;
    }
    public void setBaseRate(int baseRate){
        this.baseRate=baseRate;
    }
    public abstract double calculateBill();

}
