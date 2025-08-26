enum Status{
    Running,success,Failed,Rejected
}

public class Enum {
    public static void main(String[] args) {
        Status s = Status.Running;
        System.out.println(s);

        System.out.println(s.ordinal());

        Status[] ss = Status.values();
        System.out.println(ss);

        for(Status t : ss){
            System.out.println(t + " : " + t.ordinal());
        }

    }
}
