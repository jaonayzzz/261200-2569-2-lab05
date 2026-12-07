public class Healer extends AbstractCharacter{
    public static final double Fixed_Dmg =5;
    private HealerWand wand;

    public void equipHealerWand(HealerWand hw) { wand = hw;}
    public HealerWand unequip(){
        HealerWand old = wand;
        wand = null;
        return old;
    }
    public Healer(String name) { super(name, 100);}
    @Override public double getDmg(){ return Fixed_Dmg;}
    public void giveShield(Character target){
        target.addShield(10.0*level);
    }//เพิ่มโล่เป้าหมาย
    public void healAllies(Character target){
        if(wand != null){ target.restoreHp( wand.getHealAmount());}
    }//ฮีลเป้าหมาย
    public void resetToMaxHp(Character target){
        target.restoreHp(getMaxHp());
    }//รีเลือด
}
