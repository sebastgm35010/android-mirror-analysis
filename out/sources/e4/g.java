package e4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.bluetoothpair.p;
import net.easyconn.carman.common.dialog.StandardCheckedDialog;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.utils.BlueToothPhoneTools;
import net.easyconn.carman.i1;
import net.easyconn.carman.phone.model.CustomContact;
import net.easyconn.carman.phone.model.PinyinBaseUnit;
import net.easyconn.carman.phone.model.PinyinUnit;
import net.easyconn.carman.sdk_communication.P2C.ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.VoiceBridgeUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f47401a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f47402b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f47403c;

    class a extends StandardCheckedDialog.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f47404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f47405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0 f47406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Context f47407d;

        /* JADX INFO: renamed from: e4.g$a$a, reason: collision with other inner class name */
        class RunnableC0207a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f47408b;

            RunnableC0207a(Context context) {
                this.f47408b = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (VoiceBridgeUtils.getImpl().isCalling()) {
                    v.f(this.f47408b, R.string.dial_by_phone);
                    return;
                }
                String string = this.f47408b.getString(R.string.please_keep_app_open);
                String string2 = this.f47408b.getString(R.string.placeholder_app);
                Context context = this.f47408b;
                v.h(context, string.replace(string2, AppInfoUtil.getSelfAppName(context)));
            }
        }

        a(String str, String str2, b0 b0Var, Context context) {
            this.f47404a = str;
            this.f47405b = str2;
            this.f47406c = b0Var;
            this.f47407d = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(String str, String str2, b0 b0Var, Context context, boolean z6) {
            if (z6) {
                g.f47402b = true;
                Intent intent = new Intent("android.intent.action.CALL");
                intent.setData(Uri.parse("tel:" + str));
                x.a().startActivity(intent);
                i1.onAction(NewMotion.GLOBAL_PHONE.value, str2);
                if (b0Var.a0() && b0Var.n()) {
                    net.easyconn.carman.j.q(new RunnableC0207a(context), 400L);
                }
            }
        }

        @Override // net.easyconn.carman.common.dialog.StandardCheckedDialog.c
        public void c(boolean z6) {
            g.f47401a = true;
            L.i("PhoneUtils", "callPhone:true");
            try {
                final String str = this.f47404a;
                final String str2 = this.f47405b;
                final b0 b0Var = this.f47406c;
                final Context context = this.f47407d;
                PermissionCheck.startCheckPermission(5, new PermissionCheck.RequestResultListener() { // from class: e4.f
                    @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                    public final void onResult(boolean z7) {
                        this.f47396b.e(str, str2, b0Var, context, z7);
                    }
                });
            } catch (Exception e7) {
                L.e("PhoneUtils", e7);
            }
            if (z6) {
                SpUtil.put(this.f47407d, "is_not_alert_next_time", Boolean.TRUE);
            }
        }
    }

    class b implements c4.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f47410b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ String f47411f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ String f47412g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ i2.b f47413h0;

        b(Context context, String str, String str2, i2.b bVar) {
            this.f47410b = context;
            this.f47411f0 = str;
            this.f47412g0 = str2;
            this.f47413h0 = bVar;
        }

        @Override // c4.e
        public void C(List list) {
            g.p(this.f47410b, this.f47411f0, this.f47412g0, this.f47413h0);
        }

        @Override // c4.e
        public void u() {
            this.f47413h0.b(this.f47411f0);
        }
    }

    public interface c {
        void a();
    }

    private static void c(Context context, String str, String str2, List list, Map map, List list2, i2.b bVar, int i7) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CustomContact customContact = (CustomContact) it.next();
            if (map.size() <= customContact.m().size()) {
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < map.size(); i8++) {
                    Iterator it2 = ((PinyinUnit) customContact.m().get(i8)).f().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            arrayList.add(0);
                            break;
                        }
                        if (((List) map.get(Integer.valueOf(i8))).contains(g(((PinyinBaseUnit) it2.next()).h()))) {
                            arrayList.add(1);
                            break;
                        }
                    }
                }
                if (arrayList.size() > 0 && arrayList.size() == map.size()) {
                    boolean z6 = false;
                    for (int i9 = 0; i9 < arrayList.size() && (i7 <= 0 || i9 != i7); i9++) {
                        if (((Integer) arrayList.get(i9)).intValue() != 1) {
                            z6 = true;
                        }
                    }
                    if (!z6) {
                        list2.add(customContact);
                    }
                }
            }
        }
        if (list2.size() == 0) {
            if (i7 > 1) {
                c(context, str, str2, list, map, list2, bVar, i7 - 1);
                return;
            } else if (i7 == 1) {
                c(context, str, str2, list, map, list2, bVar, 0);
                return;
            } else {
                bVar.b(str2);
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            CustomContact customContact2 = (CustomContact) it3.next();
            arrayList2.add(customContact2.getName());
            arrayList3.add(customContact2.l());
        }
        bVar.a(str2, arrayList2, arrayList3);
    }

    public static void e(Context context, String str, String str2) {
        f(context, str, str2, true);
    }

    private static void f(final Context context, String str, final String str2, boolean z6) {
        List arrayList;
        if (str2 == null || "".equals(str2)) {
            return;
        }
        String string = SpUtil.getString(context, "MY_PHONE_CALL_LOG", "");
        if (string == null || string.isEmpty()) {
            arrayList = null;
        } else {
            L.d("PhoneUtils", "parseing:" + string);
            try {
                arrayList = GsonUtils.parseArray(string, b4.a.c.class);
            } catch (Throwable th) {
                L.e("PhoneUtils", th.toString());
                arrayList = null;
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        b4.a.c cVar = new b4.a.c();
        cVar.setName(str);
        cVar.setNumber(str2);
        cVar.setTime(Long.toString(System.currentTimeMillis()));
        int i7 = 0;
        while (i7 < arrayList.size() && ((b4.a.c) arrayList.get(i7)).compareTo(cVar) != 0) {
            i7++;
        }
        if (i7 < arrayList.size()) {
            arrayList.remove(i7);
        }
        arrayList.add(0, cVar);
        if (arrayList.size() > 20) {
            arrayList.remove(20);
        }
        SpUtil.put(context, "MY_PHONE_CALL_LOG", GsonUtils.toJson(arrayList));
        final String str3 = z6 ? "ble" : "click";
        L.i("PhoneUtils", "-----" + Build.BRAND);
        final b0 b0VarM = h0.k(context).m();
        if (SpUtil.getBoolean(context, "is_not_alert_next_time", false) || !z6) {
            f47401a = true;
            try {
                if (b0VarM.q0() && p.R()) {
                    ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH ecp_p2c_car_callout_by_bluetooth = new ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH(context);
                    ecp_p2c_car_callout_by_bluetooth.a(str);
                    ecp_p2c_car_callout_by_bluetooth.b(str2);
                    b0VarM.e(ecp_p2c_car_callout_by_bluetooth);
                    i1.onAction(NewMotion.GLOBAL_PHONE.value, "BT_" + str3);
                } else {
                    PermissionCheck.startCheckPermission(5, new PermissionCheck.RequestResultListener() { // from class: e4.d
                        @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                        public final void onResult(boolean z7) {
                            g.o(str2, str3, b0VarM, context, z7);
                        }
                    });
                }
            } catch (Exception e7) {
                L.e("PhoneUtils", e7);
            }
        } else {
            StandardCheckedDialog standardCheckedDialog = (StandardCheckedDialog) net.easyconn.carman.common.dialog.c.a(StandardCheckedDialog.class);
            if (standardCheckedDialog != null) {
                standardCheckedDialog.setTitle("拨号");
                standardCheckedDialog.setContent(l(context, str2, str));
                standardCheckedDialog.setCancelable(false);
                standardCheckedDialog.setCanceledOnTouchOutside(false);
                standardCheckedDialog.setActionListener(new a(str2, str3, b0VarM, context));
                standardCheckedDialog.show();
            }
        }
        c cVar2 = f47403c;
        if (cVar2 != null) {
            cVar2.a();
        }
    }

    private static String g(String str) {
        if (str.startsWith("zh")) {
            str = bc.aJ + str.substring(2);
        } else if (str.startsWith("ch")) {
            str = bc.aL + str.substring(2);
        } else if (str.startsWith("sh")) {
            str = bc.aH + str.substring(2);
        } else if (str.startsWith("l")) {
            str = "n" + str.substring(1);
        } else if (str.startsWith("f")) {
            str = bc.aM + str.substring(1);
        }
        if (str.endsWith("ang")) {
            return str.substring(0, str.length() - 1);
        }
        if (str.endsWith("eng")) {
            return str.substring(0, str.length() - 1);
        }
        return str.endsWith("ing") ? str.substring(0, str.length() - 1) : str;
    }

    public static void h(Activity activity) {
        activity.requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 0);
        if (m("android.permission.READ_CONTACTS") || ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.READ_CONTACTS")) {
            return;
        }
        l2.e.b(activity, R.string.contacts_permission_denied);
    }

    public static void i(Context context, String str, String str2) {
        if (!BlueToothPhoneTools.c() || BlueToothPhoneTools.b()) {
            f(context, str, str2, false);
        } else {
            BlueToothPhoneTools.f();
        }
    }

    public static String j(String str) {
        return str.replaceAll("\\s+", "").replaceAll("-", "");
    }

    public static void k(Context context, String str, String str2, i2.b bVar, int i7) {
        if (i7 != 0) {
            bVar.c(str2);
            return;
        }
        List listE = b4.c.f().e();
        if (listE != null && listE.size() != 0) {
            p(context, str, str2, bVar);
        } else {
            b4.c.f().n(new b(context, str, str2, bVar));
            b4.c.f().i(context);
        }
    }

    private static String l(Context context, String str, String str2) {
        if (str2.equals("")) {
            L.i("PhoneUtils", "01");
            if (str.length() > 11) {
                str = str.substring(0, 11);
            }
            return String.format(context.getString(R.string.is_alert_next_time), str);
        }
        if (str2.length() < 14) {
            L.i("PhoneUtils", "02");
            return String.format(context.getString(R.string.is_alert_next_time), str2);
        }
        for (int i7 = 0; i7 < str2.length(); i7++) {
            L.i("PhoneUtils", "03");
            if ((str2.getBytes()[i7] >= 97 && str2.getBytes()[i7] <= 122) || ((str2.getBytes()[i7] >= 65 && str2.getBytes()[i7] <= 90) || (str2.getBytes()[i7] >= 48 && str2.getBytes()[i7] <= 57))) {
                L.i("PhoneUtils", "04");
                return String.format(context.getString(R.string.is_alert_next_time), str2.substring(0, 14));
            }
        }
        L.i("PhoneUtils", "05");
        return String.format(context.getString(R.string.is_alert_next_time), str2);
    }

    private static boolean m(String str) {
        return ContextCompat.checkSelfPermission(x.a(), str) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Context context) {
        if (VoiceBridgeUtils.getImpl().isCalling()) {
            v.f(context, R.string.dial_by_phone);
        } else {
            v.h(context, context.getString(R.string.please_keep_app_open).replace(context.getString(R.string.placeholder_app), AppInfoUtil.getSelfAppName(context)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(String str, String str2, b0 b0Var, final Context context, boolean z6) {
        if (z6) {
            f47402b = true;
            Intent intent = new Intent("android.intent.action.CALL");
            intent.setData(Uri.parse("tel:" + str));
            intent.setFlags(268435456);
            L.e("PhoneUtils", "call phone by phone");
            x.a().startActivity(intent);
            i1.onAction(NewMotion.GLOBAL_PHONE.value, str2);
            if (b0Var.a0() && b0Var.n()) {
                net.easyconn.carman.j.q(new Runnable() { // from class: e4.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.n(context);
                    }
                }, 300L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(Context context, String str, String str2, i2.b bVar) {
        List listE = b4.c.f().e();
        if (listE == null || listE.size() == 0) {
            bVar.b(str);
            return;
        }
        String strR = r(str2);
        ArrayList arrayList = new ArrayList();
        h.b(strR, arrayList);
        HashMap map = new HashMap();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            PinyinUnit pinyinUnit = (PinyinUnit) arrayList.get(i7);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = pinyinUnit.f().iterator();
            while (it.hasNext()) {
                arrayList2.add(g(((PinyinBaseUnit) it.next()).h()));
            }
            map.put(Integer.valueOf(i7), arrayList2);
        }
        c(context, strR, str, listE, map, new ArrayList(), bVar, map.size());
    }

    public static void q(c cVar) {
        f47403c = cVar;
    }

    private static String r(String str) {
        return str.replace(",", "");
    }
}
