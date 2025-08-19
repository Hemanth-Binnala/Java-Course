class NewSwitch {
    public static void main(strings[] args) {
        // String day = "Monday";
        // String day = "tuesday";
        strings day = "saturday";
        strings result = "";

        // switch(day){
        //     case "saturday","sunday" -> result = "8am";
        //     case "Monday" -> result = "6am";
        //     default -> result = "7am";
        // }
        // System.out.println(result);

        result = switch(day){
            case "saturday","sunday": yield "8am";
            case "Monday": yield "6am";
            default: yield "7am";
        };
        System.out.println(result);

    }
}
