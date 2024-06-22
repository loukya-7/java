// File: src/Arena.java
public class Arena {
    private Player player1;
    private Player player2;

    public Arena(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void startFight() {
        System.out.println("Fight starts between " + player1.getName() + " and " + player2.getName());
        System.out.println();

        while (player1.isAlive() && player2.isAlive()) {
            if (player1.getHealth() <= player2.getHealth()) {
                takeTurn(player1, player2);
            } else {
                takeTurn(player2, player1);
            }
        }

        Player winner = player1.isAlive() ? player1 : player2;
        System.out.println(winner.getName() + " wins the fight!");
    }

    private void takeTurn(Player attacker, Player defender) {
        int attackRoll = Dice.roll();
        int defendRoll = Dice.roll();
        int attackDamage = attacker.getAttack() * attackRoll;
        int defenseDamage = defender.getStrength() * defendRoll;
        int damageDealt = Math.max(attackDamage - defenseDamage, 0);

        defender.reduceHealth(damageDealt);
        System.out.println(attacker.getName() + " attacks " + defender.getName());
        System.out.println("Attack roll: " + attackRoll + ", Attack damage: " + attackDamage);
        System.out.println("Defense roll: " + defendRoll + ", Defense strength: " + defenseDamage);
        System.out.println("Damage dealt: " + damageDealt);
        System.out.println(defender.getName() + " health is now " + defender.getHealth());
        System.out.println();
    }

    public static void main(String[] args) {
        Player playerA = new Player("Player A", 50, 5, 10);
        Player playerB = new Player("Player B", 100, 10, 5);
        Arena arena = new Arena(playerA, playerB);
        arena.startFight();
    }
}