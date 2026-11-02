package LeetCode;

public class TbankThee {
    static void main() {
        System.out.println(TbankThee.gameKirill(new int[]{3, 5}, new int[]{1, 2, 5, 6, 7}));
    }

    public static int gameKirill(int[] massOne, int[] massShag) {
        int[][] gameZone = new int[massOne[0]][massOne[0]];

        for (int j = 0; j < massShag.length; j++) {
            int a = 0, b = 0;
            if (massOne[0] >= massShag[j]) {
                a = 0;
                b = massShag[j] - 1;
                gameZone[a][b] = massShag[j];
            } else if (massShag[j] % massOne[0] != 0) {
                a = massShag[j] / massOne[0];
                b = (massShag[j] % massOne[0]) - 1;
                gameZone[a][b] = massShag[j];
            } else {
                a = massShag[j] / massOne[0] - 1;
                b = massOne[0] - 1;
                gameZone[a][b] = massShag[j];
            }
            if (chekWin(gameZone) && j >= 2) {
                return massShag[j];
            }
        }
        return -1;
    }

    private static boolean chekWin(int[][] gameZone) {

        for (int i = 0; i < gameZone.length; i++) {
            int j = 0;
            while (j < gameZone.length && gameZone[i][j] != 0)
                j++;
            if (j == gameZone.length) return true;
        }

        for (int j = 0; j < gameZone.length; j++) {
            int i = 0;
            while (i < gameZone.length && gameZone[i][j] != 0)
                i++;
            if (i == gameZone.length) return true;
        }

        int i = 0;
        while (i < gameZone.length && gameZone[i][i] != 0)
            i++;
        if (i == gameZone.length) return true;

        i = 0;
        while (i < gameZone.length && gameZone[i][gameZone.length - 1 - i] != 0)
            i++;
        return i == gameZone.length;
    }
}
