public class Gado implements InterfaceAnimal {

    @Override
    public void animalSom() {
        System.out.println("Muuu! Sou um gado!");
    }

    @Override
    public void animalComer() {
        System.out.println("Gado está comendo pasto");
    }

    @Override
    public void animalAbrigo() {
        System.out.println("Gado está no pasto");
    }
}