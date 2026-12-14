package net.easyconn.carman.permission;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import java.util.Arrays;
import net.easyconn.carman.utils.PermissionCheck;

/* JADX INFO: loaded from: classes7.dex */
public class k extends e {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f56445s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private String f56446t0;

    public void H(int i7) {
        this.f56445s0 = i7;
    }

    public void I(String[] strArr) {
        this.f56441q0 = strArr;
    }

    @Override // net.easyconn.carman.permission.e
    public e.a f() {
        if (p() != null) {
            return PermissionCheck.checkPermissionGrant(net.easyconn.carman.common.base.x.a(), p()) ? e.a.STATE_GRANT : e.a.STATE_DENY;
        }
        return e.a.STATE_GRANT;
    }

    @Override // net.easyconn.carman.permission.e
    public String o() {
        return super.o();
    }

    @Override // net.easyconn.carman.permission.e
    public String[] p() {
        String[] strArr = this.f56441q0;
        return strArr != null ? strArr : PermissionCheck.getRequestPermissions(u());
    }

    @Override // net.easyconn.carman.permission.e
    public String q() {
        String str = this.f56446t0;
        if (str != null) {
            return str;
        }
        String[] strArr = this.f56441q0;
        if (strArr == null) {
            return super.q();
        }
        String str2 = String.format("%s-deniedForever", Arrays.toString(strArr));
        this.f56446t0 = str2;
        return str2;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean s() {
        return false;
    }

    @Override // net.easyconn.carman.permission.e
    public boolean t() {
        return false;
    }

    @Override // net.easyconn.carman.permission.e
    public int u() {
        return this.f56445s0;
    }

    @Override // net.easyconn.carman.permission.e
    public void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2) {
        String[] strArrP = p();
        if (activityResultLauncher == null || strArrP == null) {
            return;
        }
        activityResultLauncher.launch(strArrP);
    }
}
