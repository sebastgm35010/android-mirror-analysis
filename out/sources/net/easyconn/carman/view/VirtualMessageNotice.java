package net.easyconn.carman.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class VirtualMessageNotice extends RelativeLayout {
    private TextView vContent;
    private TextView vTitle;

    public VirtualMessageNotice(@NonNull Context context) {
        this(context, null);
    }

    public void setMessage(m5.g gVar) {
        TextView textView = this.vTitle;
        if (textView != null) {
            textView.setText(gVar.c());
        }
        if (this.vContent != null) {
            String strA = gVar.a();
            if (TextUtils.isEmpty(strA)) {
                this.vContent.setVisibility(8);
            } else {
                this.vContent.setText(strA);
                this.vContent.setVisibility(0);
            }
        }
    }

    public VirtualMessageNotice(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VirtualMessageNotice(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.layout_virtual_message_notice, this);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vContent = (TextView) findViewById(R.id.tv_content);
    }
}
