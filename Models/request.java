package Load_Balancer.Models;

public class request {
    private final String id;
    private final String serviceID;
    private final String method;

    public request(String id, String serId, String Method){
        this.id=id;
        this.serviceID=serId;
        this.method=Method;
    }

    public String getid(){
        return id;
    }
    public String getserviceID(){
        return serviceID;
    }
    public String getmethod(){
        return method;
    }
}
