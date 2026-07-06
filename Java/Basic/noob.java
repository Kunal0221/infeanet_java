package Basic;

public class noob extends child{
    static void main(String[] args) {
        System.out.println("Kya aap Chulbul Pande hoo ?");
        child c = new child();
        c.use();
    }

    public static void temp() {
        System.out.println("i have come all the way from Basic class");
    }
}

class child extends parent {
    child() {
        System.out.println("Are kamal karte ho pande jiiii..");
        System.out.println("Hum pyar me itne behe gaye ki hum khudko hi sawal puchne lage !!!");
    }
}
class parent {
    void use(){
        System.out.println("Hume aksar log Robinhood pande kehekar bulate hain");
        System.out.println("chalo so jao varna itni goli marenge itni goli marenge ki goliyaan hi khatam ho jaye");
    }
}