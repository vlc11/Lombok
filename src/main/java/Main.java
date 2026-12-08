public class Main {
    public static void main(String[] args) {
        Human human = Human.builder()
                .firstName("Vlad")
                .lastName("Arnold")
                .build();

        System.out.println("После Builder: " + human);

        human.setFirstName("Anna");
        System.out.println("После setter: " + human);
    }
}
