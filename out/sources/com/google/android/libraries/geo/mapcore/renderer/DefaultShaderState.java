package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Color;
import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
public final class DefaultShaderState extends ec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f4438a;

    @UsedByReflection
    public static class DefaultShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String[] f4439a = {"aPosition", "unused", "aColor"};

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return "precision mediump float;\nvarying vec4 color;\nvoid main() {\n  gl_FragColor = color;\n}\n";
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return "precision highp float;\nuniform mat4 uMVPMatrix;\nattribute vec4 aPosition;\nattribute vec4 aColor;\nvarying vec4 color;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  color = aColor;\n}\n";
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            this.f4950x = brVar.b(i7, "uMVPMatrix");
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return f4439a;
        }
    }

    public DefaultShaderState() {
        this(-1);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ec
    protected final void b(br brVar, ak akVar, w wVar, float[] fArr, float[] fArr2, float[] fArr3) {
        super.b(brVar, akVar, wVar, fArr, fArr2, fArr3);
        br.V(this.f4438a);
    }

    public DefaultShaderState(int i7) {
        super(DefaultShaderProgram.class);
        this.f4438a = new float[]{Color.red(i7) / 255.0f, Color.green(i7) / 255.0f, Color.blue(i7) / 255.0f, Color.alpha(i7) / 255.0f};
    }
}
