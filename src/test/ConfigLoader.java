package com.tests;

import java.io.IOException;

import java.io.InputStream;

import java.util.Properties;

public class ConfigLoader {

    private static final Properties props = new Properties();

    static {

        try (InputStream is = ConfigLoader.class

                .getClassLoader()

                .getResourceAsStream("config.properties")) {

            if (is == null) throw new RuntimeException("config.properties not found!");

            props.load(is);

        } catch (IOException e) {

            throw new RuntimeException("Failed to load config.properties", e);

        }

    }

    public static String get(String key) {

        return props.getProperty(key);

    }

}