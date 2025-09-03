package Load_Balancer.Models;
 import Load_Balancer.Algorithms.Router;
public class service {
    private final Router router;
    private final String id;
    private final String[] methods;

    public service(String id, Router router, String[] methods){
        this.router=router;
        this.id=id;
        this.methods=methods;
    }

    public Router getrouter(){
        return router;
    }

    public String getid(){
        return id;
    }
    public String[] getmethods(){
        return methods;
    }
    
}
