package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Wood3 {
    //Связывание через поле

    private Rabbit4 rabbit;
    //Связывание через конструктор
    @Autowired
    public Wood3(Rabbit4 rabbit) {
        this.rabbit = rabbit;
    }
//    //Связывание через сеттер
//
//    public void setRabbit(Rabbit4 rabbit) {
//        this.rabbit = rabbit;
//    }

    @Override
    public String toString() {
        return ", на дереве заяц " + rabbit.toString();
    }
}
