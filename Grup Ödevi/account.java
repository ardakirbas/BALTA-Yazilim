public class account {
    public String name;
    public int number;
    public double money;
    public boolean isactive;

    public account(String name, int number, double money) {
        this.name = name;
        this.number = number;
        this.money = money;
        this.isactive = true;
    }

    public boolean getisactive() {
        return isactive;
    }
    public void displayinfo(){
        String state=isactive? "active":"passive";
        System.out.println("Account owner:"+name);
        System.out.println(("Number:")+number);
        System.out.println("Balance"+money);
        System.out.println("State:"+isactive);
        }
    public void displayrow() {
        String state = isactive ? "active" : "passive";
        System.out.println(name + "|" + number + "|" + money + "|" + state);
    }
    public void deposit(double amount) {
        if (isactive == true && amount > 0) {
            money = money + amount;
            System.out.println("işleminiz gerçekleştirildi.");
            System.out.println("New balance:"+money);
        } else {
            System.out.println("İşleminiz gerçekleştirilemedi");
        }
    }
    public void withdraw(double amount2){
            if (isactive==true && amount2>0 && money>=amount2) {
                money = money - amount2;
                System.out.println("işleminiz gerçekleşmiştri");
                System.out.println("New balance:"+money);
            }else {
                System.out.println("işleminiz gerçekleştirilemedi");
            }
    }
}
