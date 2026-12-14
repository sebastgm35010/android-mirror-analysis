package com.google.android.libraries.geo.mapcore.renderer;

import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
@UsedByReflection
public class TextureShaderState$TextureShaderProgram extends eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final et f4480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f4481e;

    public TextureShaderState$TextureShaderProgram() {
        et etVar = new et();
        this.f4480d = etVar;
        er erVar = etVar.f5030d;
        this.f4481e = new String[]{erVar.f5020a, "unused", erVar.f5021b, erVar.f5022c};
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    public final String a() {
        return this.f4480d.f5028b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    public final String b() {
        return this.f4480d.f5027a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    protected final void c(br brVar, int i7) {
        es esVar = this.f4480d.f5029c;
        this.f4950x = brVar.b(i7, esVar.f5023a);
        this.f4477a = brVar.b(i7, esVar.f5024b);
        this.f4478b = brVar.b(i7, esVar.f5025c);
        this.f4479c = brVar.b(i7, esVar.f5026d);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    public final String[] d() {
        return this.f4481e;
    }
}
