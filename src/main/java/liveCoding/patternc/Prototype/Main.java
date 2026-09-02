package liveCoding.patternc.Prototype;

public class Main {
    static void main() {
        Sheep blackSheep = new BlackSheep("Boba");
        Sheep whiteSheep = new WhiteSheep("Ska");

        Sheep cloneBlackSheep = blackSheep.clone();
        Sheep cloneWhiteSheep = whiteSheep.clone();

        cloneBlackSheep.setName("Clark");
        cloneWhiteSheep.setName("Klarc");

        System.out.println(blackSheep.getName() + " " + whiteSheep.getName());
        System.out.println(cloneBlackSheep.getName() + " " + cloneWhiteSheep.getName());
    }
}
