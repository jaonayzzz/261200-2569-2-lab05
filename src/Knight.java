public class Knight extends AbstractFigther<Sword>{
    private boolean blocking = false;
    public Knight(String name) { super(name,150,10);}
    public void equipSword(Sword s) { equip(s);}
    public void dash(Character target){ specialAttack(target);}
    public void block() { blocking = true; }
    @Override
    protected double modifyHpDamage(double rest) {
        if (blocking) {
            blocking = false;
            return rest * 0.7;//ลดทอนดาเมจก่อนเข้าเลือด
        }
        return rest;
    }

}
