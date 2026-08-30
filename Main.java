import java.util.*;
class Main{
    public static void main(String[] args){
        ArrayList<String> names=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        names.add("Mark");
        names.add("Emily");
        System.out.println("Enter three names:");
        names.add(sc.nextLine());
        names.add(sc.nextLine());
        names.add(sc.nextLine());
        names.forEach(x->{if(x=="Mark") System.out.println("Found Mark");});
    }
}