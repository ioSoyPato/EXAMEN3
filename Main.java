import java.awt.image.AreaAveragingScaleFilter;
import java.util.Arrays;

public class Main{
  static void main() {
    // Problema 1:
    ArrayGroup MyArray = new ArrayGroup(10);
    boolean added = MyArray.add("Primero");
    System.out.println(added);
    added = MyArray.add("Primero");
    System.out.println(added);
    boolean search = MyArray.contains("Primero");
    System.out.println(search);
    search = MyArray.contains("Segundo");
    System.out.println(search);

    ArrayGroup MyNewArray = new ArrayGroup(1);
    boolean limit = MyNewArray.add("Primero");
    System.out.println(limit);

    limit = MyNewArray.add("Segundo");
    System.out.println(limit);

    System.out.println("problema 2");


    // Problema 2
    Vector MyVector = new Vector();
    MyVector.set(0,1);
    MyVector.set(1,2);
    MyVector.set(2,3);
    System.out.println(MyVector.get(2));

    System.out.println(MyVector.length());
    double magnitud = MyVector.magnitud();

    System.out.println(magnitud);
    System.out.println(MyVector.get(1));

    System.out.println(MyVector);

    System.out.println("problema 3");

    // Problema 3
    Telephone MyTelephone = new Telephone("3317639823");
    System.out.println(MyTelephone);
    Workphone MyWorkPhone = new Workphone(MyTelephone, 0, 0);
    System.out.println(MyWorkPhone);

    Workphone MyWorkPhone2 = new Workphone(MyTelephone, 123, 52);
    System.out.println(MyWorkPhone2);

    Workphone MyWorkPhone3 = new Workphone(MyTelephone, 0, 52);
    System.out.println(MyWorkPhone3);

    Workphone MyWorkPhone4 = new Workphone(MyTelephone, 123, 0);
    System.out.println(MyWorkPhone4);

  }






}