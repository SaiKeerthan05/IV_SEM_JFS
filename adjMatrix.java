
public class adjMatrix{
    public static void main(String[] args) {
        int[][] adj=new int[5][5];
        
        adj[0][0]=0;
        adj[0][1]=1;
        adj[0][2]=1;
        adj[0][3]=0;
        adj[0][4]=1;

        adj[1][0]=0;
        adj[1][1]=0;
        adj[1][2]=0;
        adj[1][3]=1;
        adj[1][4]=0;

        adj[2][0]=0;
        adj[2][1]=0;
        adj[2][2]=0;
        adj[2][3]=1;
        adj[2][4]=1;

        adj[3][0]=0;
        adj[3][1]=0;
        adj[3][2]=0;
        adj[3][3]=0;
        adj[3][4]=0;

        adj[4][0]=0;
        adj[4][1]=0;
        adj[4][2]=0;
        adj[4][3]=0;
        adj[4][4]=0;
        int zero_ctr=0;
        int sink_ctr=0;
        for(int i=0;i<adj.length;i++){
            zero_ctr=0;
            for(int j=0;j<adj.length;j++){
                if(adj[i][j]==0){
                    zero_ctr++;
                }       
            }
            if(zero_ctr==adj.length){
                System.out.println("Sink node = "+(char)(65+i));
                sink_ctr++;
            }
        } 
        System.out.println("Number of sink nodes = "+sink_ctr);
    }
}