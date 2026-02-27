public class DynamicEntities {
    static void main(){

        Person person = new Person("Layla",2);
        Vehicle vehicle = new Vehicle("Ferrari","Car");
        Device device = new Device("Asus vivoBook 15");

        person.describe();
        person.interAct();
        person.performAction();
        System.out.println("----");

        vehicle.describe();
        vehicle.interAct();
        vehicle.performAction();
        System.out.println("----");

        device.describe();
        device.interAct();
        device.performAction();



    }

}
