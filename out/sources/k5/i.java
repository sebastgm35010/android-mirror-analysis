package k5;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import java.util.Comparator;

/* JADX INFO: loaded from: classes8.dex */
public class i implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PackageManager f48719b;

    public i(PackageManager packageManager) {
        this.f48719b = packageManager;
    }

    private String b(String str) {
        String strSubstring = str.trim().substring(0, 1);
        return strSubstring.matches("^[a-zA-Z].*") ? strSubstring.toUpperCase() : strSubstring;
    }

    private String c(String str) {
        return (TextUtils.isEmpty(str) ? "" : str.replaceAll("\\s", "")).trim();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
        return b(c(resolveInfo.loadLabel(this.f48719b).toString().trim())).compareTo(b(c(resolveInfo2.loadLabel(this.f48719b).toString().trim())));
    }
}
