package com.example.demo.deviceEntity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeviceRequest {

    private Long userId;
    private String deviceName;
    private String status;
}
