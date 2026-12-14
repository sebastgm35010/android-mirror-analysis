package net.easyconn.carman.common.base.mirror;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;

/* JADX INFO: loaded from: classes7.dex */
public class LayerLargeTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ImageView f54418f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TextView f54419g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ImageView f54420h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private b0 f54421i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b0 f54422j0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerLargeTitleView.this.f54421i0 != null) {
                LayerLargeTitleView.this.f54421i0.onActionClick(LayerLargeTitleView.this.f54418f0);
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerLargeTitleView.this.f54422j0 != null) {
                LayerLargeTitleView.this.f54422j0.onActionClick(LayerLargeTitleView.this.f54420h0);
            }
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f54425b = new long[10];

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            long[] jArr = this.f54425b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f54425b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f54425b[6] <= 3000) {
                this.f54425b = new long[10];
                Activity activityO = net.easyconn.carman.b.n().o();
                if (activityO instanceof BaseActivity) {
                    ((BaseActivity) activityO).O();
                }
            }
        }
    }

    public LayerLargeTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void s(ImageView imageView, int i7) {
        imageView.setVisibility(i7);
    }

    public void setActionVisibility(int i7) {
        s(this.f54420h0, i7);
    }

    public void setOnTitleActionClickListener(b0 b0Var) {
        this.f54422j0 = b0Var;
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setTitleOpenDebugLayer(boolean z6) {
        if (z6) {
            this.f54419g0.setOnClickListener(new c());
        }
    }

    public void setTitleSize(@Nullable int i7) {
        if (i7 != 0) {
            this.f54419g0.setTextSize(2, i7);
        }
    }

    public void setvBackClickListener(@Nullable b0 b0Var) {
        this.f54421i0 = b0Var;
    }

    public void t(boolean z6) {
        this.f54420h0.setVisibility(z6 ? 0 : 4);
    }

    public LayerLargeTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_large_title_view, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LayerLargeTitleView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.LayerLargeTitleView_titleName);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LayerLargeTitleView_actionSrc, 0);
        int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.LayerLargeTitleView_actionVisibility, 0);
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = (ImageView) findViewById(R.id.iv_back);
        this.f54418f0 = imageView;
        this.f54419g0 = (TextView) findViewById(R.id.tv_title);
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_action);
        this.f54420h0 = imageView2;
        if (text != null) {
            setTitle(text.toString());
        }
        imageView2.setImageResource(resourceId);
        setActionVisibility(i8);
        if (imageView != null) {
            imageView.setOnClickListener(new a());
        }
        imageView2.setOnClickListener(new b(0));
    }

    public void setTitle(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54419g0.setText(str);
    }
}
