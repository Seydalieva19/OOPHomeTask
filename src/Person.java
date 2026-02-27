public class Person extends Entity implements Actable {
    int age;

    public Person(String name, int age){
        super(name);
        this.age = age;
    }

    @Override
    public void describe(){
        System.out.println("Name:" + this.name + "\nAge:" + this.age);
    }

    @Override
    public void interAct(){
        System.out.println(this.name + " said hello");
    }

    @Override
    public void performAction(){
        System.out.println(this.name + " is learning");
    }


}
