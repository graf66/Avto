package org.example;
//2. В классе автомобиль надо объявить параметры: название, мощность двигателя, тип кузова,
public class автомобиль {
    String name;
    int engine_power;
    String body_type;
    int maximum_speed;
    String color;

    //5. В классе автомобиль сделать метод где будет вызываться фраза ВРУМ-ВРУМ
    public void vrum() {
        System.out.println("ВРУМ-ВРУМ");
    }

    //6. В классе автомобиль сделать метод где будет вызываться фраза БИП-БИП
    public void bip() {
        System.out.println("БИП-БИП");
    }

    //7. В классе автомобиль сделать метод где будет вызываться фраза ВВУУУУУИИИИУУУУУУУУУ
    public void vuuu() {
        System.out.println("ВВУУУУУИИИИУУУУУУУУУ");
    }

    //8. В классе автомобиль сделать метод где будут показаны все параметры автомобиля.
    public void params() {
        System.out.println("name");
        System.out.println("engine_power");
        System.out.println("body_type");
        System.out.println("maximum_speed");
        System.out.println("color");
    }

    // 3.В классе автомобиль сделать конструктор пустой и со всеми параметрами.
    public автомобиль(String name, int engine_power, String body_type, int maximum_speed, String color) {
        this.name = name;
        this.engine_power = engine_power;
        this.body_type = body_type;
        this.maximum_speed = maximum_speed;
        this.color = color;
    }

    public автомобиль() {
    }

    //4. в классе конструктор сделать все геттеры и сеттеры.
    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setBody_type(String body_type) {
        this.body_type = body_type;
    }

    public void setMaximum_speed(int maximum_speed) {
        this.maximum_speed = maximum_speed;
    }

    public void setEngine_power(int engine_power) {
        this.engine_power = engine_power;
    }

    public String getColor() {
        return color;
    }

    public int getMaximum_speed() {
        return maximum_speed;
    }

    public String getBody_type() {
        return body_type;
    }

    public int getEngine_power() {
        return engine_power;
    }

    public String getName() {
        return name;
    }

    public boolean div() {
        //if (maximum_speed >= 100 && maximum_speed <= 200);
        //else {
        // boolean bip;
        //System.out.println("БИП-БИП");
        //}
        //if (maximum_speed < 100) ;
        //else {
        //boolean bip;
        // System.out.println("ВВУУУУУИИИИУУУУУУУУУ");
        //}
        if (maximum_speed > 100) ;
        else {
            boolean bip;
            System.out.println("ВРУМ-ВРУМ");
        }
    }
}

