package com.google.android.libraries.navigation.internal.c;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.libraries.navigation.internal.b.t;
import com.google.android.libraries.navigation.internal.b.x;
import com.google.android.libraries.navigation.internal.b.y;
import com.google.android.libraries.navigation.internal.b.z;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class q extends t {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f21487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    @GuardedBy("mLock")
    private y f21488o;

    public q(String str, y yVar, @Nullable x xVar) {
        super(0, str, xVar);
        this.f21487n = new Object();
        this.f21488o = yVar;
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    protected final z b(com.google.android.libraries.navigation.internal.b.o oVar) {
        String str;
        String str2;
        try {
            byte[] bArr = oVar.f20412b;
            Map map = oVar.f20413c;
            String str3 = C.ISO88591_NAME;
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i7 = 1; i7 < strArrSplit.length; i7++) {
                    String[] strArrSplit2 = strArrSplit[i7].trim().split(ContainerUtils.KEY_VALUE_DELIMITER, 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(oVar.f20412b);
        }
        return new z(str, i.b(oVar));
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    public final void g() {
        super.g();
        synchronized (this.f21487n) {
            this.f21488o = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.b.t
    protected final /* bridge */ /* synthetic */ void h(Object obj) {
        y yVar;
        String str = (String) obj;
        synchronized (this.f21487n) {
            yVar = this.f21488o;
        }
        if (yVar != null) {
            yVar.b(str);
        }
    }
}
