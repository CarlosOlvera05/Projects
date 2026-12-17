import java.util.Arrays;

public class ListOfPokemons {
        String name;
        String type;
        String ability;
        int level;
        int health;
        int attack;
        int defense;

    public ListOfPokemons() {

    }

    public ListOfPokemons createPokemon(String name) {
        this.name = name;
        String[] FirePokemon = {"Charmander", "Vulpix", "Growlithe"};
        if (Arrays.asList(FirePokemon).contains(name)){
            return new FirePokemon(name);
        }

        String [] WaterPokemon = {"Squirtle", "Psyduck", "Poliwag"};
        if (Arrays.asList(WaterPokemon).contains(name)){
            return new WaterPokemon(name);
        }

        String[] GrassPokemon = {"Bulbasaur", "Oddish", "Exeggcute"};
        if (Arrays.asList(GrassPokemon).contains(name)){
            return new GrassPokemon(name);
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

}

 class FirePokemon extends ListOfPokemons {

    int fireAttack = 15;

    public FirePokemon(String name) {
        this.name = name;
        this.type = "Fire";
        this.ability = "Blaze";
        this.level = 5;
        this.health = 39;
        this.attack = 52;
        this.defense = 43;
    }

    public int attack(){
        return this.attack;
    }

    public int getFireAttack() {
        return this.attack + this.fireAttack;
    }
}

class WaterPokemon extends ListOfPokemons {
    public WaterPokemon(String name) {
        this.name = name;
        this.type = "Water";
        this.ability = "Torrent";
        this.level = 5;
        this.health = 44;
        this.attack = 48;
        this.defense = 65;
    }
}

class GrassPokemon extends ListOfPokemons {
    public GrassPokemon(String name) {
        this.name = name;
        this.type = "Grass";
        this.ability = "Overgrow";
        this.level = 5;
        this.health = 45;
        this.attack = 49;
        this.defense = 49;
    }
}
