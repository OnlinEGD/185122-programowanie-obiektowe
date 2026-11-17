package lab05;

public class Main {
    public static void main(String[] args)
    {
        Animal first = new Dog();
        Animal second = new Cat();

        // 1. typ referencji to Animal
        // 2. typ rzeczywisty to Dog
        // 3. wykona sie makeSound() klasy pochodnej
        // 4. nie mozna

        first.makeSound();

        Animal[] animals = {new Dog(), new Cat(), new Cow(), new Sheep(), new Animal()};
        for(Animal animal : animals)
        {
            animal.makeSound();
        }

        present(new Dog());
        present(new Cat());
        present(new Cow());

        // zgodnie z mechanik
    }

    public static void present(Animal animal)
    {
        System.out.println(animal);
        animal.makeSound();
    }
}
