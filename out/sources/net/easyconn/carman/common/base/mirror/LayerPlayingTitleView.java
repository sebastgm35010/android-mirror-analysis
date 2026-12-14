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
public class LayerPlayingTitleView extends LayerTitleView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final View f54437f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final ImageView f54438g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final TextView f54439h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private c0 f54440i0;

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (LayerPlayingTitleView.this.f54440i0 == null) {
                h.f().v();
            } else {
                LayerPlayingTitleView.this.f54440i0.onBackClick();
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long[] f54442b = new long[10];

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            long[] jArr = this.f54442b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f54442b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (SystemClock.uptimeMillis() - this.f54442b[6] <= 3000) {
                this.f54442b = new long[10];
            }
        }
    }

    public LayerPlayingTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOnTitleBackClickListener(c0 c0Var) {
        this.f54440i0 = c0Var;
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setTitleOpenDebugLayer(boolean z6) {
        if (z6) {
            this.f54439h0.setOnClickListener(new b());
        }
    }

    public void setTitleSize(@Nullable int i7) {
        if (i7 != 0) {
            this.f54439h0.setTextSize(2, i7);
        }
    }

    public LayerPlayingTitleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layer_playing_title_view, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LayerPlayingTitleView);
        CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.LayerPlayingTitleView_titleName);
        typedArrayObtainStyledAttributes.recycle();
        View viewFindViewById = findViewById(R.id.v_back);
        this.f54437f0 = viewFindViewById;
        this.f54438g0 = (ImageView) findViewById(R.id.iv_back);
        this.f54439h0 = (TextView) findViewById(R.id.tv_title);
        viewFindViewById.setOnClickListener(new a(0));
        if (text != null) {
            setTitle(text.toString());
        }
    }

    public void setTitle(@Nullable String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f54439h0.setText(str);
    }
}
