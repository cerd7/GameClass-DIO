public class Hero implements HeroSkills {
    private Player player;

    public Hero(Player player) {
        this.player = player;
    }

    @Override
    public void attack() {
        String tipo = player.getType().toString();
        String ataque = player.getType().getAttackDescription();
        System.out.println("o " + tipo + " atacou usando " + ataque);
    }

    // Getters
    public String getName() {
        return player.getName();
    }

    public int getAge() {
        return player.getAge();
    }

    public TypeHero getType() {
        return player.getType();
    }
}
