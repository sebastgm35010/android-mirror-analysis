package net.easyconn.carman.common.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes7.dex */
public class TitleView extends FrameLayout {
    private d mActionListener;
    private f mBackClickListener;
    private f mCloseClickListener;
    private Context mContext;
    private f mHelpClickListener;
    private ImageView mIvBack;
    private ImageView mIvClose;
    private RelativeLayout mRlHelp;
    private TextView mTvHelp;
    private TextView mTvTitle;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            TitleView.access$000(TitleView.this);
        }
    }

    class b extends f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            TitleView.access$000(TitleView.this);
        }
    }

    class c extends f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            TitleView.access$000(TitleView.this);
        }
    }

    public static abstract class d {
    }

    public static class e {
    }

    public TitleView(Context context) {
        super(context);
        this.mBackClickListener = new a();
        this.mCloseClickListener = new b();
        this.mHelpClickListener = new c();
        init(context);
    }

    static /* synthetic */ d access$000(TitleView titleView) {
        titleView.getClass();
        return null;
    }

    private void init(Context context) {
        this.mContext = context;
        View.inflate(context, R.layout.title_view, this);
        initView();
        initListener();
    }

    private void initListener() {
        this.mIvBack.setOnClickListener(this.mBackClickListener);
        this.mRlHelp.setOnClickListener(this.mHelpClickListener);
        this.mIvClose.setOnClickListener(this.mCloseClickListener);
    }

    private void initView() {
        this.mIvBack = (ImageView) findViewById(R.id.iv_back);
        this.mTvTitle = (TextView) findViewById(R.id.tv_title);
        this.mRlHelp = (RelativeLayout) findViewById(R.id.rl_help);
        this.mTvHelp = (TextView) findViewById(R.id.tv_help);
        this.mIvClose = (ImageView) findViewById(R.id.iv_close);
    }

    public void changeTitleText(int i7) {
        this.mTvTitle.setText(i7);
    }

    public void initArguments(e eVar, d dVar) {
    }

    public boolean isTitleTextNull() {
        return TextUtils.isEmpty(this.mTvTitle.getText());
    }

    public void showClose(boolean z6) {
        this.mIvClose.setVisibility(z6 ? 0 : 4);
    }

    public void changeTitleText(String str) {
        this.mTvTitle.setText(str);
    }

    public TitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBackClickListener = new a();
        this.mCloseClickListener = new b();
        this.mHelpClickListener = new c();
        init(context);
    }

    public TitleView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mBackClickListener = new a();
        this.mCloseClickListener = new b();
        this.mHelpClickListener = new c();
        init(context);
    }
}
