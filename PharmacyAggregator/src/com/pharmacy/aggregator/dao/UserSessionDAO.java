package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.UserSession;

public interface UserSessionDAO {
    void addUserSession(UserSession session);
    UserSession getUserSessionById(int sessionId);
    List<UserSession> getSessionsByUserId(int userId);
    void updateUserSession(UserSession session);
    void deleteUserSession(int sessionId);
}
