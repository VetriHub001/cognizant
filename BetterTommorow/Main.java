package BetterTommorow;

import java.util.*;

public class Main {

    public List<Integer> bfs(int N, ArrayList<ArrayList<Integer>> adj){
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> que = new LinkedList<>();
        
        boolean visited[] = new boolean[N+1];
        que.add(1);
        visited[1] = true;

        while(!que.isEmpty()){
            int node = que.poll();
            ans.add(node);
            for(int eachnode : adj.get(node)){
                if(!visited[eachnode]){
                    visited[eachnode] = true;
                    que.offer(eachnode);
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Main m = new Main();
        int N = 5; // number of nodes
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        
        // Initialize adjacency list
        for (int i = 0; i <= N; i++) {
            adj.add(new ArrayList<>());
        }
        // Add edges
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(4);
        adj.get(2).add(5);
        
        List<Integer> result = m.bfs(N, adj);
        System.out.println("BFS traversal: " + result);
    }
}
