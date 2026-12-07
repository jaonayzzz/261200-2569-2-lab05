public abstract class AbstractCharacter extends BaseLevelable implements Character {
    protected final String name;
    protected double maxHp;
    protected double hp;
    protected double shield = 0;

    protected AbstractCharacter(String name, double maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
    }
    @Override
    public double getMaxHp(){ return maxHp;}
    @Override
    public double getHp(){ return hp;}

    @Override
    public void takeHit(double dmg) {
        double absorbed = Math.min(shield, dmg);   // โล่ก่อนเลือด
        shield -= absorbed; //หักออกจากโล่ก่อน
        double rest = dmg - absorbed; //ดาเมจส่วนเกินจากโล่จะเอามาลบตรงนี้
        if (rest > 0) {
            hp = Math.max(0, hp - modifyHpDamage(rest));
        }
    }
    //ปรับดาเมจที่จะเข้าเลือด (หลังโล่หมด)
    protected double modifyHpDamage(double rest) { return rest; }
    @Override
    public void addShield(double amount) { shield += amount;}//เพิ่มโล่
    @Override
    public void restoreHp(double amount) { hp = Math.min(maxHp, hp + amount);}//จะฮีลเนี้ยมันไม่ควรฮีลล้นเลือดเต็ม
    @Override
    protected void onLevelUp(){
        maxHp += 20;
        hp = maxHp;//พอเวลอัปก็ลวดรีเลือดเลย
    }
    @Override
    public String toString() {
        return name + " [Lv" + level + ", HP " + hp + "/" + maxHp + ", Shield " + shield + "]";
    }

}
