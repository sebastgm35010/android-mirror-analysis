package q3;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import net.easyconn.carman.utils.SPConstant;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f60003a = SPConstant.WECAHT_PACKAGENAME;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60004b = SPConstant.QQ_PACKAGENAME;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f60005c = Arrays.asList("com.android.mms", "com.android.mms.service");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f60006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f60007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f60008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f60009g;

    private boolean f(String str) {
        return TextUtils.equals(str, SPConstant.QQ_PACKAGENAME);
    }

    private boolean g(String str) {
        return this.f60005c.contains(str);
    }

    private boolean h(String str) {
        return TextUtils.equals(str, SPConstant.WECAHT_PACKAGENAME);
    }

    public String a() {
        return this.f60006d;
    }

    public byte b() {
        int i7;
        if (g(this.f60009g)) {
            i7 = 128;
        } else if (f(this.f60009g)) {
            i7 = 64;
        } else {
            i7 = h(this.f60009g) ? 32 : 0;
        }
        return (byte) i7;
    }

    public int c() {
        if (g(this.f60009g)) {
            return 1;
        }
        if (f(this.f60009g)) {
            return 4;
        }
        return h(this.f60009g) ? 2 : 0;
    }

    public String d() {
        return this.f60008f;
    }

    public String e() {
        return this.f60007e;
    }

    public void i(String str) {
        this.f60006d = str;
    }

    public void j(String str) {
        this.f60008f = str;
    }

    public void k(String str) {
        this.f60009g = str;
    }

    public void l(String str) {
        this.f60007e = str;
    }

    public String toString() {
        return "AppMessage{name=" + this.f60006d + ", title='" + this.f60007e + "', message='" + this.f60008f + "', packageName='" + this.f60009g + "'}";
    }
}
