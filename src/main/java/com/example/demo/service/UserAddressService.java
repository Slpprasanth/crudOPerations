package com.example.demo.service;
import java.util.*;

import com.example.demo.entity.UserAddress;

public interface UserAddressService {
	public List<UserAddress> getAllAddress();
	public UserAddress addAddress(UserAddress userAd);

}
