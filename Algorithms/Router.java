package Load_Balancer.Algorithms;

import Load_Balancer.Models.server;
import Load_Balancer.Models.request;
public interface Router {

    void addserver(server Server);

    void removeserver(server Server);

    server getAssignedserver(request req);
    
}
