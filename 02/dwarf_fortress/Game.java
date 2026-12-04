package dwarf_fortress;


class Animal {
    String name = "";
    int speed = 1;
    int damage = 0;
    int health = 1000;
    boolean isAggressive = false;

    Animal(String n, int speed, boolean isAggressive, int damage) {
        this.name = n;
        this.speed = speed;
        this.isAggressive = isAggressive;
        this.damage = damage;
    }
}


class Weapon {
    String name = "";
    int damage = 0;
    String attackType = "";
    int distance = 1;
    int durability = 100;

    Weapon(String n, int damage, String attackType) {
        this.name = n;
        this.damage = damage;
        this.attackType = attackType;
    }
}


class Dwarf {
    String name = "";
    String fatherName = "";
    int age = 0;
    int speed = 10;
    int health = 5000;
    Weapon weapon;

    Dwarf(String n, String fn, int age) {
        this.name = n;
        this.fatherName = fn;
        this.age = age;
    }

    public String greeting() {
        return String.format(
            "I am %s, son of %s and I am %s years old. I move with %s speed.", 
            this.name,
            this.fatherName, 
            this.age, 
            this.speed
        );
    }

    public String sayAboutWeapon() {
        if (this.weapon == null) {
            return String.format(
                "I am %s and I dont have weapon"
            );
        }

        return String.format(
            "I am %s and I have a %s that %s with a %s damage. It`s %s durable now.",
            this.name,
            this.weapon.name,
            this.weapon.attackType,
            this.weapon.damage,
            this.weapon.durability
        );
    }
}

public class Game {
    public static void main(String[] args) {
        final String ATTACK_TYPE_SLASH = "slash";
        final String ATTACK_TYPE_BASH = "bash";


        Dwarf urist = new Dwarf("Urist", "Durist", 23);

        System.out.println(urist.greeting());


        Weapon sword = new Weapon("Sword", 100, ATTACK_TYPE_SLASH);
        Weapon hummer = new Weapon("Hummer", 900,ATTACK_TYPE_BASH);

        urist.weapon = sword;

        System.out.println(urist.sayAboutWeapon());


        Dwarf gimli = new Dwarf("Gimli", "Gloin", 30);
        
        gimli.weapon = sword;

        System.out.println();
        System.out.println(gimli.greeting());

        // after urist attact
        // gimli weapon become less durable because it is linked to the same object
        urist.weapon.durability -= 10;

        System.out.println(gimli.sayAboutWeapon());
        System.out.println("Wait, what? Why is it damaged? OK, sword is occupied, I will get a hummer.");
        
        gimli.weapon = hummer;

        System.out.println(gimli.sayAboutWeapon());


        Animal dragon = new Animal("Dragon", 20, true, 200);
        System.out.println();
        System.out.println(String.format(
            "I am %s and my aggression is really %s", 
            dragon.name, 
            dragon.isAggressive
        ));
    }
}