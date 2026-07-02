package com.pharmacy.aggregator.test;

import java.sql.Connection;
import java.sql.Timestamp;
import java.math.BigDecimal;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.*;
import com.pharmacy.aggregator.dao.*;
import com.pharmacy.aggregator.dao.impl.*;

public class UserAuthTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            // --- Test RoleDAO ---
            RoleDAO roleDAO = new RoleDAOImpl(conn);
            System.out.println("\n--- All Roles ---");
            for (Role r : roleDAO.getAllRoles()) {
                System.out.println(r.getRoleId() + " - " + r.getRoleName());
            }

            // --- Test UserDAO ---
            UserDAO userDAO = new UserDAOImpl(conn);
            User user = new User();
            user.setRoleId(4);
            user.setUsername("testcustomer");
            user.setEmail("test@email.com");
            user.setPasswordHash("hashed123");
            user.setPhone("9876543210");
            user.setStatus("active");
            user.setActive(true);
            userDAO.addUser(user);
            
            
            System.out.println("\n--- All Users ---");
            for (User u : userDAO.getAllUsers()) {
                System.out.println(u.getUserId() + " - " + u.getUsername() + " - " + u.getEmail());
            }

            // --- Test UserAddressDAO ---
            UserAddressDAO addressDAO = new UserAddressDAOImpl(conn);
            UserAddress addr = new UserAddress();
            addr.setUserId(1);
            addr.setAddressLine("123 Main St");
            addr.setCity("Kolkata");
            addr.setState("West Bengal");
            addr.setPincode("700001");
            addr.setLatitude(new BigDecimal("22.5726"));
            addr.setLongitude(new BigDecimal("88.3639"));
            addr.setDefault(true);
            addressDAO.addUserAddress(addr);
            System.out.println("\n--- Addresses for User 1 ---");
            for (UserAddress a : addressDAO.getAddressesByUserId(1)) {
                System.out.println(a.getAddressId() + " - " + a.getAddressLine() + ", " + a.getCity());
            }

            // --- Test PasswordResetDAO ---
            PasswordResetDAO resetDAO = new PasswordResetDAOImpl(conn);
            PasswordReset pr = new PasswordReset();
            pr.setUserId(1);
            pr.setOtpCode("123456");
            pr.setExpiresAt(new Timestamp(System.currentTimeMillis() + 600000));
            pr.setUsed(false);
            resetDAO.addPasswordReset(pr);
            System.out.println("\n--- Password Resets for User 1 ---");
            for (PasswordReset p : resetDAO.getResetsByUserId(1)) {
                System.out.println(p.getResetId() + " - OTP: " + p.getOtpCode() + " - Used: " + p.isUsed());
            }

            // --- Test UserSessionDAO (COMMENTED OUT) ---
            /*
            UserSessionDAO sessionDAO = new UserSessionDAOImpl(conn);
            UserSession session = new UserSession();
            session.setUserId(1);
            session.setSessionToken("token_abc123");
            session.setExpiresAt(new Timestamp(System.currentTimeMillis() + 3600000));
            sessionDAO.addUserSession(session);
            System.out.println("\n--- Sessions for User 1 ---");
            for (UserSession s : sessionDAO.getSessionsByUserId(1)) {
                System.out.println(s.getSessionId() + " - Token: " + s.getSessionToken());
            }
            */

            // --- Test AccountDeactivationDAO ---
            AccountDeactivationDAO deactDAO = new AccountDeactivationDAOImpl(conn);
            AccountDeactivation deact = new AccountDeactivation();
            deact.setUserId(1);
            deact.setReason("Personal reasons");
            deactDAO.addAccountDeactivation(deact);
            System.out.println("\n--- Deactivations for User 1 ---");
            for (AccountDeactivation d : deactDAO.getDeactivationsByUserId(1)) {
                System.out.println(d.getDeactivationId() + " - Reason: " + d.getReason());
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
