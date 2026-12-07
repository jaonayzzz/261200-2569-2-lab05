public class CrystalHealerWand extends BaseLevelable implements HealerWand{
    private double healAmount = 30;
    @Override public double getHealAmount() {return healAmount;}
    @Override public void onLevelUp() {healAmount += 10;}

}
