import java.util.Scanner;


public class PokemonsBattle extends ListOfPokemons{
        String name;
        String type;
        String ability;
        int level;
        int health;
        int attack;
        int defense;

        public PokemonsBattle(String name, String type, String ability, int level, int health, int attack, int defense) {
            this.name = name;
            this.type = type;
            this.ability = ability;
            this.level = level;
            this.health = health;
            this.attack = attack;
            this.defense = defense;
        }

        public static void main(String[] args)  {
            System.out.println("Welcome to the Pokemon Battle!");
            Scanner scanner = new Scanner(System.in);

            System.out.print("Choose a Pokemon: ");
            System.out.print("Choose a Pokemon: ");
            String name = scanner.nextLine();

            ListOfPokemons pokemonCreator = new ListOfPokemons();
            ListOfPokemons pokemon = pokemonCreator.createPokemon(name);
        

            System.out.println("You chose: " + pokemon.getName() + " (" + pokemon.type + ")");
        }




}
