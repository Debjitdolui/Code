package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.UserAddress;

public interface UserAddressDAO {
    void addUserAddress(UserAddress address);
    UserAddress getUserAddressById(int addressId);
    List<UserAddress> getAddressesByUserId(int userId);
    void updateUserAddress(UserAddress address);
    void deleteUserAddress(int addressId);
}
