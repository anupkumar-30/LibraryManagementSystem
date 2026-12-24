import prototypepattern.GameCharacter;
import prototypepattern.GameCharacterRegistry;
import prototypepattern.Weapon;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Weapon sword = new Weapon("Sword", 20);

        GameCharacter warrior =
                new GameCharacter("Warrior", 100, 50, sword);

        GameCharacter clone = warrior.cloneCharacter();
        clone.getWeapon().setDamage(100);

        System.out.println(warrior.getWeapon().getDamage());
        System.out.println(clone);

        /***-------------------------------------/
         *
         */

        GameCharacter warrior1 = new GameCharacter(
                "Warrior", 100, 50, new Weapon("Sword", 20)
        );

        GameCharacterRegistry registry = new GameCharacterRegistry();

        registry.register("warrior", warrior1);

        GameCharacter copy1 = registry.getCharacter("warrior");
        GameCharacter copy2 = registry.getCharacter("warrior");

        copy1.setHealth(50);
        copy1.getWeapon().setDamage(100);

        System.out.println(warrior1.getHealth());
        System.out.println(warrior1.getWeapon().getDamage());

        System.out.println(copy1.getHealth());
        System.out.println(copy1.getWeapon().getDamage());

        System.out.println(copy2.getHealth());
        System.out.println(copy2.getWeapon().getDamage());

        registry.register("warrior1",warrior1);

        GameCharacter copy3 = registry.getCharacter("warrior1");

        copy3.setHealth(50);
        copy3.getWeapon().setDamage(100);
        System.out.println(warrior1.getHealth());
        System.out.println(warrior1.getWeapon().getDamage());

    }
}