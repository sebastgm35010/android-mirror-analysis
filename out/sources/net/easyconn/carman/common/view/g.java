package net.easyconn.carman.common.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class g extends net.easyconn.carman.common.base.d implements DialogInterface.OnShowListener {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    Context f55180f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    ImageView f55181g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    TextView f55182h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    String f55183i0;

    public g(Context context) {
        this(context, R.style.AppTheme_Dialog_NoTitleBar);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        setCanceledOnTouchOutside(false);
        super.onCreate(bundle);
        View viewInflate = View.inflate(this.f55180f0, R.layout.dialog_progress, null);
        setContentView(viewInflate);
        this.f55181g0 = (ImageView) viewInflate.findViewById(R.id.iv_loading);
        this.f55182h0 = (TextView) viewInflate.findViewById(R.id.tv_msg);
        setOnShowListener(this);
        this.f55182h0.setText(this.f55183i0);
        this.f55182h0.setVisibility(TextUtils.isEmpty(this.f55183i0) ? 8 : 0);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        ((AnimationDrawable) this.f55181g0.getBackground()).start();
    }

    @Override // net.easyconn.carman.common.base.d, android.app.Dialog
    public void show() {
        if (isShowing()) {
            return;
        }
        super.show();
    }

    public g(Context context, int i7) {
        super(context, i7);
        this.f55180f0 = context;
    }
}
