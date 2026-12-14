package com.carbit.carbox.CBCore.s;

import android.content.pm.PackageManager;
import android.os.Build;
import com.carbit.carbox.CBCore.b0.lIiI;
import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.y.IL;
import java.lang.reflect.Method;
import reflect.android.permission.IPermissionManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class Lil extends com.carbit.carbox.CBCore.q.IL1Iii {

    public class IL1Iii extends lLi1LL {
        public IL1Iii() {
        }

        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            com.carbit.carbox.CBCore.x.iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    public Lil() {
        super(iILLL1.f528O8.m131O8oO888("permissionmgr"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IPermissionManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("permissionmgr"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL1Iii, com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇 */
    public void mo593() {
        com.carbit.carbox.CBCore.t.IL1Iii iL1Iii;
        super.mo593();
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getPermissionInfo"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getPermissionFlags"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("updatePermissionFlags"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("grantRuntimePermission"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("revokeRuntimePermission"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("shouldShowRequestPermissionRationale"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isPermissionRevokedByPolicy"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("startOneTimePermissionSession"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("stopOneTimePermissionSession"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setAutoRevokeExempted"));
        m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("isAutoRevokeExempted"));
        if (IL.Oo()) {
            m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getAllowlistedRestrictedPermissions"));
            m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("addAllowlistedRestrictedPermission"));
            iL1Iii = new com.carbit.carbox.CBCore.t.IL1Iii("removeAllowlistedRestrictedPermission");
        } else {
            if (Build.VERSION.SDK_INT != 31) {
                m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("checkPermission"));
                m594O8oO888(new com.carbit.carbox.CBCore.t.ILil("checkUidPermission", 1));
                m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("getWhitelistedRestrictedPermissions"));
                m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("addWhitelistedRestrictedPermission"));
                m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("removeWhitelistedRestrictedPermission"));
                m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("setDefaultBrowser"));
                m594O8oO888(new com.carbit.carbox.CBCore.t.IL1Iii("grantDefaultPermissionsToActiveLuiApp"));
                m597O8oO888("checkDeviceIdentifierAccess", (lLi1LL) new IL1Iii());
                return;
            }
            iL1Iii = new com.carbit.carbox.CBCore.t.IL1Iii("revokePostNotificationPermissionWithoutKillForTest");
        }
        m594O8oO888(iL1Iii);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("permissionmgr");
        com.carbit.carbox.CBCore.b0.iILLL1.f123o0o0.m127O8(obj2);
        PackageManager packageManagerM125O8oO888 = lIiI.f160o0o0.m125O8oO888(com.carbit.carbox.CBCore.b0.iILLL1.Oo.m121O8oO888(com.carbit.carboxcore.IL1Iii.m803o8OOoO0(), new Object[0]));
        if (packageManagerM125O8oO888 != null) {
            try {
                com.carbit.carbox.CBCore.b0.ILL.f58O8.m130Ooo(packageManagerM125O8oO888, obj2);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }
}
