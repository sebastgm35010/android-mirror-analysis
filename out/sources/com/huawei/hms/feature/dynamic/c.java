package com.huawei.hms.feature.dynamic;

import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f43181b = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f43182c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set<String> f43183a;

    private c() {
    }

    public static c a() {
        return f43182c;
    }

    public final void a(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("installed_module_name");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            Logger.w(f43181b, "Get installed module name failed.");
            this.f43183a = new HashSet();
        } else {
            Logger.i(f43181b, "Installed module name:".concat(String.valueOf(stringArrayList)));
            this.f43183a = new HashSet(stringArrayList);
        }
    }
}
