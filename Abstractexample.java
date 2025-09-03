abstract class college {
    abstract void register();

    abstract void Infrastructure();

    abstract void Students();

    abstract void Staff();

    void medicalfacility() {
        System.out.println("Medical facilities are optional");
    }
}
    class KIETT extends college {
        void register() {
            System.out.println("Kiet is registered with AKTU");
        }

        void Infrastructure() {
            System.out.println("Kiet has digtal class room and labs");
        }

        void Students() {
            System.out.println("Admissions through counselling");
        }

        void Staff() {
            System.out.println("Kiet has well trained staff");
        }

        void medicalfacility() {
            System.out.println("Kiet has its own hospital inside campus");
        }
    }

public class Abstractexample {
    public static void main(String[] args) {
        college cg;
        cg=new KIETT();
        cg.register();
        cg.Infrastructure();
        cg.Students();
        cg.Staff();
        cg.medicalfacility();
    }

}
