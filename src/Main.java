public class Main {
    public static void main(String[] args) {
        Hero[] heroes = {
            new Hero(new Player("Arus", 30, TypeHero.WIZARD)),
            new Hero(new Player("Baldur", 35, TypeHero.WARRIOR)),
            new Hero(new Player("Shifu", 50, TypeHero.MONK)),
            new Hero(new Player("Hanzo", 28, TypeHero.NINJA))
        };

        for (Hero hero : heroes) {
            hero.attack();
        }
    }
}
