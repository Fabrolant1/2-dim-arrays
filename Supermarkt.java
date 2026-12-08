public class Supermarkt {

    Queue<String> Supermarkt = new Queue<>();
    Queue<String> zweiteKasse = new Queue<>();


    public Supermarkt(){
        for (int i = 0; i < 10; i++) {
            Supermarkt.enqueue("x");
        }
        for (int i = 0; i < 10; i++) {
            Supermarkt.enqueue("y");
        }
        Supermarkt.enqueue("Lasse");
        for (int i = 0; i < 10; i++) {
            Supermarkt.enqueue("z");
        }
        alleAusgeben();
        if(istInSchlange("Lasse") == true){
            System.out.println("iohfskrjoghbnkuigraliufrghuiwlhgirwlsfiwaghrtfiesdifgigerwigfuiwshfuiorewhouirwehtuiwrethiuwrtgituwggfuihdsfhvkjsygbnhjklshngfjuskibgfkisdbgfsfuiwehzfr wuezvfui3wgizuvfui3fhiuhewuhfriuhgfaiulhf dhfgaigvudjffgsd<gfds bvh sd<bcfieiuf giwfeg");
        }
        alleAusgeben();



    }

    public int anzahlWartende(){
        return Supermarkt.length();
    }

    public void alleAusgeben(){
        Queue<String> Supermarktkopie = Supermarkt;
        while(!Supermarktkopie.isEmpty()){
            System.out.println(Supermarktkopie.front());
            Supermarktkopie.dequeue();
        }
    }

    public void kundeVerlässt(String x){
        Queue<String> Supermarktkopie = Supermarkt;
        Queue<String> Supermarktkopie2 = new Queue<>();
        while(!Supermarktkopie.isEmpty()){
            Supermarktkopie2.enqueue(Supermarktkopie.front());
            if(Supermarktkopie.front().equals(x)){
                Supermarktkopie2.dequeue();
            }
            Supermarktkopie.dequeue();
        }
    }

    public boolean istInSchlange(String x){
        Queue<String> Supermarktkopie = Supermarkt;
        while(!Supermarktkopie.isEmpty()){
            if(Supermarktkopie.front().equals(x)){
                return true;
            }
            Supermarktkopie.dequeue();
        }
        return false;
    }

    public void zweiteKasseÖffnen(){
        Queue<String> Supermarktkopie = Supermarkt;
        int x = Supermarktkopie.length();
        for (int i = 0; i <x/2; i++) {
            zweiteKasse.enqueue(Supermarktkopie.front());
            Supermarktkopie.dequeue();
        }
    }





}
