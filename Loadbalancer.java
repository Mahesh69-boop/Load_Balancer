package Load_Balancer;
import Load_Balancer.Models.server;
import Load_Balancer.Models.request;
import Load_Balancer.Models.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Loadbalancer {
    private final Map<String, service> services;
    private final Map<String, server> servers;

    public Loadbalancer() {
        this.services = new ConcurrentHashMap<>();
        this.servers = new ConcurrentHashMap<>();
    }

    public void register(service Service) {
        services.put(Service.getid(), Service);
    }

    public void addNode(String serviceId, server node) {
        servers.put(node.getID(), node);
        services.get(serviceId).getrouter().addserver(node);
    }

    public void removeNode(String serviceId, String nodeId) {
        services.get(serviceId).getrouter().removeserver(servers.remove(nodeId));
    }

    public server getHandler(request Request) {
        return services.get(Request.getserviceID()).getrouter().getAssignedserver(Request);
    }
}