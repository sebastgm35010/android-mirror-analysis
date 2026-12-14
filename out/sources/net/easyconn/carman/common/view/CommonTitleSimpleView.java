package net.easyconn.carman.common.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class CommonTitleSimpleView extends RelativeLayout {
    public static final int SLOT_END = 2;
    public static final int SLOT_START = 1;
    private ImageView ivBack;
    private RelativeLayout layout;
    private c listener;
    private LinearLayout llBar;
    private LinearLayout llSlotEnd;
    private LinearLayout llSlotStart;
    private TextView tvTitle;

    private class b extends f {
        private b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            CommonTitleSimpleView.access$100(CommonTitleSimpleView.this);
            Activity activityO = net.easyconn.carman.b.n().o();
            if (activityO != null) {
                activityO.onBackPressed();
            }
        }
    }

    public interface c {
    }

    public CommonTitleSimpleView(Context context) {
        this(context, null);
    }

    static /* synthetic */ c access$100(CommonTitleSimpleView commonTitleSimpleView) {
        commonTitleSimpleView.getClass();
        return null;
    }

    private void init(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, R.layout.view_common_title_simple, this);
        this.layout = (RelativeLayout) viewInflate.findViewById(R.id.rl_title);
        this.llBar = (LinearLayout) viewInflate.findViewById(R.id.ll_bar);
        this.ivBack = (ImageView) viewInflate.findViewById(R.id.iv_back);
        this.tvTitle = (TextView) viewInflate.findViewById(R.id.tv_title);
        this.llSlotStart = (LinearLayout) viewInflate.findViewById(R.id.ll_slot_start);
        this.llSlotEnd = (LinearLayout) viewInflate.findViewById(R.id.ll_slot_end);
        this.tvTitle.setText(context.obtainStyledAttributes(attributeSet, R.styleable.CommonTitleSimpleView).getString(R.styleable.CommonTitleSimpleView_titleText));
        listen();
    }

    private void listen() {
        this.ivBack.setOnClickListener(new b());
    }

    public void FillSlot(View view, int i7) {
        if (view == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        if (i7 == 1) {
            this.llSlotStart.addView(view);
            this.llSlotStart.setVisibility(0);
        } else if (i7 == 2) {
            this.llSlotEnd.addView(view);
            this.llSlotEnd.setVisibility(0);
        }
        view.setVisibility(0);
    }

    public void FillSlotEnd(View view) {
        FillSlot(view, 2);
    }

    public void FillSlotStart(View view) {
        FillSlot(view, 1);
    }

    public void setBack(int i7) {
        this.ivBack.setVisibility(i7);
    }

    public void setOnTitleClickListener(c cVar) {
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }

    public CommonTitleSimpleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public void setTitle(int i7) {
        setTitle(getContext().getString(i7));
    }
}
