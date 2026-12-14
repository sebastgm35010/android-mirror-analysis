package com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl;

import android.opengl.GLES20;
import com.google.android.libraries.geo.mapcore.renderer.br;
import com.google.android.libraries.geo.mapcore.renderer.eb;
import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
@UsedByReflection
public class ClientLineLiteShaderState$ClientInjectedStrokeLiteShader extends eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f3786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f3787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f3788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f3789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f3790e;

    public ClientLineLiteShaderState$ClientInjectedStrokeLiteShader() {
        d dVar = new d();
        this.f3789d = dVar;
        b bVar = dVar.f3879d;
        this.f3790e = new String[]{bVar.f3858a, "unused", "unused", "unused", bVar.f3859b, bVar.f3860c};
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    public final String a() {
        return this.f3789d.f3877b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    public final String b() {
        return this.f3789d.f3876a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    protected final void c(br brVar, int i7) {
        c cVar = this.f3789d.f3878c;
        this.f3786a = brVar.b(i7, cVar.f3873m);
        this.f3787b = brVar.b(i7, cVar.f3874n);
        this.f3788c = brVar.b(i7, cVar.f3870j);
        GLES20.glUniform1i(this.f3786a, 1);
        GLES20.glUniform1i(this.f3787b, 2);
        brVar.R(this.f3788c, 7, i.f3918a);
        brVar.b(i7, cVar.f3861a);
        brVar.b(i7, cVar.f3862b);
        this.f4950x = brVar.b(i7, cVar.f3863c);
        brVar.b(i7, cVar.f3864d);
        brVar.b(i7, cVar.f3865e);
        brVar.b(i7, cVar.f3866f);
        brVar.b(i7, cVar.f3867g);
        brVar.b(i7, cVar.f3869i);
        brVar.b(i7, cVar.f3868h);
        brVar.b(i7, cVar.f3875o);
        brVar.b(i7, cVar.f3871k);
        brVar.b(i7, cVar.f3872l);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.eb
    public final String[] d() {
        return this.f3790e;
    }
}
