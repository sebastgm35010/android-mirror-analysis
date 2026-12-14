package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f32693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f32694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f32697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private aa f32699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f32700h;

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final z a() {
        String str;
        aa aaVar;
        if (this.f32700h == 15 && (str = this.f32694b) != null && (aaVar = this.f32699g) != null) {
            return new i(str, this.f32693a, this.f32695c, this.f32696d, this.f32697e, this.f32698f, aaVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f32694b == null) {
            sb.append(" url");
        }
        if ((this.f32700h & 1) == 0) {
            sb.append(" urlDataBindingKey");
        }
        if ((this.f32700h & 2) == 0) {
            sb.append(" highlightColorRgb");
        }
        if ((this.f32700h & 4) == 0) {
            sb.append(" highlightColorDataBindingKey");
        }
        if ((this.f32700h & 8) == 0) {
            sb.append(" colorFilterArgb");
        }
        if (this.f32699g == null) {
            sb.append(" padding");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final void b(int i7) {
        this.f32698f = i7;
        this.f32700h = (byte) (this.f32700h | 8);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final void c(int i7) {
        this.f32697e = i7;
        this.f32700h = (byte) (this.f32700h | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final void d(int i7) {
        this.f32696d = i7;
        this.f32700h = (byte) (this.f32700h | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final void e(aa aaVar) {
        this.f32699g = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final void f(String str) {
        if (str == null) {
            throw new NullPointerException("Null url");
        }
        this.f32694b = str;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.y
    public final void g(int i7) {
        this.f32695c = i7;
        this.f32700h = (byte) (this.f32700h | 1);
    }
}
