class Computer{

    public void playMusic(){
        System.out.println("playing Music....");
    }
    public String getMePen(int cost){
        if(cost >= 10){
            return "pen";
        }
    return "Nothing";
    }
}

class Methods {
    public static void main(String[] args) {
        Computer comp = new Computer();
        comp.playMusic();
        String str = comp.getMePen(2);
        System.out.println(str);
    }
}
