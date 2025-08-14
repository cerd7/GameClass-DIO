public enum TypeHero {
    WARRIOR, WIZARD, MONK, NINJA;

    public String getAttackDescription() {
        switch (this) {
            case WIZARD:
                return "magia";
            case WARRIOR:
                return "espada";
            case MONK:
                return "artes marciais";
            case NINJA:
                return "shuriken";
            default:
                return "ataque desconhecido";
        }
    }

    @Override
    public String toString() {
        switch (this) {
            case WIZARD:
                return "mago";
            case WARRIOR:
                return "guerreiro";
            case MONK:
                return "monge";
            case NINJA:
                return "ninja";
            default:
                return super.toString();
        }
    }
}
