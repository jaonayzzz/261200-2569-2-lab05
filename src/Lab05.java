public class Lab05 {
    public static void main(String[] args) {
        Knight knight = new Knight("Arthur");
        Wizard wizard = new Wizard("Merlin");
        Healer healer = new Healer("Mia");

        knight.equipSword(new IronSword());
        wizard.equipWand(new OakWand());
        healer.equipHealerWand(new CrystalHealerWand());

        IO.println("--- 1) invisible: กันได้ครั้งเดียว ---");
        wizard.invisible();
        knight.specialAttack(wizard);
        IO.println(wizard);          // HP เท่าเดิม
        knight.specialAttack(wizard);
        IO.println(wizard);          // HP ลดลง

        IO.println("--- 2) healer ช่วย: โล่ + ฮีล ---");
        healer.giveShield(wizard);
        healer.healAllies(wizard);
        IO.println(wizard);

        IO.println("--- 3) block ของ Knight (ลด 30%) ---");
        knight.block();
        wizard.castSpell(knight);
        IO.println(knight);
        knight.dash(wizard);

        IO.println("--- 4) ultimate + unequip ---");
        wizard.useUltimate(knight);
        IO.println(knight);
        Wand old = wizard.unequip();     //ถอด Wand ออก
        wizard.useUltimate(knight);      // ไม่มีอาวุธ = ไม่มีผล


        IO.println("--- 5) levelUp + polymorphism ---");
        healer.resetToMaxHp(knight);
        Character c = knight;            // Knight <: Fighter <: Character
        c.levelUp();
        IO.println(c);
        IO.println(old.getDmg());
        old.levelUp();
        IO.println(old.getDmg());        // อาวุธแรงขึ้น
    }
}
