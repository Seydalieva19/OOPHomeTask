public class Device extends Entity implements Actable {
    boolean isOn;

    public Device(String name) {
        super(name);
        this.isOn = true;
    }

    @Override
    public void describe(){
        System.out.println("Device:" + this.name);
    }

    @Override
    public void interAct(){
        if(isOn){
            System.out.println(this.name + " Power on");
        }else{
            System.out.println(this.name + " Power off");
        }
    }

    @Override
    public void performAction(){
        if(isOn){
            System.out.println(this.name + " is performing its function.");
        }else{
            System.out.println(this.name + " is turned off.");
        }

    }


}

