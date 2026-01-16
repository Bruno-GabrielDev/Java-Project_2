package Zoo;

// Implementamos a classe Zoo conforme solicitado
public class Zoo {
    private Animal[] cages;

    // Construtor que inicializa as jaulas
    public Zoo() {
        cages = new Animal[10];
    }

    // Método para adicionar um animal a uma jaula específica
    public void addAnimal(Animal animal, int cageNumber) {
        if (cageNumber >= 0 && cageNumber < cages.length) {
            cages[cageNumber] = animal;
            System.out.println("Animal adicionado à jaula " + cageNumber);
        } else {
            System.out.println("Número de jaula inválido!");
        }
    }

    // Método para percorrer todas as jaulas fazendo os animais emitirem som
    // e correr, caso sejam capazes
    public void tourZoo() {
        System.out.println("\n----- Início do tour pelo zoológico -----");

        for (int i = 0; i < cages.length; i++) {
            System.out.println("\nJaula " + i + ":");

            if (cages[i] != null) {
                // Faz o animal emitir som
                System.out.print("Som do animal: ");
                cages[i].makeSound();

                // Verifica se o animal pode correr (é uma instância de Lion ou Wolf)
                if (cages[i] instanceof Lion) {
                    System.out.print("Ação: ");
                    ((Lion) cages[i]).run();
                } else if (cages[i] instanceof Wolf) {
                    System.out.print("Ação: ");
                    ((Wolf) cages[i]).run();
                } else {
                    System.out.println("Este animal não corre.");
                }
            } else {
                System.out.println("Jaula vazia.");
            }
        }

        System.out.println("\n----- Fim do tour pelo zoológico -----");
    }


    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        // Cria alguns animais
        Lion lion1 = new Lion();
        lion1.setName("Simba");

        Lion lion2 = new Lion();
        lion2.setName("Mufasa");

        Wolf wolf1 = new Wolf();
        wolf1.setName("Lobo Cinzento");

        Wolf wolf2 = new Wolf();
        wolf2.setName("Lobo Branco");

        Owl owl1 = new Owl();
        owl1.setName("Coruja das Neves");

        // Adiciona os animais às jaulas
        zoo.addAnimal(lion1, 0);
        zoo.addAnimal(wolf1, 1);
        zoo.addAnimal(owl1, 2);
        zoo.addAnimal(lion2, 4);
        zoo.addAnimal(wolf2, 7);

        // Faz o tour pelo zoológico
        zoo.tourZoo();
    }
}
