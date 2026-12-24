package prototypepattern;

import java.util.HashMap;
import java.util.Map;

public class GameCharacterRegistry {
    private final Map<String,GameCharacter> prototype= new HashMap<>();

    public void register(String key, GameCharacter character){
        prototype.put(key,character);
    }

    public GameCharacter getCharacter(String key){
        GameCharacter original = prototype.get(key);

        if (original == null) {
            throw new IllegalArgumentException("Character not found: " + key);
        }

        return original.cloneCharacter();
    }
}
