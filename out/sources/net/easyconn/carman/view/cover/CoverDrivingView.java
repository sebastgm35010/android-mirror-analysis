package net.easyconn.carman.view.cover;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.SPUtils;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class CoverDrivingView extends FrameLayout {
    private static final String TAG = "CoverDrivingView";

    public CoverDrivingView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$0(View view) {
        L.d(TAG, "onFinishInflate : 点击了取消遮罩");
        SPUtils.getInstance().put("sp_cancel_driving_shade", true);
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$1(View view) {
        L.d(TAG, "onFinishInflate : 点击了返回");
        if (z1.A().b()) {
            z1.A().a(false);
            net.easyconn.carman.common.base.mirror.h.f().q();
        } else {
            net.easyconn.carman.common.base.mirror.h.f().p();
        }
        setVisibility(8);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        findViewById(R.id.bt_shade_cancel).setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.cover.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f58234b.lambda$onFinishInflate$0(view);
            }
        });
        findViewById(R.id.bt_shade_back).setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.cover.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f58236b.lambda$onFinishInflate$1(view);
            }
        });
    }

    public void setCancelView(int i7) {
        findViewById(R.id.bt_shade_cancel).setVisibility(i7);
    }

    public CoverDrivingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        addView(LayoutInflater.from(getContext()).inflate(R.layout.dialog_drive_shade, (ViewGroup) null), new FrameLayout.LayoutParams(-1, -1));
    }
}
