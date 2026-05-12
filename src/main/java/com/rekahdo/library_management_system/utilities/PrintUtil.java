package com.rekahdo.library_management_system.utilities;

import com.rekahdo.library_management_system.enums.Status;

public class PrintUtil {

    // ==============================================================================================
    // ==============================================================================================

    public static void error(Status error, boolean extra){
        System.out.printf("Error ❌: (%d) - %s\n%s", error.getCode(),
                error.getMessage(), extra ? "\n" : "");
    }

    public static void error(Status error){
        error(error, false);
    }

    // ==============================================================================================
    // ==============================================================================================

    public static void success(String message){
        PrintUtil.demarcator();
        System.out.printf("\nSuccess ✅: (%d) - %s\n",
                Status.SUCCESS.getCode(), message.toUpperCase());
    }

    public static void success(){
        success(Status.SUCCESS.getMessage());
    }

    // ==============================================================================================
    // ==============================================================================================

    public static void processing(String message){
        System.out.printf("\nProcessing ⌛: (%d) - %s...\n",
                Status.PROCESSING.getCode(), message.toUpperCase());
    }

    public static void processing(){
        processing(Status.PROCESSING.getMessage());
    }

    // ==============================================================================================
    // ==============================================================================================

    public static void cancel(String message){
        System.out.printf("\nCancelled ❌: (%d) - %s...\n",
                Status.CANCELLED.getCode(), message.toUpperCase());
    }

    public static void cancel(){
        cancel(Status.CANCELLED.getMessage());
    }

    // ==============================================================================================
    // ==============================================================================================

    public static void empty(String message){
        System.out.printf("\nEmpty 📦: (%d) - %s...\n",
                Status.EMPTY.getCode(), message.toUpperCase());
    }

    public static void empty(){
        empty(Status.EMPTY.getMessage());
    }

    // ==============================================================================================
    // ==============================================================================================

    public static void notFound(String message){
        System.out.printf("\nNot Found 🧐: (%d) - %s...\n",
                Status.EMPTY.getCode(), message.toUpperCase());
    }

    public static void notFound(){
        notFound(Status.EMPTY.getMessage());
    }

    // ==============================================================================================
    // ==============================================================================================

    public static void demarcator(){
        System.out.printf("\n%s\n", "=".repeat(Utility.repeat));
    }

    public static void demarcator(boolean extra){
        System.out.printf("\n%s\n%s", "=".repeat(Utility.repeat), extra ? "\n" : "");
    }

    public static void demarcator(String title, boolean quater){
        int count = title.length();
        int reminder = Utility.repeat - count;
        int side = quater ? reminder / 4 : reminder / 2;

        title = "\n%s %s %s\n".toUpperCase().formatted("=".repeat(side), title, "=".repeat(side));
        System.out.printf("\n%s%s", "=".repeat(title.length()-2), title);
    }

    public static void demarcator(String title){
        demarcator(title, false);
    }



}
