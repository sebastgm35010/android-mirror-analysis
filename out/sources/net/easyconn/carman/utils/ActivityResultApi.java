package net.easyconn.carman.utils;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ActivityResultApi {
    public static final String TAG = "ActivityResultApi";
    private List<net.easyconn.carman.permission.e> mPermissionUrl = new ArrayList();

    public interface ActivityResultListener {
        void onActivityResult(boolean z6, Intent intent);
    }

    public static boolean isAllPermissionGranted(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(net.easyconn.carman.permission.f.d(context, 6));
        arrayList.add(net.easyconn.carman.permission.f.d(context, 8));
        arrayList.add((net.easyconn.carman.permission.d) net.easyconn.carman.permission.f.d(context, 17));
        arrayList.add((net.easyconn.carman.permission.g) net.easyconn.carman.permission.f.d(context, 18));
        arrayList.add(net.easyconn.carman.permission.f.d(context, 9));
        arrayList.add(net.easyconn.carman.permission.f.d(context, 2));
        arrayList.add((net.easyconn.carman.permission.b) net.easyconn.carman.permission.f.d(context, 23));
        arrayList.add(net.easyconn.carman.permission.f.d(context, 14));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((net.easyconn.carman.permission.e) it.next()).f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
                return false;
            }
        }
        return true;
    }
}
