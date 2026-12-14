package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.ec.R;

/* JADX INFO: loaded from: classes8.dex */
public class HomeNavigationHintView extends FrameLayout {

    @NonNull
    private net.easyconn.carman.common.view.f mClickListener;
    private Context mContext;
    private int mCurStepIndex;
    private TextView mDistance;
    private ImageView mFrontAction;
    private int mHideStepIndex;
    private TextView mNextRoad;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            HomeNavigationHintView homeNavigationHintView = HomeNavigationHintView.this;
            homeNavigationHintView.mHideStepIndex = homeNavigationHintView.mCurStepIndex;
            HomeNavigationHintView.this.setVisibility(8);
        }
    }

    public HomeNavigationHintView(@NonNull Context context) {
        super(context);
        this.mCurStepIndex = -1;
        this.mHideStepIndex = -2;
        this.mClickListener = new a();
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        View.inflate(context, R.layout.view_home_navigation_hint, this);
        initView();
        initListener();
    }

    private void initListener() {
        setOnClickListener(this.mClickListener);
    }

    private void initView() {
        this.mFrontAction = (ImageView) findViewById(R.id.iv_front_action);
        this.mDistance = (TextView) findViewById(R.id.tv_distance);
        this.mNextRoad = (TextView) findViewById(R.id.tv_next_road);
    }

    public void hide() {
        setVisibility(8);
    }

    public void onNavigationStart() {
        this.mCurStepIndex = -1;
        this.mHideStepIndex = -2;
        setVisibility(8);
    }

    public void onNavigationStop() {
        this.mCurStepIndex = -1;
        this.mHideStepIndex = -2;
        setVisibility(8);
    }

    public void show() {
        if (this.mHideStepIndex == this.mCurStepIndex) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public HomeNavigationHintView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurStepIndex = -1;
        this.mHideStepIndex = -2;
        this.mClickListener = new a();
        init(context);
    }

    public HomeNavigationHintView(@NonNull Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mCurStepIndex = -1;
        this.mHideStepIndex = -2;
        this.mClickListener = new a();
        init(context);
    }
}
