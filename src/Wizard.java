public class Wizard extends AbstractFigther<Wand>{
    private boolean invisible = false;
    public Wizard(String name) { super(name, 90, 15); }
    public void equipWand(Wand w) { equip(w); }
    public void castSpell(Character target) { specialAttack(target); }
    public void invisible() { invisible = true; }
    @Override
    public void takeHit(double dmg) {
        if (invisible) {          // ดาเมจเป็น 0 ทั้งก้อน โล่ไม่ลด
            invisible = false;    // มีผลครั้งเดียว
            return;
        }
        super.takeHit(dmg);
    }
}
