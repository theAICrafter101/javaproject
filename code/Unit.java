public abstract class Unit implements UnitIF {

    private int level;

    protected Unit(int level) {
        this.level = level;
    }

    @Override
    public void add(UnitIF unit) {
        throw new UnsupportedOperationException("Add not supported for this unit type.");
    }

    @Override
    public void remove(UnitIF unit) {
        throw new UnsupportedOperationException("Remove not supported for this unit type.");
    }

    @Override
    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public int getLevel() {
        return level;
    }

    protected String indent() {
        return "  ".repeat(Math.max(0, level));
    }
}
