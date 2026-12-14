package k5;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PackageManager f48716a;

    public g(PackageManager packageManager) {
        this.f48716a = packageManager;
    }

    private void b(ArrayList arrayList) {
        Collections.sort(arrayList, new i(this.f48716a));
    }

    private void c(ArrayList arrayList) {
        Collections.sort(arrayList, new j(this.f48716a));
    }

    public List a(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ResolveInfo resolveInfo = (ResolveInfo) it.next();
            String strTrim = resolveInfo.loadLabel(this.f48716a).toString().trim();
            if (strTrim.matches("^[0-9].*")) {
                arrayList2.add(resolveInfo);
            } else if (strTrim.matches("^[a-zA-Z].*")) {
                arrayList3.add(resolveInfo);
            } else {
                arrayList.add(resolveInfo);
            }
        }
        b(arrayList3);
        b(arrayList2);
        c(arrayList);
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
        return arrayList;
    }
}
