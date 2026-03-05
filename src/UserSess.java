public class UserSess {

    private static String curUser = null;   //logini yapilan kullanici

    public static void login(String username){
        curUser = username;
    }
    /**/
    public static boolean isLogged(){
        return curUser != null;
    }
    /**/
    public static String getCurUser(){return curUser;}

    private static Difficulty difficulty = Difficulty.NOVICE;
    public static void setDifficulty(Difficulty d){difficulty = d;}
    public static Difficulty getDifficulty(){return difficulty;}
}
