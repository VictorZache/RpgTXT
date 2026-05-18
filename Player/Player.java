package RpgTXT.Player;

public class Player {

    String name;
    String role;
    int level = 1;
    float xp = 0;
    float xpLimit = 10;
    float health = 10;
    float maxHealth = 10;
    int mana = 5;
    int maxMana = 5;
    int strength = 1;
    int agility = 1;
    int luck = 1;
    int gold;

    //Metodos de personagem.
    void mostrarStatus(){
        int tamanhoBarra = 10;

        float porcentagemXp = this.xp / this.xpLimit;

        int blocosPreenchidos = (int)(porcentagemXp * tamanhoBarra);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║       ⚔ STATUS HERO ⚔        ║");
        System.out.println("╠══════════════════════════════╣");

        System.out.printf("║ Nome: %-22s ║\n", this.name);
        System.out.printf("║ Classe: %-20s ║\n", this.role);
        System.out.printf("║ Level: %-21d ║\n", this.level);

        System.out.print("║ XP: [");

        for(int i = 0; i < tamanhoBarra; i++){

            if(i < blocosPreenchidos){
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.printf("] %.0f/%-9.0f ║\n", this.xp, this.xpLimit);

        System.out.println("╠══════════════════════════════╣");

        System.out.printf("║ ❤️ Vida: %.0f / %-14.0f ║\n", this.health, this.maxHealth);
        System.out.printf("║ 🔷 Mana: %d / %-15d ║\n", this.mana, this.maxMana);

        System.out.println("╠══════════════════════════════╣");

        System.out.printf("║ ⚔ Força: %-19d ║\n", this.strength);
        System.out.printf("║ 🏹 Agilidade: %-14d ║\n", this.agility);
        System.out.printf("║ 🍀 Sorte: %-18d ║\n", this.luck);

        System.out.println("╠══════════════════════════════╣");

        System.out.printf("║ 💰 Ouro: %-19d ║\n", this.gold);

        System.out.println("╚══════════════════════════════╝");


    }

    void atacar(){

    }

    void podeAtacar(int mana){
        if (this.mana >= 1) {
            this.mana = this.mana - 1;
            atacar();
        }
        else{
            System.out.println("Sem mana suficiente.");
        }
    }


    void receberDano(int danoRecebido){
        health = health - danoRecebido;
    }

    void ganharXp(float xpGanho){
        xp = xp + xpGanho;

        if (xp >= xpLimit){
            subirLevel();

        }

    }

    void usePotion(){
        if(health < maxHealth){
            health++;
        }
    }

    void subirLevel(){

        while (xp >= xpLimit){
            level++;

            xp = xp - xpLimit;
            xpLimit = xpLimit + (xpLimit/8);

        }


    }

    void selecionarClasse(int role){
        switch (role){
            case 1:
                this.role = "Warrior";
                this.maxHealth = this.maxHealth + 2;
                this.health = this.health +2;
                this.mana = this.mana - 2;
                this.strength = this.strength + 2;
                break;
            case 2:
                this.role = "Wizard";
                this.maxHealth = this.maxHealth - 1;
                this.health = this.health -2;
                this.mana = this.mana + 1;
                this.strength = this.strength + 2;
                break;
            case 3:
                this.role = "Rogue";
                this.mana = this.mana - 1;
                this.maxMana = this.maxMana - 1;
                this.strength = this.strength + 2;
                this.agility = this.agility + 2;
                this.luck ++;
                break;
        }
    }


}
