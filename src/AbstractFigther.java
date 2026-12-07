public abstract class AbstractFigther<W extends Weapon> extends AbstractCharacter implements Figther {
    protected final double baseDmg;
    protected W weapon;

    protected  AbstractFigther(String name, double maxHp, double baseDmg) {
        super(name, maxHp);
        this.baseDmg = baseDmg;
    }

    protected void equip(W w) { weapon = w;}
    public W unequip() {
        W old = weapon;
        weapon = null;
        return old;
    }
    @Override
    public double getDmg() {
        return weapon == null ? baseDmg : weapon.getDmg();//ถ้ามีอาวุธก็มีพลง.ตีเปนอาวุธ ถ้าไม่กะตีปกติ
    }
    @Override
    public void specialAttack(Character target) {
        target.takeHit(1.5 * getDmg()); //สกิลพิเศษเสริมพลังโจมตี
    }
    @Override
    public void useUltimate(Character target) {
        if (weapon != null) target.takeHit(weapon.ultimateSkill());//อันติ
    }

    @Override
    protected void onLevelUp() {
        super.onLevelUp();     // reuse: maxHp เพิ่ม + เลือดเต็ม ***(ถ้าไม่มีจะเป็นไรมั้ยนะ)
    }
}
