public class GameCharacter {

    String name;
    int health;
    int damage;

    public GameCharacter(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }

    public void attack(GameCharacter enemy) {

        if (!this.isAlive()) {
            System.out.println(name + " не может атаковать, отбросил тапки.");
            return;
        }

        if (!enemy.isAlive()) {
            System.out.println(enemy.name + " уже умер.");
            return;
        }

        System.out.println(name + ": Чики-брики!");
        System.out.println(name + " атакует " + enemy.name);

//        enemy.health = enemy.health - damage;
        enemy.health =  Math.max(0, enemy.health - damage);

//        if (enemy.health < 0) {
//            Math.max(0, enemy.health);
//            //enemy.health = 0;
//        }

        System.out.println(enemy.name + " получил " + damage + " урона.");

        if (!enemy.isAlive()) {
            System.out.println(enemy.name + " откинулся.");
        }
    }

    public void heal(int amount) {

        if (!this.isAlive()) {
            System.out.println(name + " нельзя лечить, до Чики-Брикался.");
            return;
        }

        health = health + amount;

        System.out.println(name + " восстановил " + amount + " здоровья.");
    }

    public boolean isAlive() {
         return health > 0;
//        if (health > 0) {
//            return true;
//        } else {
//            return false;
//        }
    }

    public void printStatus() {


        System.out.println("Имя: " + name);
        System.out.println("Здоровье: " + health);
        System.out.println("Урон: " + damage);
        System.out.println("Жив: " + isAlive());

    }
}