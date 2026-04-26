package app;

import repository.*;
import service.*;
import util.DBInitializer;

public class HospitalApp {

    public static void main(String[] args) {

        DBInitializer.initialize();

        UserRepository userRepo = new UserRepository();
        AppointmentRepository appointmentRepo = new AppointmentRepository();
        BillRepository billRepo = new BillRepository();

        UserService userService = new UserService(userRepo);
        AppointmentService appointmentService =
                new AppointmentService(appointmentRepo, userRepo);
        BillingService billingService =
                new BillingService(billRepo, userRepo);
        AuthService authService = new AuthService(userRepo);

        if (userRepo.getAllUsers().isEmpty()) {
            userService.signupAdmin("Admin", "admin", "123");
            System.out.println("Default admin created: admin / 123");
        }

        new ui.LoginFrame(
                userService,
                appointmentService,
                billingService,
                authService,
                userRepo,
                appointmentRepo,
                billRepo
        );
    }
}