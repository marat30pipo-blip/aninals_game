package ru.itis.inf503.project;

import java.util.Random;

public class Something extends Amimal {
    public Something(String name) {
        // вызов конструктора предка
        super(name);
    }

    @Override
    public void move() {
        Random random = new Random();
        // получаем псевдослучайное число от 0 .. 3
        int direction = random.nextInt(4);
        // 0 - назад, 1 - вправо, 2 - вперед, 3 - влево
        int koord = random.nextInt(1000);
        int difference = random.nextInt(1000);
        switch (direction) {
            case 0:
                if (y > 0 && (y - koord) > 0) y-=koord; break;
            case 1:
                if (x < Game.WIDTH && (x + koord) < Game.WIDTH) x += koord; break;
            case 2:
                if (y < Game.HEIGHT && (y + koord) < Game.HEIGHT) y += koord; break;
            case 3:
                if (x > 0 && (x - koord) > 0) x -= koord; break;
        }
    }

}