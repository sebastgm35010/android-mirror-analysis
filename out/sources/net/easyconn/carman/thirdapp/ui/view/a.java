package net.easyconn.carman.thirdapp.ui.view;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public class a extends View.DragShadowBuilder {
    public a(View view) {
        super(view);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        canvas.scale(0.8f, 0.8f);
        super.onDrawShadow(canvas);
    }
}
