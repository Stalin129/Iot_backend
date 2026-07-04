package com.example.demo.device_repository;

import com.example.demo.deviceEntity.Device;
import com.example.demo.userEntity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    Device findByDeviceNameAndUserId(String deviceName, Long userId);
}
