package net.easyconn.carman.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Registry;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes8.dex */
public class GlideRoundImageViewTarget extends ViewTarget<ImageView, Bitmap> implements Transition.ViewAdapter {

    @NonNull
    private static final Paint CIRCLE_PAINT = new Paint(1);
    private static final String TAG = "GlideRoundImageViewTarget";
    private RoundSizeReadyCallback callback;
    private int mDefaultImg;
    private int mRadius;

    public GlideRoundImageViewTarget(@NonNull ImageView imageView) {
        super(imageView);
        this.mRadius = 0;
    }

    private void setDefault() {
        RoundSizeReadyCallback roundSizeReadyCallback = new RoundSizeReadyCallback(BitmapFactory.decodeResource(((ImageView) this.view).getResources(), this.mDefaultImg));
        this.callback = roundSizeReadyCallback;
        getSize(roundSizeReadyCallback);
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    public Drawable getCurrentDrawable() {
        return ((ImageView) this.view).getDrawable();
    }

    public boolean isUrlLegal(String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        setDefault();
        return false;
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void onLoadCleared(@Nullable Drawable drawable) {
        super.onLoadCleared(drawable);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void onLoadFailed(@Nullable Drawable drawable) {
        super.onLoadFailed(drawable);
        ((ImageView) this.view).setImageResource(this.mDefaultImg);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void onLoadStarted(@Nullable Drawable drawable) {
        super.onLoadStarted(drawable);
        int i7 = this.mDefaultImg;
        if (i7 != -1) {
            ((ImageView) this.view).setImageResource(i7);
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    public void setDrawable(Drawable drawable) {
        ((ImageView) this.view).setImageDrawable(drawable);
    }

    protected void setResource(Bitmap bitmap) {
        ((ImageView) this.view).setImageBitmap(bitmap);
    }

    private class RoundSizeReadyCallback implements SizeReadyCallback {
        private Transition<? super Bitmap> glideAnimation;
        private Bitmap resource;

        public RoundSizeReadyCallback(Bitmap bitmap) {
            this.resource = bitmap;
        }

        @Override // com.bumptech.glide.request.target.SizeReadyCallback
        public void onSizeReady(int i7, int i8) {
            L.p(GlideRoundImageViewTarget.TAG, "onSizeReady()->>width:" + i7 + " height:" + i8);
            if (this.resource == null) {
                ((ImageView) ((ViewTarget) GlideRoundImageViewTarget.this).view).setImageResource(GlideRoundImageViewTarget.this.mDefaultImg);
                return;
            }
            if (GlideRoundImageViewTarget.this.mRadius > 0) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.resource, i7, i8, false);
                Paint paint = GlideRoundImageViewTarget.CIRCLE_PAINT;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
                this.resource = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                new Canvas(this.resource).drawRoundRect(new RectF(0.0f, 0.0f, i7, i8), GlideRoundImageViewTarget.this.mRadius, GlideRoundImageViewTarget.this.mRadius, GlideRoundImageViewTarget.CIRCLE_PAINT);
                bitmapCreateScaledBitmap.recycle();
                L.e(Registry.BUCKET_BITMAP, "GlideRoundImageViewTarget recycle onSizeReady scaledBitmap " + bitmapCreateScaledBitmap);
            }
            GlideRoundImageViewTarget.this.setResource(this.resource);
            Transition<? super Bitmap> transition = this.glideAnimation;
            if (transition != null) {
                transition.transition(this.resource, GlideRoundImageViewTarget.this);
            }
        }

        public RoundSizeReadyCallback(Bitmap bitmap, Transition<? super Bitmap> transition) {
            this.resource = bitmap;
            this.glideAnimation = transition;
        }
    }

    public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
        RoundSizeReadyCallback roundSizeReadyCallback = new RoundSizeReadyCallback(bitmap, transition);
        this.callback = roundSizeReadyCallback;
        getSize(roundSizeReadyCallback);
    }

    public GlideRoundImageViewTarget(@NonNull ImageView imageView, int i7, int i8) {
        super(imageView);
        this.mRadius = i7;
        this.mDefaultImg = i8;
    }
}
