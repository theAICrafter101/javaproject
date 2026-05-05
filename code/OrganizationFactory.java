public class OrganizationFactory {

    public static Group buildHardCodedOrganization() {
        Group root = new Group("Top management", "Scrooge McDuck", 0);

        root.add(new Person("Grandma Duck", "secretary", 1));

        Group marketing = new Group("Marketing", "Donald Duck", 1);
        marketing.add(new Person("Gus Goose", "", 2));

        Group softwareDev = new Group("Software Development", "Daisy Duck", 1);
        softwareDev.add(new Person("Huey Duck", "", 2));
        softwareDev.add(new Person("Dewey Duck", "", 2));
        softwareDev.add(new Person("Louie Duck", "", 2));

        Group customerSupport = new Group("Customer Support", "Gladstone Gander", 1);
        customerSupport.add(new Person("Gyro Gearloose", "", 2));
        customerSupport.add(new Person("Magica De Spell", "", 2));
        customerSupport.add(new Person("Launchpad McQuack", "", 2));

        root.add(marketing);
        root.add(softwareDev);
        root.add(customerSupport);

        return root;
    }
}
