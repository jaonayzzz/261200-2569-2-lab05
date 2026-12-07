public class AbstractWeapon extends BaseLevelable implements Wand{
    protected double dmg;
    protected AbstractWeapon(double dmg) { this.dmg = dmg; }
    @Override public double getDmg() { return dmg; }
    @Override public double ultimateSkill() { return 5.0 * getDmg(); }   // 500%

    @Override protected void onLevelUp() { dmg += 5; }
}
