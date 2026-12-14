package net.easyconn.carman.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class DisclosurePagerView extends LinearLayout {
    private Context context;
    private final net.easyconn.carman.common.view.f listener;
    private l5.c permissionBtnClickListener;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_agree) {
                if (DisclosurePagerView.this.permissionBtnClickListener == null) {
                    L.w("DisclosurePagerView", "agreeAndNextClick permissionBtnClickListener is null");
                    return;
                } else {
                    DisclosurePagerView.this.permissionBtnClickListener.e();
                    L.d("DisclosurePagerView", "agreeAndNextClick");
                    return;
                }
            }
            if (id == R.id.btn_disagree) {
                if (DisclosurePagerView.this.permissionBtnClickListener == null) {
                    L.w("DisclosurePagerView", "disagreeClick permissionBtnClickListener is null");
                } else {
                    DisclosurePagerView.this.permissionBtnClickListener.a();
                    L.d("DisclosurePagerView", "disagreeClick");
                }
            }
        }
    }

    public DisclosurePagerView(Context context) {
        super(context);
        this.listener = new a();
        initView(context);
    }

    @SuppressLint({"StringFormatMatches"})
    private void initView(Context context) {
        this.context = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_disclosure_pager, (ViewGroup) this, true);
        viewInflate.findViewById(R.id.btn_agree).setOnClickListener(this.listener);
        viewInflate.findViewById(R.id.btn_disagree).setOnClickListener(this.listener);
        String string = context.getString(net.easyconn.carman.common.R.string.app_name);
        ((TextView) findViewById(R.id.tv_content_1_1)).setText(context.getString(net.easyconn.carman.common.R.string.apply_app_manager_list_content, string, string));
        ((TextView) findViewById(R.id.tv_content_2_1)).setText(context.getString(net.easyconn.carman.common.R.string.apply_call_log_title_content, string));
    }

    public DisclosurePagerView(Context context, l5.c cVar) {
        super(context);
        this.listener = new a();
        this.permissionBtnClickListener = cVar;
        initView(context);
    }

    public DisclosurePagerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.listener = new a();
    }

    public DisclosurePagerView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.listener = new a();
    }
}
