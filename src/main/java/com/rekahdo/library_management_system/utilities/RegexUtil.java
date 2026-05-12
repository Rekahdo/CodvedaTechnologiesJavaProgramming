package com.rekahdo.library_management_system.utilities;

public class RegexUtil {

    public static final String USERNAME = "^[a-zA-Z._]{3,10}[0-9]*$";
    public static final String PASSWORD = "[a-zA-Z0-9._@]{5,20}$";
    public static final String EMAIL = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    public static final String PHONE = "^\\+[1-9]\\d{1,3}\\d{4,14}$";

}
