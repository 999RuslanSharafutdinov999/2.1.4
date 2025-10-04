package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Duck5 {

//    //Связывание через поле
//    @Autowired
    private Egg6 egg;
//
//    //Связывание через конструктор
//
//    public Duck5(Egg6 egg) {
//        this.egg = egg;
//    }
//
//    Связывание через сеттер
    @Autowired
    public void setEgg(Egg6 egg) {
        this.egg = egg;
    }

    @Override
    public String toString() {
        return ", в утке яйцо " + egg.toString();
    }
}
