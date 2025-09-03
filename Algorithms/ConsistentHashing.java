package Load_Balancer.Algorithms;

import Load_Balancer.Models.server;
import Load_Balancer.Models.request;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
public class ConsistentHashing implements Router {
    private final Map<server,List<Long>> nodePositions;
    private final ConcurrentSkipListMap<Long, server> serverMappings;
    private final Function<String, Long> hashFunction;
    private final int pointMultiplier;

    public ConsistentHashing(final Function<String, Long> hashFuction, final int pointMultiplier){
        if(pointMultiplier==0){
            throw new IllegalArgumentException();
        }
        this.pointMultiplier=pointMultiplier;
        this.hashFunction=hashFuction;
        this.nodePositions= new ConcurrentHashMap<>();
        this.serverMappings= new ConcurrentSkipListMap<>();
    }

    public void addNode(server node){
        nodePositions.put(node, new CopyOnWriteArrayList<>());
        for (int i = 0; i < pointMultiplier; i++) {
            for (int j = 0; j < node.getCap(); j++) {
                final var point = hashFunction.apply((i * pointMultiplier + j) + node.getID());
                nodePositions.get(node).add(point);
                serverMappings.put(point, node);
            }
        }
    }
    public void removeNode(server node) {
        for (final Long point : nodePositions.remove(node)) {
            serverMappings.remove(point);
        }
    }

    public server getAssignedNode(request Request) {
        final var key = hashFunction.apply(Request.getid());
        final var entry = serverMappings.higherEntry(key);
        if (entry == null) {
            return serverMappings.firstEntry().getValue();
        } else {
            return entry.getValue();
        }
    }

}
