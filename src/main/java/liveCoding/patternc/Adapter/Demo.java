package liveCoding.patternc.Adapter;

public class Demo {
    static void main() {
        RoundHole hole = new RoundHole(5);
        RoundPeg peg = new RoundPeg(5);
        //Все работает
        if (hole.fits(peg))
            System.out.println("Колышко проходит");

        SquarePeg squarePeg = new SquarePeg(10);
        //todo Это решение не пройдет т.к у нас разные типы
        // нужно подставить адаптер
        //hole.fits(squarePeg);

        SquarePegAdapter squarePegAdapter = new SquarePegAdapter(squarePeg);
        if(hole.fits(squarePegAdapter))
            System.out.println("Решение проходит т.к мы подставили наш адаптер в этот метод");

    }
}
