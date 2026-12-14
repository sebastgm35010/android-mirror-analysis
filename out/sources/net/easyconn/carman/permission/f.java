package net.easyconn.carman.permission;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.DialogTips;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f {
    private static e a(Context context) {
        b bVar = new b();
        String string = context.getString(net.easyconn.carman.common.R.string.pxsj_permission_metty_notify);
        bVar.F(string);
        bVar.x(string);
        bVar.A(context.getString(net.easyconn.carman.common.R.string.pxsj_permission_metty_notify));
        bVar.E(net.easyconn.carman.theme.dark.R.drawable.selector_logo_floatview);
        bVar.C(0);
        return bVar;
    }

    public static e b(Context context) {
        c cVar = new c();
        int i7 = Build.VERSION.SDK_INT;
        cVar.F(context.getString(i7 >= 35 ? net.easyconn.carman.common.R.string.permission_content_cast_screen_android_15 : net.easyconn.carman.common.R.string.permission_content_cast_screen));
        cVar.x(z.b(context, 20));
        cVar.A(z.a(context, 20));
        cVar.E(z.d(20));
        cVar.B(net.easyconn.carman.ec.R.drawable.selector_logo_screen);
        cVar.w(context.getString(net.easyconn.carman.common.R.string.permission_setting_text_cast_screen_on_car));
        cVar.z(context.getString(net.easyconn.carman.common.R.string.d_permission_desc_screen));
        cVar.C(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_screenshot);
        cVar.y(context.getString(net.easyconn.carman.common.R.string.permission_setting_text_cast_screen_on_car));
        cVar.D(0);
        if (i7 >= 35) {
            cVar.C(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_mirror);
            cVar.w(context.getString(net.easyconn.carman.common.R.string.permission_cast_screen_onCar_for_android15));
        }
        return cVar;
    }

    public static e c(Context context, PermissionCheck.PermissionsCache permissionsCache) {
        k kVar = new k();
        String str = (String) AppInfoUtil.getSelfAppName(context);
        String strC = z.c(context, permissionsCache.getPermissionType());
        kVar.F(strC);
        kVar.H(permissionsCache.getPermissionType());
        kVar.x(z.b(context, permissionsCache.getPermissionType()));
        kVar.A(z.a(context, permissionsCache.getPermissionType()));
        kVar.E(z.d(permissionsCache.getPermissionType()));
        kVar.B(net.easyconn.carman.ec.R.drawable.selector_logo_screen);
        kVar.w(String.format(Locale.getDefault(), context.getString(net.easyconn.carman.common.R.string.permission_system_dialog_onCar), strC));
        kVar.I(permissionsCache.getPermissions());
        kVar.C(z.e(permissionsCache.getPermissionType()));
        kVar.y(String.format(Locale.getDefault(), context.getString(net.easyconn.carman.common.R.string.permission_setting_text_common_on_car), str, strC, str));
        kVar.D(z.f(permissionsCache.getPermissionType()));
        if (8 == permissionsCache.getPermissionType()) {
            kVar.y(String.format(Locale.getDefault(), context.getString(net.easyconn.carman.common.R.string.permission_setting_text_common_on_car_for_bg_nav), str, strC, str));
            kVar.G(context.getString(net.easyconn.carman.common.R.string.permission_background_location_sub_content));
        }
        return kVar;
    }

    public static e d(Context context, int i7) {
        switch (i7) {
            case 17:
                return g(context);
            case 18:
                return h(context);
            case 19:
                return i(context);
            case 20:
                return b(context);
            case 21:
            case 22:
            default:
                return e(context, i7);
            case 23:
                return a(context);
            case 24:
                return j(context);
        }
    }

    public static e e(Context context, int i7) {
        k kVar = new k();
        String str = (String) AppInfoUtil.getSelfAppName(context);
        String strC = z.c(context, i7);
        kVar.F(strC);
        kVar.H(i7);
        kVar.x(z.b(context, i7));
        kVar.A(z.a(context, i7));
        kVar.E(z.d(i7));
        kVar.B(net.easyconn.carman.ec.R.drawable.selector_logo_screen);
        kVar.w(String.format(Locale.getDefault(), context.getString(net.easyconn.carman.common.R.string.permission_system_dialog_onCar), strC));
        kVar.y(String.format(Locale.getDefault(), context.getString(net.easyconn.carman.common.R.string.permission_setting_text_common_on_car), str, strC, str));
        kVar.I(PermissionCheck.getRequestPermissions(i7));
        kVar.C(z.e(i7));
        kVar.D(z.f(i7));
        if (8 == i7) {
            kVar.y(String.format(Locale.getDefault(), context.getString(net.easyconn.carman.common.R.string.permission_setting_text_common_on_car_for_bg_nav), str, strC, str));
            kVar.G(context.getString(net.easyconn.carman.common.R.string.permission_background_location_sub_content));
        }
        if (20 == i7 && Build.VERSION.SDK_INT >= 35) {
            kVar.w(context.getString(net.easyconn.carman.common.R.string.permission_cast_screen_onCar_for_android15));
        }
        return kVar;
    }

    public static List f(Context context, DialogTips dialogTips, boolean z6) {
        ArrayList arrayList = new ArrayList();
        e eVarD = d(context, 17);
        if ((dialogTips.isLand() || dialogTips.isShowLandScape()) && eVarD.f() != e.a.STATE_GRANT) {
            arrayList.add(eVarD);
        }
        e eVarD2 = d(context, 18);
        new g();
        if (dialogTips.isShowPostNotificationBar() && eVarD2.f() != e.a.STATE_GRANT) {
            arrayList.add(eVarD2);
        }
        e eVarD3 = d(context, 19);
        if (dialogTips.isShowReadNotification() && eVarD3.f() != e.a.STATE_GRANT) {
            arrayList.add(eVarD3);
        }
        e eVarD4 = d(context, 20);
        if (dialogTips.isShowToMirror() && eVarD4.f() != e.a.STATE_GRANT) {
            arrayList.add(eVarD4);
        }
        if (z6) {
            L.d("CheckingPermissionEntityUtils", "getEasyConnCheckingPermission permissions = " + arrayList);
        }
        return arrayList;
    }

    public static e g(Context context) {
        d dVar = new d();
        String str = (String) AppInfoUtil.getSelfAppName(context);
        String string = context.getString(net.easyconn.carman.common.R.string.permission_content_float_view);
        dVar.F(string);
        dVar.x(string);
        dVar.A(context.getString(net.easyconn.carman.common.R.string.d_permission_desc_floatview));
        dVar.E(net.easyconn.carman.ec.R.drawable.selector_logo_floatview);
        dVar.w(context.getString(net.easyconn.carman.common.R.string.d_permission_content_floatview));
        dVar.z(context.getString(net.easyconn.carman.common.R.string.d_permission_desc_floatview));
        dVar.B(net.easyconn.carman.ec.R.drawable.selector_logo_floatview);
        dVar.C(0);
        dVar.y(String.format(context.getString(net.easyconn.carman.common.R.string.permission_setting_text_float_window_on_car), str, str));
        dVar.D(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_suspension);
        return dVar;
    }

    public static e h(Context context) {
        g gVar = new g();
        String str = (String) AppInfoUtil.getSelfAppName(context);
        String string = context.getString(net.easyconn.carman.common.R.string.permission_content_notify_bar);
        gVar.F(string);
        gVar.x(string);
        gVar.A(context.getString(net.easyconn.carman.common.R.string.permission_notification_bar_desc_onPhone));
        gVar.E(net.easyconn.carman.ec.R.drawable.selector_logo_notifybar);
        gVar.B(net.easyconn.carman.ec.R.drawable.selector_logo_notifybar);
        gVar.w(context.getString(net.easyconn.carman.common.R.string.permission_notification_bar_on_car));
        gVar.z(context.getString(net.easyconn.carman.common.R.string.permission_notification_bar_on_car));
        gVar.C(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_notificationbar3);
        gVar.y(String.format(context.getString(net.easyconn.carman.common.R.string.permission_setting_text_notify_bar_on_car), str));
        gVar.D(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_notice);
        if (Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
            gVar.x(z.b(context, 18));
            gVar.E(net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_notificationbar);
            gVar.B(net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_notificationbar);
        }
        return gVar;
    }

    public static e i(Context context) {
        h hVar = new h();
        String string = context.getString(net.easyconn.carman.common.R.string.d_permission_content_notify);
        String str = (String) AppInfoUtil.getSelfAppName(context);
        hVar.F(string);
        hVar.x(context.getString(net.easyconn.carman.common.R.string.d_permission_content_notify));
        hVar.A(context.getString(net.easyconn.carman.common.R.string.d_permission_desc_notify));
        hVar.E(net.easyconn.carman.ec.R.drawable.selector_logo_notify);
        hVar.B(net.easyconn.carman.ec.R.drawable.selector_logo_notify);
        hVar.w(context.getString(net.easyconn.carman.common.R.string.d_permission_content_notify));
        hVar.z(context.getString(net.easyconn.carman.common.R.string.d_permission_desc_notify));
        hVar.C(0);
        hVar.y(String.format(context.getString(net.easyconn.carman.common.R.string.permission_setting_text_notify_on_car), str, str));
        hVar.D(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_notice);
        return hVar;
    }

    private static e j(Context context) {
        j jVar = new j();
        String string = context.getString(net.easyconn.carman.common.R.string.pxsj_permission_file);
        jVar.F(string);
        jVar.x(string);
        jVar.A(context.getString(net.easyconn.carman.common.R.string.d_permission_desc_story));
        jVar.E(net.easyconn.carman.theme.dark.R.drawable.selector_logo_floatview);
        jVar.C(0);
        return jVar;
    }
}
