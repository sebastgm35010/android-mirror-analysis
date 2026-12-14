package net.easyconn.custom.home.palace_grid;

import android.graphics.drawable.Drawable;
import java.util.Objects;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f58537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f58539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f58540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f58541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f58542g;

    public g(String str, String str2, Class cls) {
        this(str, str2, 0, cls);
    }

    public Object a() {
        return this.f58541f;
    }

    public boolean b() {
        return this.f58542g;
    }

    public void c(Object obj) {
        this.f58541f = obj;
    }

    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.f58536a);
            jSONObject.put(H5PersonalNormalWebCover.KEY_TITLE, this.f58537b);
            jSONObject.put("iconResId", this.f58538c);
            jSONObject.put("itemClass", this.f58540e.getName());
            Object obj = this.f58541f;
            if (obj != null) {
                jSONObject.put("obj", obj);
            }
        } catch (JSONException e7) {
            e7.printStackTrace();
        }
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f58536a, ((g) obj).f58536a);
    }

    public int hashCode() {
        return Objects.hash(this.f58536a);
    }

    public String toString() {
        return d().toString();
    }

    public g(String str, String str2, int i7, Class cls) {
        this.f58542g = false;
        this.f58536a = str;
        this.f58537b = str2;
        this.f58538c = i7;
        this.f58540e = cls;
    }
}
