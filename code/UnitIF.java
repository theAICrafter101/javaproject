public interface UnitIF {

    void print();

    void add(UnitIF unit) throws UnsupportedOperationException;

    void remove(UnitIF unit) throws UnsupportedOperationException;

    String getName();

    void setLevel(int level);

    int getLevel();
}
