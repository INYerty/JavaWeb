package org.inyert.utils;

public class CurrentHolder {

    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<String> CURRENT_NAME_LOCAL = new ThreadLocal<>();
    public static void setCurrentId(Integer employeeId) {
        CURRENT_LOCAL.set(employeeId);
    }

    public static Integer getCurrentId() {
        return CURRENT_LOCAL.get();
    }

    public static void remove() {
        CURRENT_LOCAL.remove();
    }

    public static void setCurrentName(String username){
        CURRENT_NAME_LOCAL.set(username);
    }

    public static String getCurrentName(){
        return CURRENT_NAME_LOCAL.get();
    }

    public static void removeName(){
        CURRENT_NAME_LOCAL.remove();
    }

}
