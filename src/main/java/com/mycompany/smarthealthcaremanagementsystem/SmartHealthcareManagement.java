package com.mycompany.smarthealthcaremanagementsystem;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class SmartHealthcareManagement {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Doctor>  doctors  = new ArrayList<>();
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Nurse>   nurses   = new ArrayList<>();
    static ArrayList<Room>    rooms    = new ArrayList<>();
    static ArrayList<Bill>    bills    = new ArrayList<>();
    static HospitalSystem hospital;



    //  PATIENT MANAGEMENT MENU

    public static void PatientManu() {
        int choose;
        do {
            System.out.println("\n── Patient Management ──");
            System.out.println("  1. Add new patient");
            System.out.println("  2. Display all patients with their appointments");
            System.out.println("  3. Add medical record");
            System.out.println("  4. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                System.out.print("Patient name: ");
                String name = sc.nextLine();

                System.out.print("Patient age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Patient diagnosis: ");
                String diagnos = sc.nextLine();

                Patient p = new Patient(name, age, diagnos);
                patients.add(p);
                hospital.addPatient(p);
                System.out.println("Patient added successfully.");

            } else if (choose == 2) {
                if (patients.isEmpty()) {
                    System.out.println("No patients found. Add a patient first.");
                } else {
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                }

            } else if (choose == 3) {
                if (patients.isEmpty()) {
                    System.out.println("No patients were added.");
                } else {
                    System.out.println("Select patient:");
                    for (int i = 0; i < patients.size(); i++) {
                        System.out.println(i + " - " + patients.get(i).getName());
                    }
                    System.out.print("Enter patient number: ");
                    int pNum = sc.nextInt();
                    sc.nextLine();

                    if (pNum >= 0 && pNum < patients.size()) {
                        Patient p = patients.get(pNum);
                        System.out.print("Enter medical record: ");
                        String medicalRec = sc.nextLine();
                        p.addMedicalRecord(medicalRec);
                    } else {
                        System.out.println("Invalid patient number.");
                    }
                }

            } else if (choose != 4) {
                System.out.println("Invalid choice. Try again.");
            }

        } while (choose != 4);
    }

    
    //  DOCTOR MANAGEMENT MENU
    
    public static void DoctorMenu() {
        int choose;
        do {
            System.out.println("\n── Doctor Management ──");
            System.out.println("  1. Add new doctor");
            System.out.println("  2. Display all doctors");
            System.out.println("  3. Diagnose patient");
            System.out.println("  4. Prescribe medicine");
            System.out.println("  5. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                System.out.print("Doctor name: ");
                String name = sc.nextLine();

                System.out.print("Specialization: ");
                String special = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                Doctor d = new Doctor(special, name, age);
                doctors.add(d);
                System.out.println("Doctor added successfully.");

            } else if (choose == 2) {
                if (doctors.isEmpty()) {
                    System.out.println("No doctors found.");
                } else {
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                }

            } else if (choose == 3) {
                // Diagnose patient
                if (patients.isEmpty()) {
                    System.out.println("No patients were added.");
                    continue;
                }
                System.out.println("Select patient:");
                for (int i = 0; i < patients.size(); i++) {
                    System.out.println(i + " - " + patients.get(i).getName());
                }
                System.out.print("Enter patient number: ");
                int pNum = sc.nextInt();
                sc.nextLine();

                Patient p = null;
                if (pNum >= 0 && pNum < patients.size()) {
                    p = patients.get(pNum);
                }

                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    System.out.println("Select doctor:");
                    for (int i = 0; i < doctors.size(); i++) {
                        System.out.println(i + " - " + doctors.get(i).getName());
                    }
                    System.out.print("Enter doctor number: ");
                    int Docchoice = sc.nextInt();
                    sc.nextLine();

                    Doctor d = null;
                    if (Docchoice >= 0 && Docchoice < doctors.size()) { // FIX: < not <=
                        d = doctors.get(Docchoice);
                    }

                    if (d != null && p != null) {
                        d.addPatient(p);
                        d.diagnosePatient(p);
                    }
                }

            } else if (choose == 4) {
                // Prescribe medicine
                if (patients.isEmpty()) {
                    System.out.println("No patients were added.");
                    continue;
                }
                System.out.println("Select patient:");
                for (int i = 0; i < patients.size(); i++) {
                    System.out.println(i + " - " + patients.get(i).getName());
                }
                System.out.print("Enter patient number: ");
                int pNum = sc.nextInt();
                sc.nextLine();

                Patient p = null;
                if (pNum >= 0 && pNum < patients.size()) {
                    p = patients.get(pNum);
                }

                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    System.out.println("Select doctor:");
                    for (int i = 0; i < doctors.size(); i++) {
                        System.out.println(i + " - " + doctors.get(i).getName());
                    }
                    System.out.print("Enter doctor number: ");
                    int Docchoice = sc.nextInt();
                    sc.nextLine();

                    Doctor d = null;
                    if (Docchoice >= 0 && Docchoice < doctors.size()) {
                        d = doctors.get(Docchoice); 
                    }

                    if (d != null && p != null) {
                        d.prescribeMedicine(p);
                    }
                }

            } else if (choose != 5) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 5);
    }

    
    //  NURSE MANAGEMENT MENU

    public static void NurseMenu() {
        int choose;
        do {
            System.out.println("\n── Nurse Management ──");
            System.out.println("  1. Add new nurse");
            System.out.println("  2. Display all nurses");
            System.out.println("  3. Nurse assists doctor");
            System.out.println("  4. Nurse updates patient record");
            System.out.println("  5. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                System.out.print("Nurse name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Shift: ");
                String shift = sc.nextLine();

                Nurse nurse = new Nurse(department, shift, name, age);
                nurses.add(nurse);
                System.out.println("Nurse " + name + " added to " + department + " department on " + shift + " shift.");

            } else if (choose == 2) {
                if (nurses.isEmpty()) {
                    System.out.println("No nurses found.");
                } else {
                    for (Nurse n : nurses) {
                        n.displayInfo();
                    }
                }

            } else if (choose == 3) {
                // Nurse assists doctor
                if (nurses.isEmpty()) {
                    System.out.println("No nurses available.");
                } else {
                    System.out.println("Select nurse:");
                    for (int i = 0; i < nurses.size(); i++) {
                        System.out.println(i + " - " + nurses.get(i).getName());
                    }
                    System.out.print("Enter nurse number: ");
                    int nurchoice = sc.nextInt();
                    sc.nextLine();

                    Nurse n = null;
                    if (nurchoice >= 0 && nurchoice < nurses.size()) {
                        n = nurses.get(nurchoice);
                    } else {
                        System.out.println("Invalid nurse number.");
                    }

                    if (doctors.isEmpty()) {
                        System.out.println("No doctors available.");
                    } else {
                        System.out.println("Select doctor:");
                        for (int i = 0; i < doctors.size(); i++) {
                            System.out.println(i + " - " + doctors.get(i).getName());
                        }
                        System.out.print("Enter doctor number: ");
                        int docchoice = sc.nextInt();
                        sc.nextLine();

                        Doctor d = null;
                        if (docchoice >= 0 && docchoice < doctors.size()) {
                            d = doctors.get(docchoice);
                        } else {
                            System.out.println("Invalid doctor number.");
                        }

                        if (d != null && n != null) {
                            n.assistdoctor(d);
                        }
                    }
                }

            } else if (choose == 4) {
                // Nurse updates patient record
                if (nurses.isEmpty()) {
                    System.out.println("No nurses available.");
                } else {
                    System.out.println("Select nurse:");
                    for (int i = 0; i < nurses.size(); i++) {
                        System.out.println(i + " - " + nurses.get(i).getName());
                    }
                    System.out.print("Enter nurse number: ");
                    int nurchoice = sc.nextInt();
                    sc.nextLine();

                    Nurse n = null;
                    if (nurchoice >= 0 && nurchoice < nurses.size()) {
                        n = nurses.get(nurchoice);
                    } else {
                        System.out.println("Invalid nurse number.");
                    }

                    if (patients.isEmpty()) {
                        System.out.println("No patients recorded.");
                    } else {
                        System.out.println("Select patient:");
                        for (int i = 0; i < patients.size(); i++) {
                            System.out.println(i + " - " + patients.get(i).getName());
                        }
                        System.out.print("Enter patient number: ");
                        int patchoice = sc.nextInt();
                        sc.nextLine();
                        Patient p = null;
                        if (patchoice >= 0 && patchoice < patients.size()) {
                            p = patients.get(patchoice);
                        } else {
                            System.out.println("Invalid patient number.");
                        }

                        if (p != null && n != null) {
                            System.out.print("Enter the record for the patient: ");
                            String patientrec = sc.nextLine();
                            n.updatePatientRecord(p, patientrec);
                        }
                    }
                }

            } else if (choose != 5) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 5);
    }

    
    //  APPOINTMENT MENU
    
    public static void AppointmentMenu() {
        int choose;
        do {
            System.out.println("\n── Appointments & Emergency ──");
            System.out.println("  1. Book new appointment");
            System.out.println("  2. Book emergency case");
            System.out.println("  3. Assign random doctor");
            System.out.println("  4. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                Date date = new Date();
                Patient p = null;
                Doctor d = null;

                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    System.out.println("Select doctor:");
                    for (int i = 0; i < doctors.size(); i++) {
                        System.out.println(i + " - " + doctors.get(i).getName());
                    }
                    System.out.print("Enter doctor number: ");
                    int docchoice = sc.nextInt();
                    sc.nextLine();
                    if (docchoice >= 0 && docchoice < doctors.size()) {
                        d = doctors.get(docchoice);
                    }
                }

                if (patients.isEmpty()) {
                    System.out.println("No patients recorded.");
                } else {
                    System.out.println("Select patient:");
                    for (int i = 0; i < patients.size(); i++) {
                        System.out.println(i + " - " + patients.get(i).getName());
                    }
                    System.out.print("Enter patient number: ");
                    int patchoice = sc.nextInt();
                    sc.nextLine();
                    if (patchoice >= 0 && patchoice < patients.size()) {
                        p = patients.get(patchoice);
                    } else {
                        System.out.println("Invalid patient number.");
                    }
                }

                if (d != null && p != null) {
                    Appointment a = new Appointment(p, d, date);
                    hospital.creatAppointment(p, a);
                    d.addPatient(p);
                    System.out.println(a + " Booked.");
                }

            } else if (choose == 2) {
                Date date = new Date();
                Patient p = null;
                Doctor d = null;

                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    System.out.println("Select doctor:");
                    for (int i = 0; i < doctors.size(); i++) {
                        System.out.println(i + " - " + doctors.get(i).getName());
                    }
                    System.out.print("Enter doctor number: ");
                    int docchoice = sc.nextInt();
                    sc.nextLine();
                    if (docchoice >= 0 && docchoice < doctors.size()) {
                        d = doctors.get(docchoice);
                    }
                }

                if (patients.isEmpty()) {
                    System.out.println("No patients recorded.");
                } else {
                    System.out.println("Select patient:");
                    for (int i = 0; i < patients.size(); i++) {
                        System.out.println(i + " - " + patients.get(i).getName());
                    }
                    System.out.print("Enter patient number: ");
                    int patchoice = sc.nextInt();
                    sc.nextLine();
                    if (patchoice >= 0 && patchoice < patients.size()) {
                        p = patients.get(patchoice);
                    } else {
                        System.out.println("Invalid patient number.");
                    }
                }

                if (d != null && p != null) {
                    System.out.print("Severity (Acute or Moderate): ");
                    String sev = sc.nextLine();
                    System.out.print("Type (Critical or Normal): ");
                    String type = sc.nextLine();
                    EmergencyCase ec = new EmergencyCase(sev, type, p, d, new Date());
                    p.bookAppointment(ec);
                    ec.escalate();
                    System.out.println("Emergency created: " + ec);
                }

            } else if (choose == 3) {
                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    hospital.AssignRandomDoctor();
                    System.out.println("Random doctor assigned successfully.");
                }

            } else if (choose != 4) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 4);
    }

    
    //  PRESCRIPTION MENU
    
    public static void PrescriptionMenu() {
        int choose;
        do {
            System.out.println("\n── Prescriptions & Medicines ──");
            System.out.println("  1. Create prescription for patient");
            System.out.println("  2. View medicine info");
            System.out.println("  3. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                if (patients.isEmpty()) {
                    System.out.println("No patients recorded.");
                } else {
                    System.out.println("Select patient:");
                    for (int i = 0; i < patients.size(); i++) {
                        System.out.println(i + " - " + patients.get(i).getName());
                    }
                    System.out.print("Enter patient number: ");
                    int patchoice = sc.nextInt();
                    sc.nextLine();

                    Patient p = null;
                    if (patchoice >= 0 && patchoice < patients.size()) {
                        p = patients.get(patchoice);
                    } else {
                        System.out.println("Invalid patient number.");
                    }

                    if (p != null) {
                        ArrayList<Medicine> medicines = new ArrayList<>();
                        System.out.print("How many medicines: ");
                        int n = sc.nextInt();
                        sc.nextLine();

                        for (int i = 0; i < n; i++) {
                            System.out.print("Medicine name: ");
                            String mName = sc.nextLine();
                            System.out.print("Type: ");
                            String mType = sc.nextLine();
                            System.out.print("Side effects: ");
                            String mSide = sc.nextLine();
                            medicines.add(new Medicine(mName, mType, mSide));
                        }

                        System.out.print("Dosage instructions: ");
                        String dosage = sc.nextLine();
                        Prescription prescrip = new Prescription(medicines, dosage);
                        System.out.println("Prescription for " + p.getName() + ":");
                        prescrip.printPrescription();
                    }
                }

            } else if (choose == 2) {
                System.out.print("Medicine name: ");
                String mName = sc.nextLine();
                System.out.print("Type: ");
                String mType = sc.nextLine();
                System.out.print("Side effects: ");
                String mSide = sc.nextLine();
                System.out.println(new Medicine(mName, mType, mSide).getInfo());

            } else if (choose != 3) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 3);
    }

    
    //  LAB TEST MENU
    
    public static void LabTestMenu() {
        int choose;
        do {
            System.out.println("\n── Lab Tests ──");
            System.out.println("  1. Order new lab test");
            System.out.println("  2. Enter test result");
            System.out.println("  3. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                if (patients.isEmpty()) {
                    System.out.println("No patients were added.");
                    continue;
                }
                System.out.println("Select patient:");
                for (int i = 0; i < patients.size(); i++) {
                    System.out.println(i + " - " + patients.get(i).getName());
                }
                System.out.print("Enter patient number: ");
                int pNum = sc.nextInt();
                sc.nextLine();

                Patient p = null;
                if (pNum >= 0 && pNum < patients.size()) { 
                    p = patients.get(pNum);
                }

                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    System.out.println("Select doctor:");
                    for (int i = 0; i < doctors.size(); i++) {
                        System.out.println(i + " - " + doctors.get(i).getName());
                    }
                    System.out.print("Enter doctor number: ");
                    int Docchoice = sc.nextInt();
                    sc.nextLine();

                    Doctor d = null;
                    if (Docchoice >= 0 && Docchoice < doctors.size()) {
                        d = doctors.get(Docchoice);
                    }

                    if (p != null && d != null) {
                        System.out.print("Test name: ");
                        String tName = sc.nextLine();
                        LabTest labtest = new LabTest(tName, new Date(), d, p);
                        System.out.println(labtest.getDetails());
                    }
                }

            } else if (choose == 2) {
                if (patients.isEmpty()) {
                    System.out.println("No patients were added.");
                    continue;
                }
                System.out.println("Select patient:");
                for (int i = 0; i < patients.size(); i++) {
                    System.out.println(i + " - " + patients.get(i).getName());
                }
                System.out.print("Enter patient number: ");
                int pNum = sc.nextInt();
                sc.nextLine();

                Patient p = null;
                if (pNum >= 0 && pNum < patients.size()) {
                    p = patients.get(pNum);
                }

                if (doctors.isEmpty()) {
                    System.out.println("No doctors available.");
                } else {
                    System.out.println("Select doctor:");
                    for (int i = 0; i < doctors.size(); i++) {
                        System.out.println(i + " - " + doctors.get(i).getName());
                    }
                    System.out.print("Enter doctor number: ");
                    int Docchoice = sc.nextInt();
                    sc.nextLine();

                    Doctor d = null;
                    if (Docchoice >= 0 && Docchoice < doctors.size()) {
                        d = doctors.get(Docchoice);
                    }

                    if (p != null && d != null) {
                        System.out.print("Enter test name: ");
                        String testName = sc.nextLine();
                        System.out.print("Enter test result: ");
                        String results = sc.nextLine();
                        LabTest labtest = new LabTest(testName, new Date(), d, p);
                        labtest.setResult(results);
                        System.out.println(labtest.getDetails());
                    }
                }

            } else if (choose != 3) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 3);
    }

    
    //  ROOM MANAGEMENT MENU
    
    public static void RoomMenu() {
        int choose;
        do {
            System.out.println("\n── Room Management ──");
            System.out.println("  1. Add new room");
            System.out.println("  2. Assign room to patient");
            System.out.println("  3. Free a room");
            System.out.println("  4. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                System.out.print("Room number: ");
                int roomNum = sc.nextInt();
                sc.nextLine();
                System.out.print("Room type: ");
                String roomType = sc.nextLine();
                rooms.add(new Room(roomNum, roomType));
                System.out.println("Room added successfully.");

            } else if (choose == 2) {
                if (patients.isEmpty()) {
                    System.out.println("No patients in the hospital.");
                } else {
                    System.out.println("Select patient:");
                    for (int i = 0; i < patients.size(); i++) {
                        System.out.println(i + " - " + patients.get(i).getName());
                    }
                    System.out.print("Enter patient number: ");
                    int pChoice = sc.nextInt();
                    sc.nextLine();

                    Patient p = null;
                    if (pChoice >= 0 && pChoice < patients.size()) {
                        p = patients.get(pChoice);
                    }

                    if (rooms.isEmpty()) {
                        System.out.println("No rooms available.");
                    } else {
                        System.out.println("Select room:");
                        for (int i = 0; i < rooms.size(); i++) {
                            System.out.println(i + " - Room " + rooms.get(i).getRoomNumber());
                        }
                        System.out.print("Enter room number: ");
                        int rChoice = sc.nextInt();
                        sc.nextLine();

                        Room r = null;
                        if (rChoice >= 0 && rChoice < rooms.size()) { // FIX: < not <=
                            r = rooms.get(rChoice);
                        }

                        if (p != null && r != null) {
                            r.assignRoom(p);
                        }
                    }
                }

            } else if (choose == 3) {
                if (rooms.isEmpty()) {
                    System.out.println("No rooms available.");
                } else {
                    System.out.println("Select room:");
                    for (int i = 0; i < rooms.size(); i++) {
                        System.out.println(i + " - Room " + rooms.get(i).getRoomNumber());
                    }
                    System.out.print("Enter room number: ");
                    int rChoice = sc.nextInt();
                    sc.nextLine();

                    if (rChoice >= 0 && rChoice < rooms.size()) { 
                        rooms.get(rChoice).freeRoom();
                    } else {
                        System.out.println("Invalid room number.");
                    }
                }

            } else if (choose != 4) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 4);
    }

    
    //  BILLING MENU
    
    public static void BillingMenu() {
        int choose;
        do {
            System.out.println("\n── Billing & Insurance ──");
            System.out.println("  1. Create new bill");
            System.out.println("  2. Pay bill");
            System.out.println("  3. Check bill details");
            System.out.println("  4. Verify insurance coverage");
            System.out.println("  5. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                System.out.print("Amount to be paid: ");
                double amount = sc.nextDouble();
                sc.nextLine();
                Bill b = new Bill(amount);
                bills.add(b);
                System.out.println("Bill with ID " + b.getBill_Id() + " added successfully.");

            } else if (choose == 2) {
                if (bills.isEmpty()) {
                    System.out.println("No bills added.");
                } else {
                    System.out.println("Select bill:");
                    for (int i = 0; i < bills.size(); i++) {
                        System.out.println(i + " - " + bills.get(i).getBill_Id());
                    }
                    System.out.print("Enter bill number: ");
                    int bChoice = sc.nextInt();
                    sc.nextLine();

                    if (bChoice >= 0 && bChoice < bills.size()) {
                        System.out.print("Pay amount: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        bills.get(bChoice).payBill(amt);
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }

            } else if (choose == 3) {
                if (bills.isEmpty()) {
                    System.out.println("No bills added.");
                } else {
                    System.out.println("Select bill:");
                    for (int i = 0; i < bills.size(); i++) {
                        System.out.println(i + " - " + bills.get(i).getBill_Id());
                    }
                    System.out.print("Enter bill number: ");
                    int bChoice = sc.nextInt();
                    sc.nextLine();

                    if (bChoice >= 0 && bChoice < bills.size()) {
                        bills.get(bChoice).checkBill();
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }

            } else if (choose == 4) {
                System.out.print("Provider: ");
                String prov = sc.nextLine();
                System.out.print("Policy number: ");
                String policy = sc.nextLine();
                System.out.print("Coverage amount: ");
                double cov = sc.nextDouble();
                sc.nextLine();
                Insurance ins = new Insurance(prov, policy, cov);
                System.out.println("Coverage valid: " + ins.VerifyCoverage());
                ins.getInsurance();

            } else if (choose != 5) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 5);
    }

    
    //  HOSPITAL SYSTEM MENU

    public static void HospitalMenu() {
        int choose;
        do {
            System.out.println("\n── Hospital System ──");
            System.out.println("  1. Display all patients");
            System.out.println("  2. Display all doctors");
            System.out.println("  3. Back");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine();

            if (choose == 1) {
                hospital.displayAllPatient();
            } else if (choose == 2) {
                hospital.displayAllDoctors();
            } else if (choose != 3) {
                System.out.println("Invalid choice.");
            }

        } while (choose != 3);
    }

    public static void main(String[] args) {
        Doctor  d1 = new Doctor("Cardiology",  "elgaiar", 45);
        Doctor  d2 = new Doctor("Neurology",   "messi",   38);
        Doctor  d3 = new Doctor("Orthopedics", "shabana", 52);
        Patient p1 = new Patient("s7s",    30, "Headache");
        Patient p2 = new Patient("7angra", 22, "Fever");
        Patient p3 = new Patient("zaza",   60, "Knee Pain");
        Nurse   n1 = new Nurse("Emergency", "Morning", "farghali", 27);
        Nurse   n2 = new Nurse("Heart",     "Night",   "kospara",  33);

        doctors.add(d1); doctors.add(d2); doctors.add(d3);
        patients.add(p1); patients.add(p2); patients.add(p3);
        nurses.add(n1); nurses.add(n2);
        rooms.add(new Room(101, "General"));
        rooms.add(new Room(102, "Heart"));
        rooms.add(new Room(103, "Emergency"));

        hospital = new HospitalSystem(p1, doctors, patients);

        int choose;
        do {
            System.out.println("\n************************************");
            System.out.println("-- Smart Healthcare Management System --");
            System.out.println("************************************");
            System.out.println("*  1. Patient Management               *");
            System.out.println("*  2. Doctor Management                *");
            System.out.println("*  3. Nurse Management                 *");
            System.out.println("*  4. Appointments & Emergency         *");
            System.out.println("*  5. Prescriptions & Medicines        *");
            System.out.println("*  6. Lab Tests                        *");
            System.out.println("*  7. Rooms                            *");
            System.out.println("*  8. Billing & Insurance              *");
            System.out.println("*  9. Hospital System                  *");
            System.out.println("*  0. Exit                             *");
            System.out.println("************************************");
            System.out.print("Enter your choice: ");
            choose = sc.nextInt();
            sc.nextLine(); // FIX: consume newline

            if(choose == 1){
                PatientManu();
            }
            else if(choose == 2){
                DoctorMenu();
            }
            else if(choose == 3){
                NurseMenu();
            }
            else if(choose == 4){
                AppointmentMenu();
            }
            else if(choose == 5){
                PrescriptionMenu();
            }
            else if(choose == 6){
                LabTestMenu();
            }
            else if(choose == 7){
                RoomMenu();
            }
            else if(choose == 8){
                BillingMenu();
            }
            else if(choose == 9){
                HospitalMenu();
            }
            else if(choose == 0) {
                System.out.println("Thanks for using our app. See you later!");
                return;
            } else {
                System.out.println("Invalid choice! Please select a valid option.");
            }

        } while (choose != 0);
    }
}