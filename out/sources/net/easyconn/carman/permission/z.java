package net.easyconn.carman.permission;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes7.dex */
public abstract class z {
    public static String a(Context context, int i7) {
        switch (i7) {
            case 1:
                return Build.VERSION.SDK_INT >= 33 ? context.getString(net.easyconn.carman.common.R.string.permission_image_desc_onPhone) : context.getString(net.easyconn.carman.common.R.string.permission_sdcard_desc_onPhone);
            case 2:
                return context.getString(net.easyconn.carman.common.R.string.permission_record_desc_onPhone);
            case 3:
                return context.getString(net.easyconn.carman.common.R.string.permission_call_logs_desc_onPhone);
            case 4:
                return context.getString(net.easyconn.carman.common.R.string.permission_contacts_desc_onPhone);
            case 5:
                return context.getString(net.easyconn.carman.common.R.string.permission_dail_desc_onPhone);
            case 6:
            case 13:
                return context.getString(net.easyconn.carman.common.R.string.permission_front_location_desc_onPhone);
            case 7:
                return context.getString(net.easyconn.carman.common.R.string.permission_sdcard_desc_onPhone);
            case 8:
                return context.getString(net.easyconn.carman.common.R.string.permission_background_location_desc_onPhone);
            case 9:
                return context.getString(net.easyconn.carman.common.R.string.permission_camera_desc_onPhone);
            case 10:
            case 17:
            case 19:
            default:
                return "权限说明";
            case 11:
            case 12:
            case 15:
                return context.getString(net.easyconn.carman.common.R.string.permission_nearby_device_desc_onPhone);
            case 14:
                return context.getString(net.easyconn.carman.common.R.string.permission_read_phone_state_desc_onPhone);
            case 16:
                return Build.VERSION.SDK_INT >= 33 ? context.getString(net.easyconn.carman.common.R.string.permission_music_desc_onPhone) : context.getString(net.easyconn.carman.common.R.string.permission_sdcard_desc_onPhone);
            case 18:
                return context.getString(net.easyconn.carman.common.R.string.permission_content_notify_bar);
            case 20:
                return context.getString(net.easyconn.carman.common.R.string.permission_cast_screen_desc_onPhone);
        }
    }

    public static String b(Context context, int i7) {
        switch (i7) {
            case 1:
                return Build.VERSION.SDK_INT >= 33 ? context.getString(net.easyconn.carman.common.R.string.permission_image_onPhone) : context.getString(net.easyconn.carman.common.R.string.permission_sdcard_onPhone);
            case 2:
                return context.getString(net.easyconn.carman.common.R.string.permission_record_onPhone);
            case 3:
                return context.getString(net.easyconn.carman.common.R.string.permission_call_logs_onPhone);
            case 4:
                return context.getString(net.easyconn.carman.common.R.string.permission_contacts_onPhone);
            case 5:
                return context.getString(net.easyconn.carman.common.R.string.permission_dail_onPhone);
            case 6:
            case 13:
                return context.getString(net.easyconn.carman.common.R.string.permission_front_location_onPhone);
            case 7:
                return context.getString(net.easyconn.carman.common.R.string.permission_sdcard_onPhone);
            case 8:
                return context.getString(net.easyconn.carman.common.R.string.permission_background_location_onPhone);
            case 9:
                return context.getString(net.easyconn.carman.common.R.string.permission_camera_onPhone);
            case 10:
            case 17:
            case 19:
            default:
                return "权限说明";
            case 11:
            case 12:
            case 15:
                return context.getString(net.easyconn.carman.common.R.string.permission_nearby_device_onPhone);
            case 14:
                return context.getString(net.easyconn.carman.common.R.string.permission_read_phone_state_onPhone);
            case 16:
                return Build.VERSION.SDK_INT >= 33 ? context.getString(net.easyconn.carman.common.R.string.permission_music_onPhone) : context.getString(net.easyconn.carman.common.R.string.permission_sdcard_onPhone);
            case 18:
                return context.getString(net.easyconn.carman.common.R.string.permission_notification_bar_onPhone);
            case 20:
                return context.getString(Build.VERSION.SDK_INT >= 35 ? net.easyconn.carman.common.R.string.permission_cast_screen_onPhone_android_15 : net.easyconn.carman.common.R.string.permission_cast_screen_onPhone);
        }
    }

    public static String c(Context context, int i7) {
        switch (i7) {
            case 1:
            case 7:
            case 16:
                return context.getString(Build.VERSION.SDK_INT >= 33 ? net.easyconn.carman.common.R.string.permission_sdcard_tittle_onPhone_13 : net.easyconn.carman.common.R.string.permission_sdcard_tittle_onPhone);
            case 2:
                return context.getString(net.easyconn.carman.common.R.string.permission_record_tittle_onPhone);
            case 3:
                return context.getString(net.easyconn.carman.common.R.string.permission_call_logs_tittle_onPhone);
            case 4:
                return context.getString(net.easyconn.carman.common.R.string.permission_contacts_tittle_onPhone);
            case 5:
                return context.getString(net.easyconn.carman.common.R.string.permission_dail_tittle_onPhone);
            case 6:
            case 13:
                return context.getString(net.easyconn.carman.common.R.string.permission_front_location_tittle_onPhone);
            case 8:
                return context.getString(net.easyconn.carman.common.R.string.permission_background_location_tittle_onPhone);
            case 9:
                return context.getString(net.easyconn.carman.common.R.string.permission_camera_tittle_onPhone);
            case 10:
            case 17:
            case 19:
            default:
                return "权限说明";
            case 11:
            case 12:
            case 15:
                return context.getString(net.easyconn.carman.common.R.string.permission_nearby_device_tittle_onPhone);
            case 14:
                return context.getString(net.easyconn.carman.common.R.string.permission_read_phone_state_tittle_onPhone);
            case 18:
                return context.getString(net.easyconn.carman.common.R.string.permission_content_notify_bar);
            case 20:
                return context.getString(Build.VERSION.SDK_INT >= 35 ? net.easyconn.carman.common.R.string.permission_content_cast_screen_android_15 : net.easyconn.carman.common.R.string.permission_cast_screen_tittle_onPhone);
        }
    }

    public static int d(int i7) {
        switch (i7) {
            case 1:
            case 7:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_media;
            case 2:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_microphone;
            case 3:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_recents;
            case 4:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_contacts;
            case 5:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_keypad;
            case 6:
            case 13:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_position;
            case 8:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_backend;
            case 9:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_camera;
            case 10:
            case 14:
            case 17:
            case 19:
            default:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_state;
            case 11:
            case 12:
            case 15:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_device;
            case 16:
                return Build.VERSION.SDK_INT >= 33 ? net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_music : net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_media;
            case 18:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_screenshot;
            case 20:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_screenshot;
        }
    }

    public static int e(int i7) {
        switch (i7) {
            case 1:
            case 7:
            case 16:
                return Build.VERSION.SDK_INT >= 33 ? net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_music1 : net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_media1;
            case 2:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_microphone1;
            case 3:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_recents1;
            case 4:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_contacts1;
            case 5:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_keypad1;
            case 6:
            case 13:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_position1;
            case 8:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_position2;
            case 9:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_camera1;
            case 10:
            case 17:
            case 19:
            default:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_setting;
            case 11:
            case 12:
            case 15:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_device1;
            case 14:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_state1;
            case 18:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_screenshot;
            case 20:
                return Build.VERSION.SDK_INT >= 35 ? net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_mirror : net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_screenshot;
        }
    }

    public static int f(int i7) {
        switch (i7) {
            case 1:
            case 7:
            case 16:
                return Build.VERSION.SDK_INT >= 35 ? net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_music2 : net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_media2;
            case 2:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_microphone2;
            case 3:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_recents2;
            case 4:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_contacts2;
            case 5:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_keypad2;
            case 6:
            case 8:
            case 13:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_position2;
            case 9:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_camera2;
            case 10:
            case 17:
            case 19:
            default:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_setting;
            case 11:
            case 12:
            case 15:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_device2;
            case 14:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_state2;
            case 18:
                return net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_screenshot;
            case 20:
                return Build.VERSION.SDK_INT >= 35 ? net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_mirror : net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_screenshot;
        }
    }
}
