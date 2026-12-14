package net.easyconn.carman.common.base.mirror;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class LayerWebViewTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final View f54456f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final View f54457g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final TextView f54458h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private c0 f54459i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private b0 f54460j0;

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerWebViewTitleView.this.f54459i0 == null) {
                h.f().v();
            } else {
                LayerWebViewTitleView.this.f54459i0.onBackClick();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerWebViewTitleView.this.f54460j0 != null) {
                LayerWebViewTitleView.this.f54460j0.onActionClick(LayerWebViewTitleView.this.f54457g0);
            }
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f54463b = new long[10];

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            long[] jArr = this.f54463b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f54463b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f54463b[6] <= 3000) {
                this.f54463b = new long[10];
            }
        }
    }

    public LayerWebViewTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void r() {
        TextView textView = this.f54458h0;
        if (textView != null) {
            textView.setGravity(17);
        }
    }

    public void setBackEnabled(boolean z6) {
        this.f54456f0.setEnabled(z6);
    }

    public void setCloseVisibility(boolean z6) {
        if (z6) {
            this.f54457g0.setVisibility(0);
        } else {
            this.f54457g0.setVisibility(8);
        }
    }

    public void setOnTitleBackClickListener(c0 c0Var) {
        this.f54459i0 = c0Var;
    }

    public void setOnTitleCloseClickListener(b0 b0Var) {
        this.f54460j0 = b0Var;
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setTitleOpenDebugLayer(boolean z6) {
        if (z6) {
            this.f54458h0.setOnClickListener(new c());
        }
    }

    public void setTitleSize(@Nullable int i7) {
        if (i7 != 0) {
            this.f54458h0.setTextSize(2, i7);
        }
    }

    public LayerWebViewTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_webview_title_view, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LayerWebViewTitleView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.LayerWebViewTitleView_titleName);
        typedArrayObtainStyledAttributes.recycle();
        View viewFindViewById = findViewById(R.id.v_back);
        this.f54456f0 = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.v_close);
        this.f54457g0 = viewFindViewById2;
        this.f54458h0 = (TextView) findViewById(R.id.tv_title);
        viewFindViewById.setOnClickListener(new a(0));
        viewFindViewById2.setOnClickListener(new b(0));
        if (text != null) {
            setTitle(text.toString());
        }
    }

    public void setTitle(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54458h0.setText(str);
    }
}
