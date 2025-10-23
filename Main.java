public class Main {
    public static void main(String[] args) {

        Sistema sis = new Sistema();

        sis.add("jack");
        sis.add("maria");

        sis.all();

        sis.busca("jakson");

        sis.remove("maria");

        sis.all();

    }
}