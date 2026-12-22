public class Bovino implements InterfaceAnimal {

    @Override
    public void animalSom(){
        System.out.println("Muuu");
    }

    @Override
    public void animalComer(){
        System.out.println("Comendo capim");
    }

    @Override
    public void animalAbrigo() {
        System.out.println("Bovino está no celeiro");
    }
}
