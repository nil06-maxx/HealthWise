package service;

import model.Bill;
import repository.*;

import java.util.List;

public class BillingService {

    private BillRepository repo;
    private UserRepository userRepo;

    public BillingService(BillRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    public void generateBill(int patientId, double amount, String desc) {
        repo.addBill(new Bill(0, patientId, amount, desc));
    }

    public List<Bill> getBillsByPatient(int pid) {
        return repo.getByPatientId(pid);
    }
}