package solids.OpenClosedPrinciple;

public class PhoneSubscripber extends Subscriber {
  

    public double calculateBill(){
        List<PhoneSessionHistory.PhoneSession> sessions=PhoneSessionHistory.getSession(subscribeId);
        long totalMinutes=sessions.stream().mapToLong(PhoneSessionHistory.PhoneSession::getMinutes).sum();
        long chargeableMinutes=totalMinutes-baseRate;
        if(chargeableMinutes>0){
            return baseRate+chargeableMinutes*0.1;
        }
        return baseRate;
        
    }


}
