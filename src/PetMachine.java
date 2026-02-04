public class PetMachine {
    private boolean clean = true;

    private int water = 30;

    private int shampoo = 10;

    private Pet pet = null;

    public PetMachine() {
        this.clean = true;
        this.water = 30;
        this.shampoo = 10;
        this.pet = null;
    }

    public void takeAShower(){
        if (this.pet == null) {
            System.out.println("Coloque o pet na máquina para iniciar o banho.");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " está limpo!");
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade máxima de água foi atingida.");
            return;
        }

        water +=2;
    }

    public void addShampoo() {
        if (shampoo == 10) {
            System.out.println("A capacidade máxima de shampoo foi atingida.");
            return;
        }

        shampoo +=2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet petName) {
        if (!this.clean) {
            System.out.println("A máquina está suja, para colocar um novo pet é necessário limpá-la primeiro.");        
            return;
        }

        if (hasPet()) {
            System.out.println("O pet " + this.pet.getName() + " está na máquina nesse momento.");
        }

        this.pet = petName;
    }

    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.println("O pet " + pet.getName() + " está limpo.");
        this.pet = null;
    }

    public void wash() {
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true; 
        System.out.println("A máquina está limpa");
    }
}
