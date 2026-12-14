package net.easyconn.carman.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class CommonTitleView extends RelativeLayout {
    private ImageView leftClose;
    private Context mContext;
    private ImageView mIv_cancle;
    private LinearLayout mLl_back;
    private e mOnTitleClickListener;
    private RelativeLayout mRl_cancle;
    private TextView mTv_done;
    private TextView mTv_title;

    private class b extends f {
        private b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CommonTitleView.this.mOnTitleClickListener != null) {
                CommonTitleView.this.mOnTitleClickListener.l();
            }
        }
    }

    private class c extends f {
        private c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CommonTitleView.this.mOnTitleClickListener != null) {
                CommonTitleView.this.mOnTitleClickListener.H();
            }
        }
    }

    private class d extends f {
        private d() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CommonTitleView.this.mOnTitleClickListener != null) {
                CommonTitleView.this.mOnTitleClickListener.D();
            }
        }
    }

    public interface e {
        void D();

        void H();

        void l();
    }

    public CommonTitleView(Context context) {
        super(context);
        this.mContext = context;
        initView();
        setListener();
    }

    private void initView() {
        View viewInflate = View.inflate(getContext(), R.layout.view_common_title, this);
        this.mLl_back = (LinearLayout) viewInflate.findViewById(R.id.ll_back);
        this.mRl_cancle = (RelativeLayout) viewInflate.findViewById(R.id.ll_cancle);
        this.mTv_title = (TextView) viewInflate.findViewById(R.id.tv_title);
        this.mIv_cancle = (ImageView) viewInflate.findViewById(R.id.iv_cancle);
        this.leftClose = (ImageView) viewInflate.findViewById(R.id.close);
        this.mTv_done = (TextView) viewInflate.findViewById(R.id.tv_done);
    }

    private void setListener() {
        this.mLl_back.setOnClickListener(new b());
        this.mRl_cancle.setOnClickListener(new c());
        this.mTv_done.setOnClickListener(new d());
        this.leftClose.setOnClickListener(new c());
    }

    @Deprecated
    public void setBackVisible(boolean z6) {
    }

    @Deprecated
    public void setBackgroundColorId(int i7) {
    }

    public void setCancelInVisible() {
        this.mIv_cancle.setVisibility(4);
    }

    public void setCancelVisible() {
        this.mIv_cancle.setVisibility(0);
    }

    public void setCancleVisible(boolean z6) {
        this.mRl_cancle.setVisibility(z6 ? 0 : 8);
    }

    @Deprecated
    public void setIvBackBackground(int i7) {
    }

    public void setIvCancleBackground(int i7) {
        this.mIv_cancle.setBackgroundResource(i7);
    }

    public void setOnTitleClickListener(e eVar) {
        this.mOnTitleClickListener = eVar;
    }

    @Deprecated
    public void setTitleStyle(int i7, int i8, int i9) {
        this.mTv_title.setText(this.mContext.getResources().getText(i7));
    }

    public void setTitleText(String str) {
        this.mTv_title.setText(str);
    }

    public void setTvDoneInvisible() {
        this.mTv_done.setVisibility(4);
    }

    public void setTvDoneText(int i7) {
        this.mTv_done.setText(i7);
    }

    public void setTvDoneVisible() {
        this.mTv_done.setVisibility(0);
    }

    public void showLeftCancel(boolean z6) {
        this.leftClose.setVisibility(z6 ? 0 : 4);
    }

    public void setTitleStyle(int i7) {
        this.mTv_title.setText(this.mContext.getResources().getText(i7));
    }

    public void setTitleText(int i7) {
        this.mTv_title.setText(this.mContext.getResources().getText(i7));
    }

    public void setTvDoneText(String str) {
        this.mTv_done.setText(str);
    }

    public CommonTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
        setListener();
    }
}
