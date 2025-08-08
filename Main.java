import java.util.*;
public class Main {
    public static void main(String[] args) {
        //Question 1     Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //int total=n;
        int k=sc.nextInt();
        int j=sc.nextInt();
        int m=sc.nextInt();
        int p=sc.nextInt();
        int val=m/k+p/j;
        if(val<=n) System.out.println(m/k+p/j);
        else System.out.println("Invalid Input");
        //Question 2
        int V = 5;
        List<List<int[]>> g = new ArrayList<>();
        for(int i =0; i<V; i++){
            g.add(new ArrayList<>());
        }

        g.get(0).add( new int[] {1,2});
        g.get(0).add(new int[]{2,3});
        g.get(2).add(new int[]{0,3});
        g.get(1).add(new int[]{0,2});
        g.get(1).add(new int[] {2,1});
        g.get(2).add(new int[]{1,2});
        g.get(1).add(new int[]{3,4});
        g.get(3).add(new int[]{1,4});
        g.get(2).add(new int[]{3,5});
        g.get(3).add(new int[]{2,5});
        g.get(2).add(new int[]{4,6});
        g.get(4).add(new int[]{2,6});
        g.get(3).add(new int[]{4,7});
        g.get(4).add(new int[]{3,7});


        prim(g,V);
        List<List<Character>> list=new ArrayList<>();
        int Ver=sc.nextInt();
        int edges=sc.nextInt();
        for(int i=0;i<Ver;i++) list.add(new ArrayList<>());
        char start='A';
        for(int i=0;i<edges;i++){
            char ch=sc.next().charAt(0);
            char c=sc.next().charAt(0);
            if(i==0) start=ch;
            list.get(ch-start).add(c);
            list.get(c-start).add(ch);
        }
        bfs(Ver,list,start);
    }

    static class Pair{
        int v,p,w;

        Pair(int v, int p, int w){
            this.v = v;
            this.p = p;
            this.w = w;
        }

    }
    static void prim(List<List<int[]>> g, int V){
        boolean[] visited = new boolean[V];
        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(a->a.w));
        pq.offer(new Pair(0,-1,0));
        int sum = 0;

        while(!pq.isEmpty()){
            Pair current = pq.poll();
            if(visited[current.v])
                continue;
            visited[current.v] = true;
            if(current.p!=-1){
                System.out.println((char)(current.p+65) +" - "+ (char)(current.v+65) + " with cost " + current.w+"  ");
                sum += current.w;
            }
            for(int[] neigh : g.get(current.v)) {

                if (!visited[neigh[0]]) {
                    pq.offer(new Pair(neigh[0], current.v, neigh[1]));
                }
            }

        }
        System.out.println("Total cost of MST:"+sum);
    }
    //Question 3
    static void bfs(int V,List<List<Character>> list,char start){
        boolean visited[]=new boolean[V];
        Queue<Character> q=new LinkedList<>();
        q.add(start);
        visited[0]=true;
        while(!q.isEmpty()){
            char curr=q.remove();
            System.out.print(curr+", ");
            for(char neigh:list.get(curr-start)){
                if(!visited[neigh-start]){
                    q.add(neigh);
                    visited[neigh-start]=true;
                }
            }
        }
    }
}
