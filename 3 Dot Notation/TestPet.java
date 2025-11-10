public class TestPet {
    public static void main(String[] args) {
        MyPet pet = new MyPet();
        pet.name = "Meaw";
        pet.setColor("Orange");
        System.out.println( pet.getColor() );
    }
}
