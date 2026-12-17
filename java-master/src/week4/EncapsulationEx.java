package week4;

class Student {
    int sid;
    String name;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public class EncapsulationEx {
        public static void main(String[] args) {
            Student obj = new Student();
            obj.sid = -127;
            obj.name = "teja";
            System.out.println(obj.sid);
            System.out.println(obj.name);


        }
    }
}
