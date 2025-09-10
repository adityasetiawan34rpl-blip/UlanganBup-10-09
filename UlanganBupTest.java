public class UlanganBupTest {
    public static void main(String[] args) {
        UlanganBup teacher = new UlanganBup();
        System.out.println("==============================");
        teacher.print();

        UlanganBup teacher2 = new UlanganBup("PAI", "Bu Ani", 4000000, 28);
        System.out.println("==============================");
        teacher2.print();

        UlanganBup teacher3 = new UlanganBup("Matematika","Bu Siti", 4000000, 30);
        System.out.println("==============================");

       
        teacher3.print();
        teacher3.compare();
    }
}


