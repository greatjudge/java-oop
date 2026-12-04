package dwarf_fortress;


class Animal {
    String name = "";
    int speed = 1;
    int damage = 0;
    int health = 1000;
    boolean isAggressive = false;
}


class Weapon {
    String name = "";
    int damage = 0;
    String attackType = "";
    int distance = 1;
    int durability = 100;
}


class Dwarf {
    String name = "";
    String fatherName = "";
    int age = 0;
    int speed = 1;
    int health = 5000;
    Weapon weapon = new Weapon();

    public String greeting() {
        return String.format(
            "I am %s, son of %s and I am %s years old. I move with %s speed.", 
            name,
            fatherName, 
            age, 
            speed
        );
    }

    public String sayAboutWeapon() {
        return String.format(
            "I am %s and I have a %s that %s with a %s damage. It`s %s durable now.",
            name,
            weapon.name,
            weapon.attackType,
            weapon.damage,
            weapon.durability
        );
    }
}

public class Game {
    public static void main(String[] args) {
        final String ATTACK_TYPE_SLASH = "slash";
        final String ATTACK_TYPE_BASH = "bash";


        Dwarf urist = new Dwarf();
        urist.name = "Urist";
        urist.fatherName = "Durist";
        urist.age = 23;
        urist.speed = 10;

        System.out.println(urist.greeting());


        Weapon sword = new Weapon();
        sword.name = "Sword";
        sword.damage = 1000;
        sword.attackType = ATTACK_TYPE_SLASH;

        Weapon hummer = new Weapon();
        hummer.name = "Hummer";
        hummer.damage = 900;
        hummer.attackType = ATTACK_TYPE_BASH;

        urist.weapon = sword;

        System.out.println(urist.sayAboutWeapon());

        System.out.println();


        Dwarf gimli = new Dwarf();
        gimli.name = "Gimli";
        gimli.fatherName = "Gloin";
        gimli.age = 30;
        gimli.speed = 10;
        
        gimli.weapon = sword;

        System.out.println(gimli.greeting());

        // after urist attact
        // gimli weapon become less durable because it is linked to the same object
        urist.weapon.durability -= 10;

        System.out.println(gimli.sayAboutWeapon());
        System.out.println("Wait, what? Why is it damaged? OK, sword is occupied, I will get a hummer.");
        
        gimli.weapon = hummer;

        System.out.println(gimli.sayAboutWeapon());


        Animal dragon = new Animal();
        dragon.name = "Dragon";
        dragon.speed = 20;
        dragon.damage = 200;
        dragon.health = 1000;
        dragon.isAggressive = true;

        System.out.println();
        System.out.println(String.format(
            "I am %s and my aggression is really %s", 
            dragon.name, 
            dragon.isAggressive
        ));
    }
}