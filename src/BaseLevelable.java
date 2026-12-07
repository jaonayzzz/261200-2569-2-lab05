
public abstract class BaseLevelable implements Levelable {
    protected int level = 1;

    @Override
    public int getLevel() { return level; }

    @Override
    public void levelUp() {
        level++;
        onLevelUp();
    }


    protected abstract void onLevelUp();
}
