public class Vehicle extends Entity implements Actable{
    String type;

    public Vehicle(String name, String type) {
        super(name);
        this.type = type;
    }

    @Override
    public void describe(){
        System.out.println("Vehicle type:"+ this.type + "\nName:" + this.name);
    }

    @Override
    public void interAct(){
        System.out.println(this.name + " started");
    }

    @Override
    public void performAction(){
        System.out.println(this.name + " is moving. ");
    }





}
