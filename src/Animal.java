public class Animal {
    String name;
    int maxrun;
    int maxswim;
    static int animalCount = 0;

    public static class Cat extends Animal {
        boolean hunger = false;
        int fullness;
        static int catCount = 0;

        public Cat(String name, int fullness) {
            super(name, 200, 0);
            this.hunger = true;
            this.fullness = fullness;
            catCount++;
        }

        public void eat(Bowl bowl) {
            if (!hunger) {
                System.out.println(name + " Сыт ");
                return;
            }
            if (bowl.decreasefood(fullness)) {
                hunger = false;
                System.out.println(name + " Поел ");
            } else {
                System.out.println(name + " Не поел ");
            }
        }
    }

    public static class Bowl {
        int food;

        public Bowl(int food) {
            this.food = food;
        }
        public boolean decreasefood(int amount) {
            if (food >= amount) {
                food -= amount;
                return true;
            } else {
                return false;
            }
        }
        public void addfood(int amount) {
            if (amount >= 0) {
                food += amount;
            }
        }
    }

    public static class Dog extends Animal {
        static int dogCount = 0;

        public Dog(String name) {
            super(name, 500, 10);
            dogCount++;
        }
    }


    public Animal(String name, int maxrun, int maxswim) {
        this.name = name;
        this.maxrun = maxrun;
        this.maxswim = maxswim;
        animalCount++;
    }

    public void run(int distance){
        if (distance < 0){
            System.out.println(name + " Не пойдет бегать ");
        } else if (distance <= maxrun) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не добежал ");
        }
    }

    public void swim(int distance){
        if (distance < 0) {
            System.out.println(name + " Не пойдет плавать ");
        } else if (distance == 0){
            System.out.println(name + " Не умеет плавать ");
        } else if (distance <= maxswim) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не доплыл ");
        }
    }
}
