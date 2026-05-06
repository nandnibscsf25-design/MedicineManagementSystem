import java.util.ArrayList;

public class MedicineStore {

    public static ArrayList<Medicine> medicineList = new ArrayList<>();

    public static void addMedicine(Medicine medicine) {
        medicineList.add(medicine);
    }

    public static Medicine searchMedicine(int id) {
        for (Medicine m : medicineList) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public static boolean deleteMedicine(int id) {
        Medicine medicine = searchMedicine(id);

        if (medicine != null) {
            medicineList.remove(medicine);
            return true;
        }

        return false;
    }

    public static boolean updateMedicine(int id, String name, String company, double price, int quantity) {
        Medicine medicine = searchMedicine(id);

        if (medicine != null) {
            medicine.setName(name);
            medicine.setCompany(company);
            medicine.setPrice(price);
            medicine.setQuantity(quantity);
            return true;
        }

        return false;
    }

    public static String getAllMedicines() {

        if (medicineList.isEmpty()) {
            return "No Medicines Found!";
        }

        String data = "";

        for (Medicine m : medicineList) {
            data += m.toString() + "\n";
        }

        return data;
    }
}