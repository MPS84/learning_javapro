package lesson_one;

import java.util.ArrayList;

public class Box {
    private ArrayList childBox;
    private final String boxType;

    public Box() {
        this.childBox = new ArrayList();
        this.boxType = "Разное";
    }

    @Test(priority = 1, description = "Тип коробки")
    public String GetBoxType() {
        System.out.println("Реализация GetBoxType");
        return this.boxType;
    }

    @Test(priority = 2, description = "Количество вложенных коробок")
    public long GetChildBoxCount() {
        System.out.println("Реализация GetChildBoxCount");
        return this.childBox.stream().count();
    }

    @BeforeSuite()
    public static void InitialBox() {
        System.out.println("BeforeSuite InitialBox");
    }

    @AfterSuite()
    public static void FinalizeBox() {
        System.out.println("AfterSuite FinalizeBox");
    }

    //@BeforeSuite()
    //public static void FinalizeBoxDuplicate() {
    //    System.out.println("AfterSuite FinalizeBox Duplicate");
    //}


}
