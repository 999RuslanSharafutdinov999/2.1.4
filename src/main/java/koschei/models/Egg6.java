package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Egg6 {

    //Связывание через поле
//    @Autowired
    private Needle7 needle;

    //Связывание через конструктор
    @Autowired
    public Egg6(Needle7 needle) {
        this.needle = needle;
    }
//    //Связывание через сетттер
//    @Autowired
//    public void setNeedle(Needle7 needle) {
//        this.needle = needle;
//    }

    @Override
    public String toString() {
        return ", в яйце иголка " + needle.toString();
    }
}
