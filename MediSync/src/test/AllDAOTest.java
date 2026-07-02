package test;

import static org.junit.Assert.*;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

import java.sql.Connection;
import java.sql.Date;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import util.DBConnection;
import model.*;
import dao.*;
import daoimpl.*;
import service.PrescriptionSearchService;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class AllDAOTest {

    private static Connection conn;
    private static UserDAO userDAO;
    private static UserAddressDAO addressDAO;
    private static PasswordResetDAO resetDAO;
    private static PharmacyDAO pharmacyDAO;
    private static NurseDAO nurseDAO;
    private static MedicineCategoryDAO categoryDAO;
    private static MedicineDAO medicineDAO;
    private static NurseServiceDAO nurseServiceDAO;
    private static NurseRequestDAO nurseRequestDAO;
    private static PharmacyReviewDAO pharmReviewDAO;
    private static NurseReviewDAO nurseReviewDAO;
    private static PrescriptionSearchService searchService;

    @BeforeClass
    public static void setup() throws Exception {
        conn = DBConnection.getConnection();

        userDAO = new UserDAOImpl(conn);
        addressDAO = new UserAddressDAOImpl(conn);
        resetDAO = new PasswordResetDAOImpl(conn);
        pharmacyDAO = new PharmacyDAOImpl(conn);
        nurseDAO = new NurseDAOImpl(conn);
        categoryDAO = new MedicineCategoryDAOImpl(conn);
        medicineDAO = new MedicineDAOImpl(conn);
        nurseServiceDAO = new NurseServiceDAOImpl(conn);
        nurseRequestDAO = new NurseRequestDAOImpl(conn);
        pharmReviewDAO = new PharmacyReviewDAOImpl(conn);
        nurseReviewDAO = new NurseReviewDAOImpl(conn);
        searchService = new PrescriptionSearchService(conn);

        // Cleanup old test data
        java.sql.Statement st = conn.createStatement();
        st.executeUpdate("DELETE FROM nurse_reviews WHERE user_id = 1");
        st.executeUpdate("DELETE FROM pharmacy_reviews WHERE user_id = 1");
        st.executeUpdate("DELETE FROM nurse_requests WHERE nurse_id IN (SELECT nurse_id FROM nurses WHERE email = 'junitnurse@mail.com')");
        st.executeUpdate("DELETE FROM nurse_requests WHERE patient_id = 1");
        st.executeUpdate("DELETE FROM medicines WHERE medicine_name = 'JUnit Medicine'");
        st.executeUpdate("DELETE FROM password_resets WHERE user_id IN (SELECT user_id FROM users WHERE email = 'junit@mail.com')");
        st.executeUpdate("DELETE FROM user_addresses WHERE user_id IN (SELECT user_id FROM users WHERE email = 'junit@mail.com')");
        st.executeUpdate("DELETE FROM nurses WHERE email = 'junitnurse@mail.com'");
        st.executeUpdate("DELETE FROM pharmacies WHERE email = 'junitpharm@mail.com'");
        st.executeUpdate("DELETE FROM users WHERE email = 'junit@mail.com'");
        st.close();
    }

    // ===== USER TESTS =====
    @Test
    public void test01_UserRegister() {
        System.out.println("Testing: User Register...");
        User user = new User();
        user.setUsername("junituser");
        user.setEmail("junit@mail.com");
        user.setPasswordHash("junithash");
        user.setPhone("9999999999");
        user.setStatus("active");
        user.setActive(true);
        userDAO.addUser(user);
        List<User> users = userDAO.getAllUsers();
        assertNotNull(users);
        assertTrue(users.size() > 0);
        System.out.println("✅ User Register - PASSED");
    }

    @Test
    public void test02_UserLogin() {
        System.out.println("Testing: User Login...");
        User loggedIn = userDAO.login("junit@mail.com", "junithash");
        assertNotNull(loggedIn);
        assertEquals("junituser", loggedIn.getUsername());
        System.out.println("✅ User Login - PASSED");
    }

    @Test
    public void test03_UserLoginWrongPassword() {
        System.out.println("Testing: User Login Wrong Password...");
        User loggedIn = userDAO.login("junit@mail.com", "wrongpass");
        assertNull(loggedIn);
        System.out.println("✅ User Login Wrong Password - PASSED");
    }

    @Test
    public void test04_UserAddress() {
        System.out.println("Testing: User Address...");
        UserAddress addr = new UserAddress();
        addr.setUserId(1);
        addr.setAddressLine("JUnit Street");
        addr.setCity("TestCity");
        addr.setState("TestState");
        addr.setPincode("123456");
        addr.setLatitude(new BigDecimal("22.5726"));
        addr.setLongitude(new BigDecimal("88.3639"));
        addr.setDefault(true);
        addressDAO.addUserAddress(addr);
        List<UserAddress> addresses = addressDAO.getAddressesByUserId(1);
        assertNotNull(addresses);
        assertTrue(addresses.size() > 0);
        System.out.println("✅ User Address - PASSED");
    }

    @Test
    public void test05_PasswordReset() {
        System.out.println("Testing: Password Reset...");
        PasswordReset pr = new PasswordReset();
        pr.setUserId(1);
        pr.setOtpCode("999888");
        pr.setExpiresAt(new java.sql.Timestamp(System.currentTimeMillis() + 600000));
        pr.setUsed(false);
        resetDAO.addPasswordReset(pr);
        List<PasswordReset> resets = resetDAO.getResetsByUserId(1);
        assertNotNull(resets);
        assertTrue(resets.size() > 0);
        System.out.println("✅ Password Reset - PASSED");
    }

    @Test
    public void test05a_GetUserById() {
        System.out.println("Testing: Get User By ID...");
        User u = userDAO.getUserById(1);
        assertNotNull(u);
        assertEquals(1, u.getUserId());
        System.out.println("✅ Get User By ID - PASSED");
    }

    @Test
    public void test05b_UpdateUser() {
        System.out.println("Testing: Update User...");
        User u = userDAO.login("junit@mail.com", "junithash");
        assertNotNull(u);
        u.setPhone("1111111111");
        userDAO.updateUser(u);
        User updated = userDAO.getUserById(u.getUserId());
        assertEquals("1111111111", updated.getPhone());
        System.out.println("✅ Update User - PASSED");
    }

    @Test
    public void test05c_GetAddressById() {
        System.out.println("Testing: Get Address By ID...");
        List<UserAddress> addrs = addressDAO.getAddressesByUserId(1);
        assertTrue(addrs.size() > 0);
        UserAddress a = addressDAO.getUserAddressById(addrs.get(0).getAddressId());
        assertNotNull(a);
        assertEquals("JUnit Street", a.getAddressLine());
        System.out.println("✅ Get Address By ID - PASSED");
    }

    @Test
    public void test05d_UpdateAddress() {
        System.out.println("Testing: Update Address...");
        List<UserAddress> addrs = addressDAO.getAddressesByUserId(1);
        UserAddress a = addrs.get(0);
        a.setCity("UpdatedCity");
        addressDAO.updateUserAddress(a);
        UserAddress updated = addressDAO.getUserAddressById(a.getAddressId());
        assertEquals("UpdatedCity", updated.getCity());
        System.out.println("✅ Update Address - PASSED");
    }

    @Test
    public void test05e_GetPasswordResetById() {
        System.out.println("Testing: Get Password Reset By ID...");
        List<PasswordReset> resets = resetDAO.getResetsByUserId(1);
        PasswordReset p = resetDAO.getPasswordResetById(resets.get(0).getResetId());
        assertNotNull(p);
        assertEquals("999888", p.getOtpCode());
        System.out.println("✅ Get Password Reset By ID - PASSED");
    }

    @Test
    public void test05f_UpdatePasswordReset() {
        System.out.println("Testing: Update Password Reset...");
        List<PasswordReset> resets = resetDAO.getResetsByUserId(1);
        PasswordReset p = resets.get(0);
        p.setUsed(true);
        resetDAO.updatePasswordReset(p);
        PasswordReset updated = resetDAO.getPasswordResetById(p.getResetId());
        assertTrue(updated.isUsed());
        System.out.println("✅ Update Password Reset - PASSED");
    }

    // ===== PHARMACY TESTS =====
    @Test
    public void test06_PharmacyRegister() {
        System.out.println("Testing: Pharmacy Register...");
        Pharmacy ph = new Pharmacy();
        ph.setOwnerName("JUnit Owner");
        ph.setEmail("junitpharm@mail.com");
        ph.setPasswordHash("pharmhash");
        ph.setPharmacyName("JUnit Pharmacy");
        ph.setLicenseNumber("LIC-JUNIT");
        ph.setAddress("Test Address");
        ph.setCity("Kolkata");
        ph.setState("West Bengal");
        ph.setPincode("700001");
        ph.setPhone("8888888888");
        ph.setLatitude(new BigDecimal("22.5700"));
        ph.setLongitude(new BigDecimal("88.3600"));
        ph.setApprovalStatus("pending");
        pharmacyDAO.addPharmacy(ph);
        List<Pharmacy> pharmacies = pharmacyDAO.getAllPharmacies();
        assertNotNull(pharmacies);
        assertTrue(pharmacies.size() > 0);
        System.out.println("✅ Pharmacy Register - PASSED");
    }

    @Test
    public void test07_PharmacyLogin() {
        System.out.println("Testing: Pharmacy Login...");
        Pharmacy loggedIn = pharmacyDAO.login("junitpharm@mail.com", "pharmhash");
        assertNotNull(loggedIn);
        assertEquals("JUnit Pharmacy", loggedIn.getPharmacyName());
        System.out.println("✅ Pharmacy Login - PASSED");
    }

    @Test
    public void test08_MedicineCategory() {
        System.out.println("Testing: Medicine Categories...");
        List<MedicineCategory> categories = categoryDAO.getAllCategories();
        assertNotNull(categories);
        assertTrue(categories.size() > 0);
        System.out.println("✅ Medicine Categories - PASSED");
    }

    @Test
    public void test09_AddMedicine() {
        System.out.println("Testing: Add Medicine...");
        Medicine med = new Medicine();
        med.setPharmacyId(1);
        med.setCategoryId(1);
        med.setMedicineName("JUnit Medicine");
        med.setManufacturer("TestPharma");
        med.setPrice(new BigDecimal("99.99"));
        med.setStockQuantity(50);
        med.setExpiryDate(Date.valueOf("2028-01-01"));
        med.setDescription("Test medicine");
        medicineDAO.addMedicine(med);
        List<Medicine> meds = medicineDAO.getMedicinesByPharmacyId(1);
        assertNotNull(meds);
        assertTrue(meds.size() > 0);
        System.out.println("✅ Add Medicine - PASSED");
    }

    @Test
    public void test10_UpdateMedicineStock() {
        System.out.println("Testing: Update Medicine Stock...");
        Medicine med = medicineDAO.getMedicineById(1);
        assertNotNull(med);
        int oldStock = med.getStockQuantity();
        med.setStockQuantity(oldStock + 50);
        medicineDAO.updateMedicine(med);
        Medicine updated = medicineDAO.getMedicineById(1);
        assertEquals(oldStock + 50, updated.getStockQuantity());
        System.out.println("✅ Update Medicine Stock - PASSED");
    }

    @Test
    public void test10a_GetPharmacyById() {
        System.out.println("Testing: Get Pharmacy By ID...");
        Pharmacy p = pharmacyDAO.getPharmacyById(1);
        assertNotNull(p);
        assertEquals(1, p.getPharmacyId());
        System.out.println("✅ Get Pharmacy By ID - PASSED");
    }

    @Test
    public void test10b_UpdatePharmacy() {
        System.out.println("Testing: Update Pharmacy...");
        Pharmacy p = pharmacyDAO.login("junitpharm@mail.com", "pharmhash");
        assertNotNull(p);
        p.setPharmacyName("Updated JUnit Pharmacy");
        pharmacyDAO.updatePharmacy(p);
        Pharmacy updated = pharmacyDAO.getPharmacyById(p.getPharmacyId());
        assertEquals("Updated JUnit Pharmacy", updated.getPharmacyName());
        System.out.println("✅ Update Pharmacy - PASSED");
    }

    @Test
    public void test10c_GetCategoryById() {
        System.out.println("Testing: Get Category By ID...");
        MedicineCategory c = categoryDAO.getCategoryById(1);
        assertNotNull(c);
        assertEquals("Tablets", c.getCategoryName());
        System.out.println("✅ Get Category By ID - PASSED");
    }

    @Test
    public void test10d_AddAndUpdateCategory() {
        System.out.println("Testing: Add and Update Category...");
        MedicineCategory c = new MedicineCategory();
        c.setCategoryName("JUnit Category");
        c.setDescription("Test category");
        categoryDAO.addCategory(c);
        List<MedicineCategory> cats = categoryDAO.getAllCategories();
        MedicineCategory added = null;
        for (MedicineCategory cat : cats) {
            if ("JUnit Category".equals(cat.getCategoryName())) { added = cat; break; }
        }
        assertNotNull(added);
        added.setDescription("Updated description");
        categoryDAO.updateCategory(added);
        MedicineCategory updated = categoryDAO.getCategoryById(added.getCategoryId());
        assertEquals("Updated description", updated.getDescription());
        categoryDAO.deleteCategory(added.getCategoryId());
        System.out.println("✅ Add and Update Category - PASSED");
    }

    @Test
    public void test10e_GetAllMedicines() {
        System.out.println("Testing: Get All Medicines...");
        List<Medicine> meds = medicineDAO.getAllMedicines();
        assertNotNull(meds);
        assertTrue(meds.size() > 0);
        System.out.println("✅ Get All Medicines - PASSED");
    }

    @Test
    public void test10f_GetNurseServiceById() {
        System.out.println("Testing: Get Nurse Service By ID...");
        NurseService s = nurseServiceDAO.getNurseServiceById(1);
        assertNotNull(s);
        assertEquals("Home Injection", s.getServiceName());
        System.out.println("✅ Get Nurse Service By ID - PASSED");
    }

    @Test
    public void test10g_AddUpdateDeleteNurseService() {
        System.out.println("Testing: Add/Update/Delete Nurse Service...");
        NurseService s = new NurseService();
        s.setServiceName("JUnit Service");
        s.setDescription("Test service");
        s.setBasePrice(new BigDecimal("500.00"));
        nurseServiceDAO.addNurseService(s);
        List<NurseService> services = nurseServiceDAO.getAllNurseServices();
        NurseService added = null;
        for (NurseService ns : services) {
            if ("JUnit Service".equals(ns.getServiceName())) { added = ns; break; }
        }
        assertNotNull(added);
        added.setBasePrice(new BigDecimal("600.00"));
        nurseServiceDAO.updateNurseService(added);
        NurseService updated = nurseServiceDAO.getNurseServiceById(added.getServiceId());
        assertEquals(new BigDecimal("600.00"), updated.getBasePrice());
        nurseServiceDAO.deleteNurseService(added.getServiceId());
        System.out.println("✅ Add/Update/Delete Nurse Service - PASSED");
    }

    // ===== NURSE TESTS =====
    @Test
    public void test11_NurseRegister() {
        System.out.println("Testing: Nurse Register...");
        Nurse nurse = new Nurse();
        nurse.setFullName("JUnit Nurse");
        nurse.setEmail("junitnurse@mail.com");
        nurse.setPasswordHash("nursehash");
        nurse.setPhone("7777777777");
        nurse.setQualification("B.Sc Nursing");
        nurse.setLicenseNumber("NUR-JUNIT");
        nurse.setSpecialization("Home Care");
        nurse.setAvailabilityStatus("online");
        nurse.setApprovalStatus("approved");
        nurseDAO.addNurse(nurse);
        List<Nurse> nurses = nurseDAO.getAllNurses();
        assertNotNull(nurses);
        assertTrue(nurses.size() > 0);
        System.out.println("✅ Nurse Register - PASSED");
    }

    @Test
    public void test12_NurseLogin() {
        System.out.println("Testing: Nurse Login...");
        Nurse loggedIn = nurseDAO.login("junitnurse@mail.com", "nursehash");
        assertNotNull(loggedIn);
        assertEquals("JUnit Nurse", loggedIn.getFullName());
        System.out.println("✅ Nurse Login - PASSED");
    }

    @Test
    public void test13_NurseServices() {
        System.out.println("Testing: Nurse Services...");
        List<NurseService> services = nurseServiceDAO.getAllNurseServices();
        assertNotNull(services);
        assertEquals(3, services.size());
        System.out.println("✅ Nurse Services - PASSED");
    }

    @Test
    public void test14_NurseRequest() {
        System.out.println("Testing: Nurse Request...");
        NurseRequest req = new NurseRequest();
        req.setPatientId(1);
        req.setNurseId(1);
        req.setServiceId(1);
        req.setAddress("JUnit Address");
        req.setHealthIssue("Test issue");
        req.setRequestDate(Date.valueOf("2026-07-01"));
        req.setPreferredTime("10:00 AM");
        req.setRequestStatus("pending");
        nurseRequestDAO.addNurseRequest(req);
        List<NurseRequest> requests = nurseRequestDAO.getRequestsByNurseId(1);
        assertNotNull(requests);
        assertTrue(requests.size() > 0);
        System.out.println("✅ Nurse Request - PASSED");
    }

    @Test
    public void test14a_GetNurseById() {
        System.out.println("Testing: Get Nurse By ID...");
        Nurse n = nurseDAO.getNurseById(1);
        assertNotNull(n);
        assertEquals(1, n.getNurseId());
        System.out.println("✅ Get Nurse By ID - PASSED");
    }

    @Test
    public void test14b_UpdateNurse() {
        System.out.println("Testing: Update Nurse...");
        Nurse n = nurseDAO.login("junitnurse@mail.com", "nursehash");
        assertNotNull(n);
        n.setAvailabilityStatus("offline");
        nurseDAO.updateNurse(n);
        Nurse updated = nurseDAO.getNurseById(n.getNurseId());
        assertEquals("offline", updated.getAvailabilityStatus());
        System.out.println("✅ Update Nurse - PASSED");
    }

    @Test
    public void test14c_GetNurseRequestById() {
        System.out.println("Testing: Get Nurse Request By ID...");
        List<NurseRequest> reqs = nurseRequestDAO.getRequestsByNurseId(1);
        NurseRequest r = nurseRequestDAO.getNurseRequestById(reqs.get(0).getRequestId());
        assertNotNull(r);
        assertEquals("JUnit Address", r.getAddress());
        System.out.println("✅ Get Nurse Request By ID - PASSED");
    }

    @Test
    public void test14d_GetRequestsByPatientId() {
        System.out.println("Testing: Get Requests By Patient ID...");
        List<NurseRequest> reqs = nurseRequestDAO.getRequestsByPatientId(1);
        assertNotNull(reqs);
        assertTrue(reqs.size() > 0);
        System.out.println("✅ Get Requests By Patient ID - PASSED");
    }

    @Test
    public void test14e_UpdateNurseRequest() {
        System.out.println("Testing: Update Nurse Request...");
        List<NurseRequest> reqs = nurseRequestDAO.getRequestsByNurseId(1);
        NurseRequest r = reqs.get(0);
        r.setRequestStatus("accepted");
        nurseRequestDAO.updateNurseRequest(r);
        NurseRequest updated = nurseRequestDAO.getNurseRequestById(r.getRequestId());
        assertEquals("accepted", updated.getRequestStatus());
        System.out.println("✅ Update Nurse Request - PASSED");
    }

    // ===== PRESCRIPTION SEARCH TESTS =====
    @Test
    public void test15_SearchWithDistance() {
        System.out.println("Testing: Prescription Search with Distance...");
        List<String> medicines = Arrays.asList("Paracetamol 500mg", "Amoxicillin 250mg");
        List<String[]> results = searchService.searchMedicines(medicines, new BigDecimal("22.5726"), new BigDecimal("88.3639"), new BigDecimal("10.00"));
        assertNotNull(results);
        assertTrue(results.size() > 0);
        System.out.println("✅ Prescription Search with Distance - PASSED");
    }

    @Test
    public void test16_SearchWithoutDistance() {
        System.out.println("Testing: Prescription Search without Distance...");
        List<String> medicines = Arrays.asList("Paracetamol 500mg", "Amoxicillin 250mg");
        List<String[]> results = searchService.searchMedicines(medicines, null, null, null);
        assertNotNull(results);
        assertTrue(results.size() > 0);
        System.out.println("✅ Prescription Search without Distance - PASSED");
    }

    @Test
    public void test17_SearchMedicineNotAvailable() {
        System.out.println("Testing: Search Non-Existent Medicine...");
        List<String> medicines = Arrays.asList("NonExistentMedicine123");
        List<String[]> results = searchService.searchMedicines(medicines, null, null, null);
        assertNotNull(results);
        assertEquals(0, results.size());
        System.out.println("✅ Search Non-Existent Medicine - PASSED");
    }

    // ===== REVIEW TESTS =====
    @Test
    public void test18_PharmacyReview() {
        System.out.println("Testing: Pharmacy Review...");
        PharmacyReview review = new PharmacyReview();
        review.setUserId(1);
        review.setPharmacyId(1);
        review.setRating(5);
        review.setReviewText("Excellent service!");
        pharmReviewDAO.addPharmacyReview(review);
        List<PharmacyReview> reviews = pharmReviewDAO.getReviewsByPharmacyId(1);
        assertNotNull(reviews);
        assertTrue(reviews.size() > 0);
        assertEquals(5, reviews.get(0).getRating());
        System.out.println("✅ Pharmacy Review - PASSED");
    }

    @Test
    public void test19_NurseReview() {
        System.out.println("Testing: Nurse Review...");
        List<NurseRequest> requests = nurseRequestDAO.getRequestsByNurseId(1);
        assertTrue(requests.size() > 0);
        int requestId = requests.get(0).getRequestId();

        NurseReview review = new NurseReview();
        review.setUserId(1);
        review.setNurseId(1);
        review.setRequestId(requestId);
        review.setRating(4);
        review.setReviewText("Very professional!");
        nurseReviewDAO.addNurseReview(review);
        List<NurseReview> reviews = nurseReviewDAO.getReviewsByNurseId(1);
        assertNotNull(reviews);
        assertTrue(reviews.size() > 0);
        assertEquals(4, reviews.get(0).getRating());
        System.out.println("✅ Nurse Review - PASSED");
    }

    @Test
    public void test20_GetPharmacyReviewById() {
        System.out.println("Testing: Get Pharmacy Review By ID...");
        List<PharmacyReview> reviews = pharmReviewDAO.getReviewsByPharmacyId(1);
        PharmacyReview r = pharmReviewDAO.getPharmacyReviewById(reviews.get(0).getReviewId());
        assertNotNull(r);
        assertEquals(5, r.getRating());
        System.out.println("✅ Get Pharmacy Review By ID - PASSED");
    }

    @Test
    public void test21_GetPharmacyReviewsByUserId() {
        System.out.println("Testing: Get Pharmacy Reviews By User ID...");
        List<PharmacyReview> reviews = pharmReviewDAO.getReviewsByUserId(1);
        assertNotNull(reviews);
        assertTrue(reviews.size() > 0);
        System.out.println("✅ Get Pharmacy Reviews By User ID - PASSED");
    }

    @Test
    public void test22_UpdatePharmacyReview() {
        System.out.println("Testing: Update Pharmacy Review...");
        List<PharmacyReview> reviews = pharmReviewDAO.getReviewsByPharmacyId(1);
        PharmacyReview r = reviews.get(0);
        r.setRating(4);
        r.setReviewText("Updated review");
        pharmReviewDAO.updatePharmacyReview(r);
        PharmacyReview updated = pharmReviewDAO.getPharmacyReviewById(r.getReviewId());
        assertEquals(4, updated.getRating());
        assertEquals("Updated review", updated.getReviewText());
        System.out.println("✅ Update Pharmacy Review - PASSED");
    }

    @Test
    public void test23_GetNurseReviewById() {
        System.out.println("Testing: Get Nurse Review By ID...");
        List<NurseReview> reviews = nurseReviewDAO.getReviewsByNurseId(1);
        NurseReview r = nurseReviewDAO.getNurseReviewById(reviews.get(0).getReviewId());
        assertNotNull(r);
        assertEquals(4, r.getRating());
        System.out.println("✅ Get Nurse Review By ID - PASSED");
    }

    @Test
    public void test24_GetNurseReviewsByUserId() {
        System.out.println("Testing: Get Nurse Reviews By User ID...");
        List<NurseReview> reviews = nurseReviewDAO.getReviewsByUserId(1);
        assertNotNull(reviews);
        assertTrue(reviews.size() > 0);
        System.out.println("✅ Get Nurse Reviews By User ID - PASSED");
    }

    @Test
    public void test25_UpdateNurseReview() {
        System.out.println("Testing: Update Nurse Review...");
        List<NurseReview> reviews = nurseReviewDAO.getReviewsByNurseId(1);
        NurseReview r = reviews.get(0);
        r.setRating(5);
        r.setReviewText("Updated nurse review");
        nurseReviewDAO.updateNurseReview(r);
        NurseReview updated = nurseReviewDAO.getNurseReviewById(r.getReviewId());
        assertEquals(5, updated.getRating());
        System.out.println("✅ Update Nurse Review - PASSED");
    }

    @Test
    public void test26_DeleteNurseReview() {
        System.out.println("Testing: Delete Nurse Review...");
        List<NurseReview> reviews = nurseReviewDAO.getReviewsByNurseId(1);
        int id = reviews.get(0).getReviewId();
        nurseReviewDAO.deleteNurseReview(id);
        NurseReview deleted = nurseReviewDAO.getNurseReviewById(id);
        assertNull(deleted);
        System.out.println("✅ Delete Nurse Review - PASSED");
    }

    @Test
    public void test27_DeletePharmacyReview() {
        System.out.println("Testing: Delete Pharmacy Review...");
        List<PharmacyReview> reviews = pharmReviewDAO.getReviewsByPharmacyId(1);
        int id = reviews.get(0).getReviewId();
        pharmReviewDAO.deletePharmacyReview(id);
        PharmacyReview deleted = pharmReviewDAO.getPharmacyReviewById(id);
        assertNull(deleted);
        System.out.println("✅ Delete Pharmacy Review - PASSED");
    }

    @Test
    public void test28_DeleteNurseRequest() {
        System.out.println("Testing: Delete Nurse Request...");
        List<NurseRequest> reqs = nurseRequestDAO.getRequestsByNurseId(1);
        int id = reqs.get(0).getRequestId();
        nurseRequestDAO.deleteNurseRequest(id);
        NurseRequest deleted = nurseRequestDAO.getNurseRequestById(id);
        assertNull(deleted);
        System.out.println("✅ Delete Nurse Request - PASSED");
    }

    @Test
    public void test29_DeleteMedicine() {
        System.out.println("Testing: Delete Medicine...");
        List<Medicine> meds = medicineDAO.getMedicinesByPharmacyId(1);
        Medicine junitMed = null;
        for (Medicine m : meds) {
            if ("JUnit Medicine".equals(m.getMedicineName())) { junitMed = m; break; }
        }
        assertNotNull(junitMed);
        medicineDAO.deleteMedicine(junitMed.getMedicineId());
        Medicine deleted = medicineDAO.getMedicineById(junitMed.getMedicineId());
        assertNull(deleted);
        System.out.println("✅ Delete Medicine - PASSED");
    }

    @Test
    public void test30_DeleteAddress() {
        System.out.println("Testing: Delete Address...");
        List<UserAddress> addrs = addressDAO.getAddressesByUserId(1);
        assertTrue(addrs.size() > 0);
        int id = addrs.get(addrs.size() - 1).getAddressId();
        addressDAO.deleteUserAddress(id);
        UserAddress deleted = addressDAO.getUserAddressById(id);
        assertNull(deleted);
        System.out.println("✅ Delete Address - PASSED");
    }

    @Test
    public void test31_DeletePasswordReset() {
        System.out.println("Testing: Delete Password Reset...");
        List<PasswordReset> resets = resetDAO.getResetsByUserId(1);
        assertTrue(resets.size() > 0);
        int id = resets.get(0).getResetId();
        resetDAO.deletePasswordReset(id);
        PasswordReset deleted = resetDAO.getPasswordResetById(id);
        assertNull(deleted);
        System.out.println("✅ Delete Password Reset - PASSED");
    }

    @Test
    public void test32_DeleteNurse() {
        System.out.println("Testing: Delete Nurse...");
        Nurse n = nurseDAO.login("junitnurse@mail.com", "nursehash");
        assertNotNull(n);
        nurseDAO.deleteNurse(n.getNurseId());
        Nurse deleted = nurseDAO.getNurseById(n.getNurseId());
        assertNull(deleted);
        System.out.println("✅ Delete Nurse - PASSED");
    }

    @Test
    public void test33_DeletePharmacy() {
        System.out.println("Testing: Delete Pharmacy...");
        Pharmacy p = pharmacyDAO.login("junitpharm@mail.com", "pharmhash");
        assertNotNull(p);
        pharmacyDAO.deletePharmacy(p.getPharmacyId());
        Pharmacy deleted = pharmacyDAO.getPharmacyById(p.getPharmacyId());
        assertNull(deleted);
        System.out.println("✅ Delete Pharmacy - PASSED");
    }

    @Test
    public void test34_DeleteUser() {
        System.out.println("Testing: Delete User...");
        User u = userDAO.login("junit@mail.com", "junithash");
        assertNotNull(u);
        userDAO.deleteUser(u.getUserId());
        User deleted = userDAO.getUserById(u.getUserId());
        assertNull(deleted);
        System.out.println("✅ Delete User - PASSED");
    }

    // ===== MAIN =====
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("  MEDISYNC - JUNIT TESTS  ");
        System.out.println("======================================\n");

        Result result = JUnitCore.runClasses(AllDAOTest.class);

        for (Failure failure : result.getFailures()) {
            System.out.println("❌ FAILED: " + failure.getTestHeader());
            System.out.println("   Reason: " + failure.getMessage());
        }

        System.out.println("\n--------------------------------------");
        System.out.println("Tests Run:    " + result.getRunCount());
        System.out.println("Passed:       " + (result.getRunCount() - result.getFailureCount()));
        System.out.println("Failed:       " + result.getFailureCount());
        System.out.println("--------------------------------------");

        if (result.wasSuccessful()) {
            System.out.println("ALL TESTS PASSED ✅");
        } else {
            System.out.println("SOME TESTS FAILED ❌");
        }
    }
}
