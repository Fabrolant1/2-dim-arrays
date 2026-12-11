import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// [Console]::InputEncoding = [System.Text.UTF8Encoding]::new()
// [Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()
// $env:JAVA_TOOL_OPTIONS = "-Dfile.encoding=UTF-8"

public class Schach {
    
// public static char[][] Spielfeld = {
//             {'R','K','B','D','M','B','K','R'},
//             {'P','P','P','P','P','P','P','P'},
//             {'q','q','q','q','q','q','q','q'},
//             {'q','q','q','q','q','q','q','q'},
//             {'q','q','q','q','q','q','q','q'},
//             {'q','q','q','q','q','q','q','q'},
//             {'p','p','p','p','p','p','p','p'},
//             {'r','k','b','d','m','b','k','r'},
//         };
public static char[][] Spielfeld = {
            {'R','K','B','D','M','B','K','R'},
            {'P','P','P','P','P','P','P','P'},
            {'q','q','q','q','q','q','q','q'},
            {'q','q','q','q','q','q','q','q'},
            {'q','q','q','q','q','q','q','q'},
            {'q','q','q','q','q','q','q','q'},
            {'p','p','p','p','p','p','p','p'},
            {'r','k','b','d','m','b','k','r'},
        };
    public static char[][] Reset = {
            {'R','K','B','D','M','B','K','R'},
            {'P','P','P','P','P','P','P','P'},
            {'q','q','q','q','q','q','q','q'},
            {'q','q','q','q','q','q','q','q'},
            {'q','q','q','q','q','q','q','q'},
            {'q','q','q','q','q','q','q','q'},
            {'p','p','p','p','p','p','p','p'},
            {'r','k','b','d','m','b','k','r'},
        };
    public static int [] spieler = {1, 2};
    public int [] runden = new int [2];
    public static int [] Punktzahl = {0, 0};
    static final String PURPLE = "\u001B[35m";
    static final String RESET = "\u001B[0m";
    static final String BG_GREEN = "\u001B[42m";
    static final String BG_RED   = "\u001B[41m";
    static Stack<int[]> Zügespeicher =new Stack<>();

    public static void Schach(String[] args){
        System.setOut(new PrintStream(
            System.out,
            true,
            StandardCharsets.UTF_8
        ));
        Ausgabe();
        play();
        Ausgabe();
        //int [][][] zahlen = new int [3][4][7]; 
        //System.out.println(zahlen[0][0].length);
        
    }

    public static void play(){
        while (Punktzahl[0] <=5 || Punktzahl[1] <=5 ){
            boolean x = false;
            int i=0;
            while(x==false){
                Figurenauswahl(spieler[i]);
                Figurenbewegung(spieler[i]);
                if(i == 0){
                    i=1;
                }else if(i == 1){
                    i=0;
                }
            }
            System.out.println("Spieler 1:" + Punktzahl[0] + "Spieler2:" + Punktzahl[1]);
            reset();
        }
    }
    public static void reset(){
        Spielfeld=Reset;
    }
    public static void Figurenauswahl(int Spieler){
        boolean x = false;
        char spielerxb = 'p';
        int spielery = 10;
        int spielerx = 10;
        while(x == false){
            while (spielerx > 8 || spielery > 8){
                Scanner input = new Scanner(System.in);
                System.out.println("Welche Stelle willst du Spieler "+Spieler+"?(Buchstaben)");
                spielerxb = input.next().charAt(0);
                spielerx = BuchstabenzuZahlen(spielerxb);
                System.out.println("Welche Stelle willst du Spieler "+Spieler+"?(Zahlen)");
                spielery = input.nextInt();
            }
            ZahlzuneueZahl(spielery);
            if(Spieler == 1 && istSchwarz(spielerx, spielery)){
                x = true;
            }else if (Spieler == 0 && istWeiß(spielerx, spielery)){
                x = true;
            }
        }
        System.out.println(spielery + " " + spielerx);
        char y = Spielfeld[spielery][spielerx];
        switch(y){
            case 'R' -> Rook(spielerx, spielery, -1);
            case 'K' -> Knight(spielerx, spielery, -1);
            case 'B' -> Bishop(spielerx, spielery, -1);
            case 'D' -> Dame(spielerx, spielery, -1);
            case 'M' -> King(spielerx, spielery, -1);
            case 'P' -> Pawn(spielerx, spielery, -1);
            case 'r' -> Rook(spielerx, spielery, 1);
            case 'k' -> Knight(spielerx, spielery, 1);
            case 'b' -> Bishop(spielerx, spielery, 1);
            case 'd' -> Dame(spielerx, spielery, 1);
            case 'm' -> King(spielerx, spielery, 1);
            case 'p' -> Pawn(spielerx, spielery, 1);
        }
    }
    public static void Figurenbewegung(int Spieler){
        char spielery = 'p';
        int spielerx = 10;
        while (spielery > 104 || spielery < 97 || spielerx > 8){
            try (Scanner input = new Scanner(System.in)) {
                System.out.println("Welche Stelle willst du Spieler "+Spieler+"?(Buchstaben)");
                spielery = input.next().charAt(0);
                System.out.println("Welche Stelle willst du Spieler "+Spieler+"?(Zahlen)");
                spielerx = input.nextInt();
            }
        }
    }
    public static void Rook(int a, int b, int Farbe){
        int horizontalminus = -1;
        int vertikalminus = -1;
        int horizontalplus = 1;
        int vertikalplus = 1;
        while(a+horizontalplus<8&&!istFigur(a+horizontalplus, b)){
            horizontalplus++;
        }
        while(b+vertikalplus<8&&!istFigur(a, b+vertikalplus)){
            vertikalplus++;
        }
        while(a-horizontalminus>0&&!istFigur(a-horizontalminus, b)){
            horizontalminus++;
        }
        while(b-vertikalminus>0&&!istFigur(a, b-vertikalminus)){
            vertikalminus++;
        }
        
        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│ ");
            for(int j = 0; j<8; j++){
                if(i==a&&j==b){
                    System.out.print(PURPLE);
                }
                if(((i<horizontalplus+1&&i>horizontalminus-1) && (j==b))||((i==a) && (j>vertikalminus-1&&j<vertikalplus+1))){
                    int[] k = new int[2];
                    k[0] = i;
                    k[1] = j; 
                    if(Farbe == -1){
                        if(istSchwarz(i, j)){
                            
                        }else if(istWeiß(i, j)){
                            System.out.print(BG_RED);
                            Zügespeicher.push(k);
                        }else{
                            System.out.print(BG_GREEN);
                            Zügespeicher.push(k);
                        }
                    }else{
                        if(istWeiß(i, j)){
                            
                        }else if(istSchwarz(i, j)){
                            System.out.print(BG_RED);
                            Zügespeicher.push(k);
                        }else{
                            System.out.print(BG_GREEN);
                            Zügespeicher.push(k);
                        }
                    }
                }
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print("♜ ");
                    case 'K' -> System.out.print("♞ ");
                    case 'B' -> System.out.print("♝ ");
                    case 'D' -> System.out.print("♛ ");
                    case 'M' -> System.out.print("♚ ");
                    case 'P' -> System.out.print("♟ ");
                    case 'r' -> System.out.print("♖ ");
                    case 'k' -> System.out.print("♘ ");
                    case 'b' -> System.out.print("♗ ");
                    case 'd' -> System.out.print("♕ ");
                    case 'm' -> System.out.print("♔ ");
                    case 'p' -> System.out.print("♙ ");
                    default -> System.out.print("  ");
                }
                System.out.print(RESET);
                if(j!=7){
                    System.out.print(" │ ");
                }
            }
            System.out.print(" │");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");
    }
    public static void Knight(int a, int b, int Farbe){
        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│ ");
            for(int j = 0; j<8; j++){
                if(i==a&&j==b){
                    System.out.print(PURPLE);
                }
                if(((i==a+2||i==a-2) && (j==b-1||j==b+1))||((i==a-1||i==a+1) && (j==b-2||j==b+2))){
                    int[] k = new int[2];
                    k[0] = i;
                    k[1] = j; 
                    if(Farbe == -1){
                        if(istSchwarz(i, j)){
                            
                        }else if(istWeiß(i, j)){
                            System.out.print(BG_RED);
                            Zügespeicher.push(k);
                        }else{
                            System.out.print(BG_GREEN);
                            Zügespeicher.push(k);
                        }
                    }else{
                        if(istWeiß(i, j)){
                            
                        }else if(istSchwarz(i, j)){
                            System.out.print(BG_RED);
                            Zügespeicher.push(k);
                        }else{
                            System.out.print(BG_GREEN);
                            Zügespeicher.push(k);
                        }
                    }
                }
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print("♜ ");
                    case 'K' -> System.out.print("♞ ");
                    case 'B' -> System.out.print("♝ ");
                    case 'D' -> System.out.print("♛ ");
                    case 'M' -> System.out.print("♚ ");
                    case 'P' -> System.out.print("♟ ");
                    case 'r' -> System.out.print("♖ ");
                    case 'k' -> System.out.print("♘ ");
                    case 'b' -> System.out.print("♗ ");
                    case 'd' -> System.out.print("♕ ");
                    case 'm' -> System.out.print("♔ ");
                    case 'p' -> System.out.print("♙ ");
                    default -> System.out.print("  ");
                }
                System.out.print(RESET);
                if(j!=7){
                    System.out.print(" │ ");
                }
            }
            System.out.print(" │");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");
    }
    public static void Bishop(int a, int b, int Farbe){
        int diagonallminus = -1;
        int diagonalrminus = -1;
        int diagonallplus = 1;
        int diagonalrplus = 1;
        while(a+diagonalrplus<8 && b+diagonalrplus<8&&!istFigur(a+diagonalrplus, b+diagonalrplus)){
            diagonalrplus++;
        }
        while(a-diagonalrminus>0 && b-diagonalrminus>0&&!istFigur(a-diagonalrminus, b-diagonalrminus)){
            diagonalrminus++;
        }
        while(a-diagonallplus>0 && b+diagonallplus<8&&!istFigur(a-diagonallplus, b+diagonallplus)){
            diagonallplus++;
        }
        while(b-diagonallminus>0 && a+diagonallminus<8&&!istFigur(a+diagonallminus, b-diagonallminus)){
            diagonallminus++;
        }


        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│ ");
            for(int j = 0; j<8; j++){
                if(i==a&&j==b){
                    System.out.print(PURPLE);
                }
                if((i<diagonalrplus&&i>diagonalrminus) && (j<diagonallplus&&j>diagonallminus)){
                    int[] k = new int[2];
                    k[0] = i;
                    k[1] = j; 
                    if(Farbe == -1){
                        if(istSchwarz(i, j)){
                            
                        }else if(istWeiß(i, j)){
                            System.out.print(BG_RED);
                            Zügespeicher.push(k);
                        }else{
                            System.out.print(BG_GREEN);
                            Zügespeicher.push(k);
                        }
                    }else{
                        if(istWeiß(i, j)){
                            
                        }else if(istSchwarz(i, j)){
                            System.out.print(BG_RED);
                            Zügespeicher.push(k);
                        }else{
                            System.out.print(BG_GREEN);
                            Zügespeicher.push(k);
                        }
                    }
                }
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print("♜ ");
                    case 'K' -> System.out.print("♞ ");
                    case 'B' -> System.out.print("♝ ");
                    case 'D' -> System.out.print("♛ ");
                    case 'M' -> System.out.print("♚ ");
                    case 'P' -> System.out.print("♟ ");
                    case 'r' -> System.out.print("♖ ");
                    case 'k' -> System.out.print("♘ ");
                    case 'b' -> System.out.print("♗ ");
                    case 'd' -> System.out.print("♕ ");
                    case 'm' -> System.out.print("♔ ");
                    case 'p' -> System.out.print("♙ ");
                    default -> System.out.print("  ");
                }
                System.out.print(RESET);
                if(j!=7){
                    System.out.print(" │ ");
                }
            }
            System.out.print(" │");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");
    }
    public static void Dame(int a, int b, int Farbe){
        int diagonallminus = 0;
        int diagonalrminus = 0;
        int diagonallplus = 0;
        int diagonalrplus = 0;
        while(a+diagonalrplus<8 && b+diagonalrplus<8){
            diagonalrplus++;
        }
        while(a-diagonalrminus<0 && b-diagonalrminus<0){
            diagonalrminus++;
        }
        while(a-diagonallplus>0 && b+diagonallplus<8){
            diagonallplus++;
        }
        while(b-diagonallminus>0 && a+diagonallminus<8){
            diagonallminus++;
        }
        int horizontalminus = 0;
        int vertikalminus = 0;
        int horizontalplus = 0;
        int vertikalplus = 0;
        while(a+horizontalplus<8){
            horizontalplus++;
        }
        while(b+vertikalplus<8){
            vertikalplus++;
        }
        while(a-horizontalminus>0){
            horizontalminus++;
        }
        while(b-vertikalminus>0){
            vertikalminus++;
        }
        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│ ");
            for(int j = 0; j<8; j++){
                if(i==a&&j==b){
                    System.out.print(PURPLE);
                }
                if(((i==a+2||i==a-2) && (j==b-1||j==b+1))||((i==a-1||i==a+1) && (j==b-2||j==b+2))){
                    int[] k = new int[2];
                    k[0] = i;
                    k[1] = j; 
                    if(istSchwarz(i, j)){

                    }else if(istWeiß(i, j)){
                        System.out.print(BG_RED);
                        Zügespeicher.push(k);
                    }else{
                        System.out.print(BG_GREEN);
                        Zügespeicher.push(k);
                    }
                }
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print("♜ ");
                    case 'K' -> System.out.print("♞ ");
                    case 'B' -> System.out.print("♝ ");
                    case 'D' -> System.out.print("♛ ");
                    case 'M' -> System.out.print("♚ ");
                    case 'P' -> System.out.print("♟ ");
                    case 'r' -> System.out.print("♖ ");
                    case 'k' -> System.out.print("♘ ");
                    case 'b' -> System.out.print("♗ ");
                    case 'd' -> System.out.print("♕ ");
                    case 'm' -> System.out.print("♔ ");
                    case 'p' -> System.out.print("♙ ");
                    default -> System.out.print("  ");
                }
                System.out.print(RESET);
                if(j!=7){
                    System.out.print(" │ ");
                }
            }
            System.out.print(" │");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");
    }
    public static void King(int a, int b, int Farbe){
        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│ ");
            for(int j = 0; j<8; j++){
                if(i==a&&j==b){
                    System.out.print(PURPLE);
                }
                if((i<a+1&&i>a-1)&&(j<b+1&&j>b-1)){
                    int[] k = new int[2];
                    k[0] = i;
                    k[1] = j; 
                    if(istSchwarz(i, j)){

                    }else if(istWeiß(i, j)){
                        System.out.print(BG_RED);
                        Zügespeicher.push(k);
                    }else{
                        System.out.print(BG_GREEN);
                        Zügespeicher.push(k);
                    }
                }
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print("♜ ");
                    case 'K' -> System.out.print("♞ ");
                    case 'B' -> System.out.print("♝ ");
                    case 'D' -> System.out.print("♛ ");
                    case 'M' -> System.out.print("♚ ");
                    case 'P' -> System.out.print("♟ ");
                    case 'r' -> System.out.print("♖ ");
                    case 'k' -> System.out.print("♘ ");
                    case 'b' -> System.out.print("♗ ");
                    case 'd' -> System.out.print("♕ ");
                    case 'm' -> System.out.print("♔ ");
                    case 'p' -> System.out.print("♙ ");
                    default -> System.out.print("  ");
                }
                System.out.print(RESET);
                if(j!=7){
                    System.out.print(" │ ");
                }
            }
            System.out.print(" │");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");
    }
    public static void Pawn(int a, int b, int Farbe){
        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│ ");
            for(int j = 0; j<8; j++){
                if(i==a&&j==b){
                    System.out.print(PURPLE);
                }
                if((i==a+Farbe)){
                    int[] k = new int[2];
                    k[0] = i;
                    k[1] = j; 
                    if(istSchwarz(i, j)){

                    }else if(istWeiß(i, j)){
                        System.out.print(BG_RED);
                        Zügespeicher.push(k);
                    }else{
                        System.out.print(BG_GREEN);
                        Zügespeicher.push(k);
                    }
                }
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print("♜ ");
                    case 'K' -> System.out.print("♞ ");
                    case 'B' -> System.out.print("♝ ");
                    case 'D' -> System.out.print("♛ ");
                    case 'M' -> System.out.print("♚ ");
                    case 'P' -> System.out.print("♟ ");
                    case 'r' -> System.out.print("♖ ");
                    case 'k' -> System.out.print("♘ ");
                    case 'b' -> System.out.print("♗ ");
                    case 'd' -> System.out.print("♕ ");
                    case 'm' -> System.out.print("♔ ");
                    case 'p' -> System.out.print("♙ ");
                    default -> System.out.print("  ");
                }
                System.out.print(RESET);
                if(j!=7){
                    System.out.print(" │ ");
                }
            }
            System.out.print(" │");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");
    }
    public static int BuchstabenzuZahlen(char x){
        return switch (x) {
            case 'a' -> 0;
            case 'b' -> 1;
            case 'c' -> 2;
            case 'd' -> 3;
            case 'e' -> 4;
            case 'f' -> 5;
            case 'g' -> 6;
            case 'h' -> 7;
            default -> 0;
        };
    }
    public static int ZahlzuneueZahl(int y){
        return switch (y) {
            case '8' -> 0;
            case '7' -> 1;
            case '6' -> 2;
            case '5' -> 3;
            case '4' -> 4;
            case '3' -> 5;
            case '2' -> 6;
            case '1' -> 7;
            default -> 100;
        };
    }
    public static boolean istFigur(int i, int j){
        char x = Spielfeld[i][j];
        return x != 'q';
    }
    public static boolean istFarbe(int i, int j, int Farbe){
        boolean k;
        if (Farbe == -1){
            k=istWeiß(i, j);
        }else{
            k=istSchwarz(i, j);
        }
        return k;
    }
    public static boolean istSchwarz(int i, int j){
        char x = Spielfeld[i][j];
        return switch (x) {
            case 'R' -> true;
            case 'K' -> true;
            case 'B' -> true;
            case 'D' -> true;
            case 'M' -> true;
            case 'P' -> true;
            default -> false;
        };
    }
    public static boolean istWeiß(int i, int j){
        char x = Spielfeld[i][j];
        return switch (x) {
            case 'r' -> true;
            case 'k' -> true;
            case 'b' -> true;
            case 'd' -> true;
            case 'm' -> true;
            case 'p' -> true;
            default -> false;
        };
    }    
    public static void Ausgabe(){
        System.out.println("┌────┬────┬────┬────┬────┬────┬────┬────┐");
        for (int i = 0; i<8; i++){
            System.out.print("│");
            for(int j = 0; j<8; j++){
                char x = Spielfeld[i][j];
                switch (x) {
                    case 'R' -> System.out.print(" ♜  ");
                    case 'K' -> System.out.print(" ♞  ");
                    case 'B' -> System.out.print(" ♝  ");
                    case 'D' -> System.out.print(" ♛  ");
                    case 'M' -> System.out.print(" ♚  ");
                    case 'P' -> System.out.print(" ♟  ");
                    case 'r' -> System.out.print(" ♖  ");
                    case 'k' -> System.out.print(" ♘  ");
                    case 'b' -> System.out.print(" ♗  ");
                    case 'd' -> System.out.print(" ♕  ");
                    case 'm' -> System.out.print(" ♔  ");
                    case 'p' -> System.out.print(" ♙  ");
                    default -> System.out.print("    ");
                }
                if(j!=7){
                    System.out.print("│");
                }
            }
            System.out.print("│");
            System.out.println("");
            if(i!=7){
                    System.out.println("├────┼────┼────┼────┼────┼────┼────┼────┤");
                }
        }
        System.out.println("└────┴────┴────┴────┴────┴────┴────┴────┘");   
    }
}
