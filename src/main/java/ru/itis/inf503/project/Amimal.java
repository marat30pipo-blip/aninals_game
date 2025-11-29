package ru.itis.inf503.project;

public abstract class Amimal {
    public String name;
    protected int x;
    protected int y;

    public Amimal(String name) {
        this.name = name;
        x = 0;
        y = 0;
    }

    public void setStartPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract void move();

    // префикс get имя члена класса с заглавной буквы
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
