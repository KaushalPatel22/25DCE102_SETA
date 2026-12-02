package club.app;

import club.model.*;

public class main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        processFreeze(members, "Meera", 20);
        processFreeze(members, "Meera", 15);
        processFreeze(members, "Karan", 30);
        processFreeze(members, "Asha", 10);

        double total = 0;

        for (Membership m : members) {
            total += m.totalFee();
        }

        System.out.println("Memberships created: " +
                           Membership.getCreated());

        System.out.println("Total fees: Rs. " +
                           String.format("%.2f", total));
    }

    public static void processFreeze(
        Membership[] members, String name, int days) {

        for (Membership m : members) {

            if (m.getName().equals(name)) {

                if (m instanceof Freezable) {

                    Freezable f = (Freezable) m;

                    try {
                        f.freeze(days);
                        System.out.println(name + ": frozen "
                            + days + " day(s)");

                    } catch (FreezeLimitException e) {
                        System.out.println(name + ": " + e.getMessage());
                    }

                } else {
                    System.out.println(name +
                        ": freezing not available for " + m.type());
                }

                break;
            }
        }
    }
}