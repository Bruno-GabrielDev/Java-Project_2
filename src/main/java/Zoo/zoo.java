package Zoo;

abstract class Animal {
    private String name;
    public abstract void makeSound();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Lion extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Rrrrrwaarrr!");
    }

    public void run() {
        System.out.println("Lion is running!");
    }
}

class Wolf extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Auuuuu!");
    }

    public void run() {
        System.out.println("Wolf is running!");
    }
}

class Owl extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Pruuu Pruuu!");
    }
}

// Interface para definir comportamento de corrida
interface Runnable {
    void run();
}

