public class Main {

    public static void main(String[] args) {

        // Создаём животных
        Animal.Cat[] cats = {
                new Animal.Cat("Кузя", 15),
                new Animal.Cat("Мурзик", 10)
        };

        Animal.Dog dog = new Animal.Dog("Бобик");

        Animal.Bowl bowl = new Animal.Bowl(20);

        feedCats(cats, bowl);

        RunAndSwim(cats, dog);

        printAnimalCount();
    }

    public static void feedCats(Animal.Cat[] cats, Animal.Bowl bowl) {
        for (Animal.Cat cat : cats) {
            cat.eat(bowl);
        }

        for (Animal.Cat cat : cats) {
            System.out.println(cat.name + " " +
                    (cat.hunger ? "Голоден" : "Сыт"));
        }

        System.out.println("Осталось еды: " + bowl.food);
    }

    public static void RunAndSwim(Animal.Cat[] cats, Animal.Dog dog) {
        for (Animal.Cat cat : cats) {
            cat.run(150);
            cat.swim(0);
        }

        dog.run(500);
        dog.swim(10);
    }

    public static void printAnimalCount() {
        System.out.println("Всего животных: " + Animal.animalCount);
        System.out.println("Количество котов: " + Animal.Cat.catCount);
        System.out.println("Количество собак: " + Animal.Dog.dogCount);
    }
}
