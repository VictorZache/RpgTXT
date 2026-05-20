package RpgTXT.Player;

public class Player {

    private String name;
    private String role;
    private int level;
    private float xp;
    private float xpLimit;
    private float health;
    private float maxHealth;
    private int mana ;
    private int maxMana;
    private int strength;
    private int agility;
    private int luck;
    private int gold;

    public Player(String name, int roll){
        this.name = name;

        this.level = 1;
        this.xp = 0;
        this.xpLimit = 20;
        this.health = 10;
        this.maxHealth = 10;
        this.mana = 10;
        this.maxMana = 10;
        this.strength = 1;
        this.agility = 1;
        this.luck = 1;
        this.gold = 0;

        this.role = selecionarClasse(roll);
    }


    //Metodos de personagem.
    public void mostrarStatus(){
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
    //Sera necessario um alvo para atacar
    public void atacar(){

    }

    //Completo ✅
    public void podeAtacar(){
        if (this.mana >= 1) {
            this.mana = this.mana - 1;
            atacar();
        }
        else{
            System.out.println("Sem mana suficiente.");
        }
    }

    //Necessario novas mecanicas para o calculo de dano
    public void receberDano(int danoRecebido){
        health = health - danoRecebido;
        verificarVivo();
    }

    //Completo ✅
    public void ganharXp(float xpGanho){
        xp = xp + xpGanho;

        if (xp >= xpLimit){
            subirLevel();

        }

    }

    //Sera necessario implementar um inventario
    public void usePotion(){
        if(health < maxHealth){
            health++;
        }
    }

    //Completo ✅
    private void subirLevel(){

        while (xp >= xpLimit){
            level++;

            xp = xp - xpLimit;
            xpLimit = xpLimit + (xpLimit/8);

        }


    }

    //Completo ✅
    private String selecionarClasse(int role){
        switch (role){
            case 1:
                this.maxHealth = this.maxHealth + 2;
                this.health = this.health +2;
                this.mana = this.mana - 2;
                this.strength = this.strength + 2;
                return "Warrior";

            case 2:

                this.maxHealth = this.maxHealth - 1;
                this.health = this.health -2;
                this.mana = this.mana + 1;
                this.strength = this.strength + 2;
                return "Wizard";

            case 3:

                this.mana = this.mana - 1;
                this.maxMana = this.maxMana - 1;
                this.strength = this.strength + 2;
                this.agility = this.agility + 2;
                this.luck ++;
                return "Rogue";

        }
        return "";
    }

    private void verificarVivo(){
        if(this.health <= 0){
            //gameOver()
        }
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getLevel() {
        return level;
    }

    public float getXp() {
        return xp;
    }

    public float getXpLimit() {
        return xpLimit;
    }

    public float getHealth() {
        return health;
    }

    public float getMaxHealth() {
        return maxHealth;
    }

    public int getMana() {
        return mana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getStrength() {
        return strength;
    }

    public int getAgility() {
        return agility;
    }

    public int getLuck() {
        return luck;
    }

    public int getGold() {
        return gold;
    }
}
