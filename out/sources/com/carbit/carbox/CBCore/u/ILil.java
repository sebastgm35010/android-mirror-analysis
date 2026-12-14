package com.carbit.carbox.CBCore.u;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carbox.CBCore.y.IiL;
import com.google.android.gms.actions.SearchIntents;
import java.lang.reflect.Method;
import java.util.Arrays;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends com.carbit.carbox.CBCore.q.ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public IInterface f728o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public String f729;

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e A[PHI: r1
  0x002e: PHI (r1v5 java.lang.Object) = (r1v4 java.lang.Object), (r1v32 java.lang.Object) binds: [B:11:0x0025, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[PHI: r2 r5
  0x0062: PHI (r2v22 java.lang.String) = (r2v5 java.lang.String), (r2v24 java.lang.String) binds: [B:27:0x0060, B:22:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x0062: PHI (r5v9 java.lang.Object) = (r5v2 java.lang.Object), (r5v11 java.lang.Object) binds: [B:27:0x0060, B:22:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x0103 A[PHI: r1
  0x0103: PHI (r1v16 java.lang.Object) = (r1v15 java.lang.Object), (r1v20 java.lang.Object) binds: [B:62:0x0101, B:59:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    @Override // com.carbit.carbox.CBCore.q.ILil, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String authority;
        String path;
        Object obj2;
        Object obj3;
        Bundle bundle;
        com.carbit.carbox.CBCore.a0.ILil.m82O8oO888("SystemProviderStub", this, obj, method, objArr);
        if ("asBinder".equals(method.getName())) {
            return method.invoke(this.f728o0O0O, objArr);
        }
        boolean z6 = false;
        if (objArr != null && objArr.length > 0) {
            Object obj4 = objArr[0];
            boolean z7 = true;
            if (obj4 instanceof Uri) {
                Uri uri = (Uri) obj4;
                authority = uri.getAuthority();
                path = uri.getPath();
            } else {
                obj4 = objArr[1];
                if (obj4 instanceof Uri) {
                    Uri uri2 = (Uri) obj4;
                    authority = uri2.getAuthority();
                    path = uri2.getPath();
                } else {
                    path = "";
                    authority = path;
                }
            }
            if (IL.m756oo0OOO8()) {
                Object obj5 = objArr[1];
                if (obj5 instanceof String) {
                    authority = (String) obj5;
                    obj2 = objArr[2];
                    if (obj2 instanceof String) {
                        path = (String) obj2;
                    }
                }
            } else {
                Object obj6 = objArr[2];
                if (obj6 instanceof String) {
                    authority = (String) obj6;
                    obj2 = objArr[3];
                    if (obj2 instanceof String) {
                        path = (String) obj2;
                    }
                }
            }
            LlLLL.m693O8oO888("SystemProviderStub", "auth=" + authority + ", path=" + path);
            if (TextUtils.equals(authority, "settings")) {
                if (TextUtils.equals(method.getName(), NotificationCompat.CATEGORY_CALL)) {
                    Object obj7 = objArr[2];
                    Object obj8 = objArr[3];
                    boolean z8 = obj7 instanceof String;
                    if (z8 && TextUtils.equals((String) obj7, "GET_secure") && (obj8 instanceof String)) {
                        String str = (String) obj8;
                        if (TextUtils.equals(str, "show_notification_snooze") || TextUtils.equals(str, "bluetooth_address")) {
                            return null;
                        }
                    } else if (!z8 || !TextUtils.equals((String) obj7, "GET_system") || !(obj8 instanceof String) || !TextUtils.equals((String) obj8, "accelerometer_rotation")) {
                    }
                } else if (TextUtils.equals(method.getName(), SearchIntents.EXTRA_QUERY) && TextUtils.equals(path, "/secure")) {
                    if (IL.m756oo0OOO8()) {
                        obj3 = objArr[3];
                        if (obj3 instanceof Bundle) {
                            bundle = (Bundle) obj3;
                        } else {
                            bundle = null;
                        }
                    } else {
                        obj3 = objArr[4];
                        if (obj3 instanceof Bundle) {
                            bundle = (Bundle) obj3;
                        } else {
                            bundle = null;
                        }
                    }
                    if (bundle != null) {
                        for (String str2 : bundle.keySet()) {
                            if (TextUtils.equals(str2, "android:query-arg-sql-selection-args")) {
                                Object obj9 = bundle.get(str2);
                                if ((obj9 instanceof Object[]) && Arrays.asList((Object[]) obj9).contains("bluetooth_address")) {
                                    return null;
                                }
                            }
                        }
                    }
                }
                z7 = false;
            } else {
                z7 = false;
            }
            Object obj10 = objArr[0];
            if (obj10 instanceof String) {
                objArr[0] = this.f729;
                if ("android_id".equals(obj10)) {
                    return IL1Iii.m633O8oO888("android_id", "");
                }
            } else if (com.carbit.carbox.CBCore.e0.IL1Iii.f275O8oO888.m104O8oO888().isInstance(obj10)) {
                IiL.m769O8oO888(obj10, com.carbit.carboxcore.IL1Iii.m797o0o8());
            }
            z6 = z7;
        }
        Object objInvoke = method.invoke(this.f728o0O0O, objArr);
        if (z6 && (objInvoke instanceof Bundle)) {
            StringBuilder sb = new StringBuilder();
            sb.append("invoke: result: ACCELEROMETER_ROTATION: value=");
            Bundle bundle2 = (Bundle) objInvoke;
            sb.append(bundle2.getString(EasyDriveProp.VALUE));
            LlLLL.m693O8oO888("SystemProviderStub", sb.toString());
            bundle2.putString(EasyDriveProp.VALUE, "1");
        }
        return objInvoke;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return this.f728o0O0O;
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IInterface m635O8oO888(IInterface iInterface, String str) {
        this.f728o0O0O = iInterface;
        this.f729 = str;
        mo351Ooo();
        return (IInterface) m599O();
    }
}
