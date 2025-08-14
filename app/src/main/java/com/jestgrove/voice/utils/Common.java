package com.jestgrove.voice.utils;

import android.app.Activity;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.jestgrove.voice.R;

public class Common {
    public static String BASE_URL = "https://vrvexport.online/api/";
    public static String TOKEN = "";
    public static String AndroidId = "";
    public static String DeviceId = "";
    public static String EMAIL = "";
    public static int USER_TYPE;
    public static Dialog loaderDialog;
    public static int CATEGORY;
    public static int ACCOUNT;
    public static int ToACCOUNT;
    public static int REMINDER_ID;
    public static int INTRO=0;
    public static String currency="$";
    public static String ONESIGNAL_APP_ID="937dc27f-bd02-4285-b23e-ae19a3943461";
    public static int back = 0;
    public static int noads = 0;
    public static int language = 0;

    public static void showLoaderDialog(Activity activity) {
        System.out.println("Show");
        Dialog dialog = loaderDialog;
        if (dialog != null) {
            dialog.dismiss();
            loaderDialog = null;
        }
        loaderDialog = new Dialog(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.loader_dialog, (ViewGroup) null);
        loaderDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        loaderDialog.setCancelable(false);
        loaderDialog.setContentView(inflate);
        if (!loaderDialog.isShowing() && !activity.isFinishing()) {
            loaderDialog.show();
        }
    }

    public static void hideLoaderDialog() {
        System.out.println("Hide");
        Dialog dialog = loaderDialog;
        if (dialog != null && dialog.isShowing()) {
            loaderDialog.dismiss();
        }
    }
}
