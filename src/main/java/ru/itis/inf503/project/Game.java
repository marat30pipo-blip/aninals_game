package ru.itis.inf503.project;

import java.util.Random;

public class Game {

    public final static int WIDTH = 1000;
    public final static int HEIGHT = 1000;

    public final static int SQ_WIDTH = 200;
    public final static int SQ_HEIGHT = 200;

    public final static int SQ_X = WIDTH/2-(SQ_WIDTH/2);
    public final static int SQ_Y = HEIGHT/2-(SQ_HEIGHT/2);


    public void run() {
        Random random = new Random();
        int position_Ant = random.nextInt(WIDTH);
        Ant ant = new Ant("муравьишка");
        ant.setStartPosition(position_Ant, 0);
        System.out.println(SQ_X + " "+ SQ_Y);
        int position_Turtle = random.nextInt(WIDTH);
        Turtle turtle = new Turtle("черепашка");
        turtle.setStartPosition(position_Turtle, 0);

        int position_Grasshopper = random.nextInt(WIDTH);
        Grasshopper grasshopper = new Grasshopper("кузнечик");
        grasshopper.setStartPosition(position_Grasshopper, 0);

        int position_Something = random.nextInt(WIDTH);
        Something something = new Something("нечто");
        something.setStartPosition(position_Something, 0);

        int motion = 0;

        while (true) {
            ant.move();
            turtle.move();
            grasshopper.move();
            something.move();

            motion += 1;

            System.out.println("Ход " + motion);

            int x_ant = ant.getX();
            int y_ant = ant.getY();

            int x_turtle = turtle.getX();
            int y_turtle = turtle.getY();

            int x_grasshopper = grasshopper.getX();
            int y_grasshopper = grasshopper.getY();

            int x_something = something.getX();
            int y_something = something.getY();

            System.out.println(turtle.name + " x = " + x_turtle + " y = " + y_turtle);
            System.out.println(ant.name + " x = " + x_ant + " y = " + y_ant);
            System.out.println(grasshopper.name + " x = " + x_grasshopper + " y = " + y_grasshopper);
            System.out.println(something.name + " x = " + x_something + " y = " + y_something);
            System.out.println();

            if (x_turtle > SQ_X && x_turtle < SQ_X+SQ_HEIGHT & y_turtle > SQ_Y && x_turtle < SQ_Y+SQ_WIDTH) {
                System.out.println("Победила черепаха");
                break;
            }
            if (x_ant > SQ_X && x_ant < SQ_X+SQ_HEIGHT & y_ant > SQ_Y && x_ant < SQ_Y+SQ_WIDTH) {
                System.out.println("Победил муравей");
                break;
            }
            if (x_grasshopper > SQ_X && x_grasshopper < SQ_X+SQ_HEIGHT & y_grasshopper > SQ_Y && x_grasshopper < SQ_Y+SQ_WIDTH) {
                System.out.println("Победил кузнечик");
                break;
            }
            if (x_something > SQ_X && x_something < SQ_X+SQ_HEIGHT & y_something > SQ_Y && x_something < SQ_Y+SQ_WIDTH) {
                System.out.println("Победил нечто");
                break;
            }
        }
    }
}
