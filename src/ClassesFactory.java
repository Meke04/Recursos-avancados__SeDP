public class ClassesFactory {

    public static Classes getClasse(ClasseType type) {

        if (type.equals(ClasseType.DPS2)) {
            return new DPS2();
        } else if (type.equals(ClasseType.Healer2)) {
            return new Healer2();
        }
        return new Tank2();


    }

}
