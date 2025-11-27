package com.ciicc.lawnapp;

@FunctionalInterface
public interface AuthFunction {
    Users authenticate(String mobile, String mpin);
}

