package Load_Balancer.Algorithms;
import Load_Balancer.Models.server;
import Load_Balancer.Models.request;

import java.util.ArrayList;
import java.util.List;

public class WeightedRoundRobin implements Router{

     private final List<server> Server;
     private int assignto;
     private int CurrentserverAssignment;
     private final Object lock;

     public WeightedRoundRobin(){
        this.Server= new ArrayList<>();
        this.assignto=0;
        this.lock = new Object();

     }
     public void addserver(server node){
        synchronized(this.lock){
            Server.add(node);
        }
     }
     public void removeserver(server node){
        synchronized(this.lock){
            Server.remove(node);
            assignto--;
            CurrentserverAssignment=0;
        }
     }
     public server getAssignedNode(request Request){
        synchronized(this.lock){
            assignto =(assignto+ Server.size())% Server.size();
            final var currentNode = Server.get(assignto);
            CurrentserverAssignment++;
            if(CurrentserverAssignment == currentNode.getCap()){
                assignto++;
                CurrentserverAssignment=0;
            }
            return currentNode;

        }

     }
}