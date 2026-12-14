package t2;

import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.common.httpapi.SDKConfigParams;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f60206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f60207b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f60208c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f60209d = new C0358a(this);

    /* JADX INFO: renamed from: t2.a$a, reason: collision with other inner class name */
    class C0358a extends HashMap {
        C0358a(a aVar) {
            put(-1, 1);
            put(101, 2);
            put(102, 4);
        }
    }

    public HashMap a() {
        return this.f60206a;
    }

    public boolean b() {
        return this.f60208c;
    }

    public boolean c() {
        return this.f60207b;
    }

    public void d(HashMap map) {
        this.f60206a = map;
        if (map != null) {
            SDKConfigParams sDKConfigParams = (SDKConfigParams) map.get(SDKConfigParams.KEY_IS_VALID);
            if (sDKConfigParams != null && (sDKConfigParams.getValue() instanceof Boolean)) {
                this.f60207b = ((Boolean) sDKConfigParams.getValue()).booleanValue();
            }
            SDKConfigParams sDKConfigParams2 = (SDKConfigParams) map.get(SDKConfigParams.KEY_IS_EXPIRED);
            if (sDKConfigParams2 == null || !(sDKConfigParams2.getValue() instanceof Boolean)) {
                return;
            }
            this.f60208c = ((Boolean) sDKConfigParams2.getValue()).booleanValue();
        }
    }

    public String toString() {
        return "SDKResponseConfigCache{mCacheConfig=" + this.f60206a + ", isKeyValid=" + this.f60207b + ", isKeyExpired=" + this.f60208c + '}';
    }
}
