package h4;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class h0 extends net.easyconn.carman.sdk_communication.t0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f47836h;

    public h0(net.easyconn.carman.sdk_communication.q qVar) {
        super(qVar);
        this.f47836h = "";
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int a() {
        return 67200;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public int g() {
        if (this.f57079c.c() != null && this.f57079c.d() > 0) {
            this.f47836h = new String(this.f57079c.c(), 0, this.f57079c.d(), StandardCharsets.UTF_8);
        }
        if (this.f47836h.length() > 0) {
            try {
                Method declaredMethod = a2.g.class.getDeclaredMethod("o", String.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(net.easyconn.carman.sdk_communication.n.b(), this.f47836h);
            } catch (Exception e7) {
                L.e(this.f57077a, e7);
            }
        }
        return 0;
    }

    @Override // net.easyconn.carman.sdk_communication.t0
    public String toString() {
        return super.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f47836h;
    }
}
