package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Rabbit4 {

    //Связывание через поле
    @Autowired
    private Duck5 duck;

//    //Связывание через конструктор
//
//    public Rabbit4(Duck5 duck) {
//        this.duck = duck;
//    }
//
//
//    //Связывание через сеттер
//    public void setDuck(Duck5 duck) {
//        this.duck = duck;
//    }

    @Override
    public String toString() {
        return ", в зайце утка " + duck.toString();
    }
}
