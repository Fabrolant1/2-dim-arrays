package Codeforces.JazzhuundKinder;

public final class Kinderandcandies {
    
    public Queue<Kind> Kinderlager= new Queue<>();
    public int a = 0;

    public Kinderandcandies(){
        createchildrenandqueue();
        Candydistribution();
    }

    public void createchildrenandqueue(){
        int n = (int) (Math.random() * 80 + 6);
        a = (int) (Math.random() * 800000 + 80);
        for (int i = 0; i < n; i++) {
            int l = (int) (Math.random() * 80 + 6);
            int a = (int) (Math.random() * 80 + 6);
            Kind k = new Kind(i+1,a);
            Kinderlager.enqueue(k);
        }
    }

    public void Candydistribution(){
        int m=1;
        int id=0;
        while(!Kinderlager.isEmpty()){
            Kind k = Kinderlager.front();
            Kinderlager.dequeue();
            k.setCandies(k.getCandies()-m);
            if(k.getCandies()>0){
                id=k.getId();
                Kinderlager.enqueue(k);
            }
        }
        System.out.println(id);
    }
}
