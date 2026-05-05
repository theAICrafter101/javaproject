import java.util.ArrayList;
import java.util.List;

public class Group extends Unit {

    private final String groupName;
    private final String bossName;
    private final List<UnitIF> children;

    public Group(String groupName, String bossName, int level) {
        super(level);
        this.groupName = groupName;
        this.bossName = bossName;
        this.children = new ArrayList<>();
    }

    @Override
    public String getName() {
        return groupName;
    }

    @Override
    public void add(UnitIF unit) {
        unit.setLevel(getLevel() + 1);
        if (unit instanceof Group g) {
            g.relevelSubtree();
        }
        children.add(unit);
    }

    @Override
    public void remove(UnitIF unit) {
        children.remove(unit);
    }

    @Override
    public void print() {
        System.out.println(indent() + "Group: " + groupName + ", boss's name: " + bossName);
        for (UnitIF child : children) {
            child.print();
        }
    }

    public Group findGroupByName(String name) {
        if (groupName.equals(name)) {
            return this;
        }
        for (UnitIF child : children) {
            if (child instanceof Group g) {
                Group found = g.findGroupByName(name);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    public boolean removePersonByName(String personName) {
        for (int i = 0; i < children.size(); i++) {
            UnitIF child = children.get(i);
            if (child instanceof Person p) {
                if (p.getName().equals(personName)) {
                    children.remove(i);
                    return true;
                }
            } else if (child instanceof Group g) {
                if (g.removePersonByName(personName)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void relevelSubtree() {
        for (UnitIF child : children) {
            child.setLevel(getLevel() + 1);
            if (child instanceof Group g) {
                g.relevelSubtree();
            }
        }
    }
}
