package net.easyconn.carman.common.base.mirror;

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

/* JADX INFO: loaded from: classes7.dex */
public class LayerStandardTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final View f54444f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ImageView f54445g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final TextView f54446h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final TextView f54447i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final ImageView f54448j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private c0 f54449k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private b0 f54450l0;

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerStandardTitleView.this.f54449k0 == null) {
                h.f().v();
            } else {
                LayerStandardTitleView.this.f54449k0.onBackClick();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerStandardTitleView.this.f54450l0 != null) {
                LayerStandardTitleView.this.f54450l0.onActionClick(LayerStandardTitleView.this.f54448j0);
            }
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f54453b = new long[10];

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            long[] jArr = this.f54453b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f54453b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f54453b[6] <= 3000) {
                this.f54453b = new long[10];
            }
        }
    }

    public LayerStandardTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void r(ImageView imageView, int i7) {
        imageView.setVisibility(i7);
    }

    public void s(boolean z6) {
        this.f54448j0.setVisibility(z6 ? 0 : 4);
    }

    public void setActionVisibility(int i7) {
        r(this.f54448j0, i7);
    }

    public void setBackEnabled(boolean z6) {
        this.f54444f0.setEnabled(z6);
    }

    public void setOnTitleActionClickListener(b0 b0Var) {
        this.f54450l0 = b0Var;
    }

    public void setOnTitleBackClickListener(c0 c0Var) {
        this.f54449k0 = c0Var;
    }

    public void setRightText(String str) {
        this.f54447i0.setText(str);
        this.f54447i0.setVisibility(0);
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setTitleGravity(int i7) {
        this.f54446h0.setGravity(i7);
    }

    public void setTitleOpenDebugLayer(boolean z6) {
        if (z6) {
            this.f54446h0.setOnClickListener(new c());
        }
    }

    public void setTitleSize(@Nullable int i7) {
        if (i7 != 0) {
            this.f54446h0.setTextSize(2, i7);
        }
    }

    public void setTitleTextVisible(boolean z6) {
        this.f54446h0.setVisibility(z6 ? 0 : 8);
        this.f54447i0.setVisibility(z6 ? 0 : 8);
    }

    public LayerStandardTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_standard_title_view, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LayerStandardTitleView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.LayerStandardTitleView_titleName);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LayerLargeTitleView_actionSrc, 0);
        int i8 = typedArrayObtainStyledAttributes.getInt(R.styleable.LayerLargeTitleView_actionVisibility, 8);
        typedArrayObtainStyledAttributes.recycle();
        View viewFindViewById = findViewById(R.id.v_back);
        this.f54444f0 = viewFindViewById;
        this.f54445g0 = (ImageView) findViewById(R.id.iv_back);
        this.f54446h0 = (TextView) findViewById(R.id.tv_title);
        this.f54447i0 = (TextView) findViewById(R.id.tv_right_text);
        ImageView imageView = (ImageView) findViewById(R.id.iv_action);
        this.f54448j0 = imageView;
        viewFindViewById.setOnClickListener(new a(0));
        if (text != null) {
            setTitle(text.toString());
        }
        imageView.setImageResource(resourceId);
        setActionVisibility(i8);
        imageView.setOnClickListener(new b(0));
    }

    public void setTitle(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54446h0.setText(str);
    }
}
