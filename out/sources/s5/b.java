package s5;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f60169a;

        a(float f7) {
            this.f60169a = f7;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001e  */
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            float f7;
            if (view != null) {
                float f8 = this.f60169a;
                int width = view.getWidth();
                int height = view.getHeight();
                if (width <= 0 || height <= 0) {
                    f7 = f8;
                } else {
                    float fMin = Math.min(width, height) / 2.0f;
                    if (f8 > fMin) {
                        f7 = fMin;
                    } else {
                        f7 = f8;
                    }
                }
                if (outline != null) {
                    outline.setRoundRect(0, 0, width, height, f7);
                }
            }
        }
    }

    public static void a(View view, float f7) {
        if (f7 <= 0.0f) {
            return;
        }
        view.setOutlineProvider(new a(f7));
        view.setClipToOutline(true);
    }
}
