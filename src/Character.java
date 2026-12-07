public interface Character extends Levelable {
    double getMaxHp();
    double getHp();
    double getDmg();
    void takeHit(double dmg);
    void addShield(double amount);
    void restoreHp(double amount);
}
