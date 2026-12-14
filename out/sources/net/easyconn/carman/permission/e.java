package net.easyconn.carman.permission;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f56429b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String f56430f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private String f56431g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f56432h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String f56433i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private String f56434j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private String f56435k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f56436l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f56437m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f56438n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f56439o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f56440p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected String[] f56441q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private List f56442r0 = new ArrayList();

    public enum a {
        STATE_GRANT,
        STATE_GRANT_AND_REQUEST,
        STATE_DENY
    }

    public void A(String str) {
        this.f56435k0 = str;
    }

    public void B(int i7) {
        this.f56437m0 = i7;
    }

    public void C(int i7) {
        this.f56438n0 = i7;
    }

    public void D(int i7) {
        this.f56439o0 = i7;
    }

    public void E(int i7) {
        this.f56436l0 = i7;
    }

    public void F(String str) {
        this.f56429b = str;
    }

    public void G(String str) {
        this.f56432h0 = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && u() == ((e) obj).u();
    }

    public abstract a f();

    public String g() {
        return this.f56431g0;
    }

    public String h() {
        return this.f56430f0;
    }

    public int hashCode() {
        return (Objects.hash(this.f56429b, this.f56430f0, this.f56431g0, this.f56433i0, this.f56434j0, this.f56435k0, Integer.valueOf(this.f56436l0), Integer.valueOf(this.f56437m0), Integer.valueOf(this.f56438n0), Integer.valueOf(this.f56439o0), Integer.valueOf(this.f56440p0), this.f56442r0) * 31) + Arrays.hashCode(this.f56441q0);
    }

    public String i() {
        return this.f56433i0;
    }

    public String j() {
        return this.f56435k0;
    }

    public int k() {
        return this.f56438n0;
    }

    public int l() {
        return this.f56439o0;
    }

    public int m() {
        return this.f56436l0;
    }

    public List n() {
        return this.f56442r0;
    }

    public String o() {
        return this.f56429b;
    }

    public String[] p() {
        return this.f56441q0;
    }

    public String q() {
        return String.format(Locale.getDefault(), "%d-deniedForever", Integer.valueOf(u()));
    }

    public String r() {
        return this.f56432h0;
    }

    public abstract boolean s();

    public abstract boolean t();

    public String toString() {
        return "CheckingPermission{permissions = " + Arrays.toString(this.f56441q0) + ",type = " + u() + ",isEasyConnectingSettingPermission = " + t() + '}';
    }

    public abstract int u();

    public abstract void v(Context context, ActivityResultLauncher activityResultLauncher, ActivityResultLauncher activityResultLauncher2);

    public void w(String str) {
        this.f56431g0 = str;
    }

    public void x(String str) {
        this.f56430f0 = str;
    }

    public void y(String str) {
        this.f56433i0 = str;
    }

    public void z(String str) {
        this.f56434j0 = str;
    }
}
