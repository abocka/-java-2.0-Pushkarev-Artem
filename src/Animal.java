public class Animal {
    String name;
    int maxrun;
    int maxswim;

    public static class Cat extends Animal {
        boolean hunger = false;
        int fullness;

        public Cat(String name) {
            super(name, 200, 0);
            this.hunger = false;
            this.fullness = fullness;
        }

        public void eat(Bowl bowl) {
            if (hunger) {
                System.out.println(name + " Сыт ");
                return;
            }
            if (bowl.decreasefood(fullness)) {
                hunger = true;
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
            if (amount > 0) {
                food += amount;
            }
        }
    }

    public static class Dog extends Animal {

        public Dog(String name) {
            super(name, 500, 10);
        }
    }

    public static void main(String[] args) {
        Dog dog1 = new Dog("Бобик");
        Cat cat1 = new Cat("Кузя");
        cat1.run(300);
        cat1.swim(0);
        dog1.run(500);
        dog1.swim(10);
    }

    public Animal(String name, int maxrun, int maxswim) {
        this.name = name;
        this.maxrun = maxrun;
        this.maxswim = maxswim;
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
