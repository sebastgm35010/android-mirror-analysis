package net.easyconn.carman.system.view;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.system.R;

/* JADX INFO: loaded from: classes8.dex */
public class DebugDeviceInfoItem extends ConstraintLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f57423b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f57424f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f57425g0;

    class a implements View.OnLongClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f57426b;

        a(Context context) {
            this.f57426b = context;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ((ClipboardManager) this.f57426b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("DEVICE_ID", DebugDeviceInfoItem.this.f57425g0.getText()));
            Toast.makeText(this.f57426b, "已复制imei", 1).show();
            return true;
        }
    }

    public DebugDeviceInfoItem(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DebugDeviceInfoItem(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.debug_device_info_item, this);
        this.f57423b = findViewById(R.id.v_card);
        this.f57424f0 = (TextView) findViewById(R.id.tv_title);
        TextView textView = (TextView) findViewById(R.id.tv_description);
        this.f57425g0 = textView;
        textView.setText(f2.a.g(context));
        this.f57423b.setOnLongClickListener(new a(context));
    }
}
