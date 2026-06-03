public class Main {
    public static void main(String[] args) {

        Employee[] employees = {

                new FullTimeEmployee(
                        1,
                        "An",
                        15000000),

                new PartTimeEmployee(
                        2,
                        "Bình",
                        80,
                        50000)
        };

        for (Employee e : employees) {

            e.showInfo();

            System.out.println(
                    "Lương: "
                            + e.calculateSalary());

            if (e instanceof BonusEligible) {

                BonusEligible bonus =
                        (BonusEligible) e;

                System.out.println(
                        "Thưởng: "
                                + bonus.calculateBonus());
            }
            else {
                System.out.println(
                        "Không có thưởng");
            }

            System.out.println("----------------");
        }
    }
}