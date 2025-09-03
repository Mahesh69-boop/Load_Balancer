package Load_Balancer.Models;

import java.util.Objects;
public class server {
    private final String Serverid;
    private final int weight;
    private final String ipAddress;

    public server(String serverid, String ipAddress){
        this.Serverid=serverid;
        this.ipAddress=ipAddress;
        this.weight=1;
    }

    public server(String serverid, String ipAddres, int capacity){
        this.Serverid= serverid;
        this.ipAddress=ipAddres;
        this.weight=capacity;
    }

    public String getIP(){
        return ipAddress;
    }
    public String getID(){
        return Serverid;
    }
    public int getCap(){
        return weight;
    }
    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(o==null || getClass() !=o.getClass()) return false;
        server Server = (server)o;
        return Serverid.equals(Server.Serverid);
    }

    @Override
    public int hashCode(){
        return Objects.hash(Serverid);
    }


}
