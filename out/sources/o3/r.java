package o3;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f59171b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f59170a = "ProtocolCompatibleHelper";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59172c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f59173d = new HashMap();

    public r(Context context) {
        b(context);
    }

    private void b(Context context) {
        this.f59171b = context;
        Map map = (Map) new Gson().fromJson(t3.d.c(context, "sp_cache_ble_device_protocol", ""), TypeToken.getParameterized(Map.class, String.class, Boolean.class).getType());
        t3.h.a("ProtocolCompatibleHelper  init temp = " + new Gson().toJson(map));
        if (map != null) {
            this.f59173d.putAll(map);
        }
    }

    public void a(String str) {
        this.f59172c = true;
        if (!this.f59173d.containsKey(str)) {
            this.f59173d.put(str, Boolean.TRUE);
        }
        t3.d.d(this.f59171b, "sp_cache_ble_device_protocol", new Gson().toJson(this.f59173d));
    }

    public boolean c() {
        return this.f59172c;
    }

    public void d(String str) {
        t3.h.a("ProtocolCompatibleHelper  onConnected");
        Boolean bool = (Boolean) this.f59173d.get(str);
        this.f59172c = bool != null && bool.booleanValue();
    }
}
