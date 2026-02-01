package solids.OpenClosedPrinciple;

public class ISPSubscriper extends Subscriber {
  
    private long FreeUsage;
    
    
    public double calculateBill(){
        List<IternetSessionHistory.InternetSession> sessions=InternetSessionHistory.getCurrentSession(subscribeId);
        long totalData=sessions.stream().mapToLong(IternetSessionHistory.InternetSession::getDataUsed).sum();
        long chargeableData=totalData-FreeUsage;
        if(chargeableData>0){
            return baseRate+chargeableData*0.1;
        }
        return baseRate;
   
   
    }


}
