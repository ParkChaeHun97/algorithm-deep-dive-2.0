package shortest_path.problem.BOJ_1916_최소비용_구하기;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());
        Graph graph = new Graph(N, M);
        graph.init(br);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        System.out.print(graph.dijkstra(s, e));
    }



    static class Graph {
        static int INF = Integer.MAX_VALUE / 2;
        List<List<int[]>> graph = new ArrayList<>();
        int[] dist;
        int N, M;

        public Graph(int n, int m) {
            N = n;
            M = m;
        }

        public void init(BufferedReader br) throws IOException {
            dist = new int[N + 1];
            for (int i = 0; i <= N; i++) {
                dist[i] = INF;
                graph.add(new ArrayList<>());
            }

            for( int i = 0; i < M; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());
                addEdge(a, b, w);
            }
        }


        public void addEdge(int a, int b, int w) {
            graph.get(a).add(new int[]{b, w});
        }

        public int dijkstra(int start, int end) {
            PriorityQueue<int[]> pq = new PriorityQueue<>( (a, b) -> Integer.compare(a[1], b[1]));
            dist[start] = 0;
            pq.offer(new int[]{start, 0});

            while (!pq.isEmpty()) {

                int[] poll = pq.poll();
                int node = poll[0];
                int d  = poll[1];

                if(dist[node] < d) continue;

                for (int[] edge : graph.get(node)) {
                    int next = edge[0];
                    int weight = edge[1];

                    if(dist[node] + weight < dist[next]) {
                        dist[next] = dist[node] + weight;
                        pq.offer(new int[]{next, dist[next]});
                    }
                }
            }

            return dist[end];
        }

    }




}

