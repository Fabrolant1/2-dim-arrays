package muenzen;
import java.util.Random;

public class Sortiersystem{
    stack<Muenze> s1 = new stack();
    stack<Muenze> s2 = new stack();
    stack<Muenze> s5 = new stack();
    stack<Muenze> s10 = new stack();
    stack<Muenze> s20 = new stack();
    stack<Muenze> s50 = new stack();
    stack<Muenze> unsortiert = new stack();
    stack<Muenze> sortiert = new stack();



    public Sortiersystem(){
        System.out.println("fdjskhdkfjshjusdgfhosfdgu");
        random();
        sortiereAufStapel();
        alleAufEinen();
        Ausgabe(sortiert);
    }

    public void Ausgabe(stack<Muenze> i){
        while(!i.isEmpty()){
            System.out.println(i.toppop().getWert());
        }
    }
    

    public void random(){
        int l = (int) (Math.random() * 80 + 6);
        Random r = new Random(); 
        r.nextInt(80);
        for(int i = 0; i<l; i++){
            int s = (int) (Math.random() * 6);
            switch (s){
                    case 1:
                        Muenze a = new Muenze(1);
                        unsortiert.push(a);
                        break;
                    case 2:
                        Muenze b = new Muenze(2);
                        unsortiert.push(b);
                        break;
                    case 3:
                        Muenze c = new Muenze(5);
                        unsortiert.push(c);
                        break;
                    case 4:
                        Muenze d = new Muenze(10);
                        unsortiert.push(d);
                        break;
                    case 5:
                        Muenze e = new Muenze(20);
                        unsortiert.push(e);
                        break;
                    case 0:
                        Muenze f = new Muenze(50);
                        unsortiert.push(f);
                        break;
                }
            }
    }

    public void sortiereAufStapel(){
        while(!unsortiert.isEmpty()){
            Muenze m = unsortiert.top();
            int s = unsortiert.toppop().getWert();
            switch (s){
                case 1:
                    s1.push(m);
                    break;
                case 2:
                    s2.push(m);
                    break;
                case 5:
                    s5.push(m);
                    break;
                case 10:
                    s10.push(m);
                    break;
                case 20:
                    s20.push(m);
                    break;
                case 50:
                    s50.push(m);
                    break;
            }
        }
    }

    public void alleAufEinen(){
        while(!s50.isEmpty()){
            sortiert.push(s50.toppop());
        }
        while(!s20.isEmpty()){
            sortiert.push(s20.toppop());
        }
        while(!s10.isEmpty()){
            sortiert.push(s10.toppop());
        }
        while(!s5.isEmpty()){
            sortiert.push(s5.toppop());
        }
        while(!s2.isEmpty()){
            sortiert.push(s2.toppop());
        }
        while(!s1.isEmpty()){
            sortiert.push(s1.toppop());
        }
    }



}