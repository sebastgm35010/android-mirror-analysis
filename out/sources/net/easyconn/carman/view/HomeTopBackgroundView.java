package net.easyconn.carman.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.theme.dark.R;

/* JADX INFO: loaded from: classes8.dex */
public class HomeTopBackgroundView extends FrameLayout implements l5.b {
    private int height;
    private ImageView vPermission;
    private ImageView vTopBg;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
        }
    }

    public HomeTopBackgroundView(@NonNull Context context) {
        this(context, null);
    }

    @Override // l5.b
    public float getViewHeight() {
        return this.height;
    }

    @Override // l5.b
    public void onAlphaChange(float f7) {
        ImageView imageView = this.vTopBg;
        if (imageView == null || imageView.getAlpha() == f7) {
            return;
        }
        this.vTopBg.setAlpha(f7);
    }

    public void onResume() {
        ImageView imageView = this.vPermission;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(new a());
    }

    public HomeTopBackgroundView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public HomeTopBackgroundView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.bg_moto_home_top);
        float width = bitmapDecodeResource.getWidth();
        float height = bitmapDecodeResource.getHeight();
        int iC = net.easyconn.carman.common.l.c();
        int i8 = (int) ((iC * height) / width);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, iC, i8, true);
        ImageView imageView = new ImageView(context);
        this.vTopBg = imageView;
        imageView.setImageBitmap(bitmapCreateScaledBitmap);
        this.height = i8;
        addView(this.vTopBg, new FrameLayout.LayoutParams(-1, this.height));
    }
}
