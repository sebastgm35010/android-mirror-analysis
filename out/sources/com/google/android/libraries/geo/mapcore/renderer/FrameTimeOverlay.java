package com.google.android.libraries.geo.mapcore.renderer;

import com.google.android.libraries.navigation.UsedByReflection;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class FrameTimeOverlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4440a;

    @UsedByReflection
    private static final class FrameTimeOverlayShaderProgram extends eb {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final bc f4441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f4442b;

        FrameTimeOverlayShaderProgram() {
            bc bcVar = new bc();
            this.f4441a = bcVar;
            ba baVar = bcVar.f4601d;
            this.f4442b = new String[]{baVar.f4589a, baVar.f4590b};
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String a() {
            return this.f4441a.f4599b;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String b() {
            return this.f4441a.f4598a;
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        protected final void c(br brVar, int i7) {
            brVar.b(i7, this.f4441a.f4600c.f4591a);
            brVar.b(i7, this.f4441a.f4600c.f4592b);
            brVar.b(i7, this.f4441a.f4600c.f4593c);
            brVar.b(i7, this.f4441a.f4600c.f4594d);
            brVar.b(i7, this.f4441a.f4600c.f4595e);
            brVar.b(i7, this.f4441a.f4600c.f4596f);
            brVar.b(i7, this.f4441a.f4600c.f4597g);
        }

        @Override // com.google.android.libraries.geo.mapcore.renderer.eb
        public final String[] d() {
            return this.f4442b;
        }
    }

    static {
        bd bdVar = bd.WAIT_FOR_NEXT_FRAME;
        f4440a = (int) TimeUnit.MILLISECONDS.toNanos(110L);
    }
}
