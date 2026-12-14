package com.carbit.carboxcore.fake.service;

import com.carbit.carbox.CBCore.o0.iILLL1;
import com.carbit.carbox.CBCore.q.lLi1LL;
import com.carbit.carbox.CBCore.x.iIlLiL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.fake.hook.ProxyMethod;
import java.io.File;
import java.lang.reflect.Method;
import reflect.android.os.mount.IMountService$Stub;
import reflect.android.os.storage.IStorageManager$Stub;

/* JADX INFO: loaded from: classes.dex */
public class IStorageManagerProxy extends com.carbit.carbox.CBCore.q.IL1Iii {

    @ProxyMethod("getVolumeList")
    public static class GetVolumeList extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            if (objArr == null || objArr.length == 0) {
                return method.invoke(obj, objArr);
            }
            if (objArr[0] instanceof Integer) {
                if (IL.Oo()) {
                    objArr[0] = Integer.valueOf(com.carbit.carboxcore.IL1Iii.m796Oo8ooOo());
                } else {
                    objArr[0] = Integer.valueOf(com.carbit.carboxcore.IL1Iii.m797o0o8());
                }
            }
            iIlLiL.m709Ooo(objArr);
            return method.invoke(obj, objArr);
        }
    }

    @ProxyMethod("mkdirs")
    public static class MkDirs extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            int i7 = 0;
            File file = new File((String) (objArr.length == 1 ? objArr[0] : objArr[1]));
            if (!file.exists() && !file.mkdirs()) {
                i7 = -1;
            }
            return Integer.valueOf(i7);
        }
    }

    @ProxyMethod("fixupAppDir")
    public static class fixupAppDir extends lLi1LL {
        @Override // com.carbit.carbox.CBCore.q.lLi1LL
        /* JADX INFO: renamed from: 〇Ooo */
        public Object mo607Ooo(Object obj, Method method, Object[] objArr) throws Throwable {
            return null;
        }
    }

    public IStorageManagerProxy() {
        super(iILLL1.f528O8.m131O8oO888("mount"));
    }

    @Override // com.carbit.carbox.CBCore.q.IL
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public boolean mo348O8oO888() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o0〇o0 */
    public boolean mo601o0o0() {
        return false;
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇o〇0O〇0O */
    public Object mo603o0O0O() {
        return IL.m763o0O0O() ? IStorageManager$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("mount")) : IMountService$Stub.asInterface.m131O8oO888(iILLL1.f528O8.m131O8oO888("mount"));
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo596O8oO888(Object obj, Object obj2) {
        m592O8oO888("mount");
    }
}
