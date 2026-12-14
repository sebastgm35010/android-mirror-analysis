package net.easyconn.carman.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes8.dex */
public class MirrorCommonEmptyView extends FrameLayout {
    public static final int EMPTY_DEFAULT = 0;
    public static final int EMPTY_NO_COMMON_CONTENT = 3;
    public static final int EMPTY_NO_NET = 1;
    public static final int EMPTY_NO_SEARCH_RESULT = 2;
    private static final String TAG = "MirrorCommonEmptyView";
    private int emptyType;
    private boolean ignoreErrorType;
    private ImageView ivShowImg;
    private b mListener;
    private TextView vNoData;
    private View vRoot;

    @Retention(RetentionPolicy.SOURCE)
    public @interface EmptyType {
    }

    class a extends net.easyconn.carman.common.view.f {
        a(int i7) {
            super(i7);
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            L.d(MirrorCommonEmptyView.TAG, "type = " + MirrorCommonEmptyView.this.emptyType);
            if (NetUtils.isOpenNetWork(MirrorCommonEmptyView.this.getContext())) {
                if (MirrorCommonEmptyView.this.emptyType == 1 || MirrorCommonEmptyView.this.ignoreErrorType) {
                    MirrorCommonEmptyView.access$200(MirrorCommonEmptyView.this);
                }
            }
        }
    }

    public interface b {
    }

    public MirrorCommonEmptyView(@NonNull Context context) {
        super(context);
        this.emptyType = 3;
        this.ignoreErrorType = false;
        init(context);
    }

    static /* synthetic */ b access$200(MirrorCommonEmptyView mirrorCommonEmptyView) {
        mirrorCommonEmptyView.getClass();
        return null;
    }

    private void init(Context context) {
        View.inflate(context, R.layout.layout_empty_view_standerd, this);
        initView();
    }

    private void initView() {
        View viewFindViewById = findViewById(R.id.empty_root);
        this.vRoot = viewFindViewById;
        this.vNoData = (TextView) viewFindViewById.findViewById(R.id.tv_no_data);
        this.ivShowImg = (ImageView) this.vRoot.findViewById(R.id.iv_show_img);
        this.vRoot.setOnClickListener(new a(2000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initContent$1(int i7, int i8) {
        this.emptyType = i7;
        this.vNoData.setVisibility(0);
        this.vNoData.setText(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setContent$0(int i7, int i8) {
        setVisibility(0);
        this.emptyType = i7;
        this.vNoData.setVisibility(0);
        this.vNoData.setText(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVisible$3(int i7) {
        setVisibility(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showContentWithoutImg$2(String str) {
        setVisibility(0);
        this.emptyType = 0;
        this.ivShowImg.setVisibility(8);
        this.vNoData.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchNoNetworkContent$4() {
        setVisibility(0);
        this.emptyType = 1;
        this.vNoData.setVisibility(0);
    }

    public void initContent(@StringRes final int i7, final int i8) {
        post(new Runnable() { // from class: net.easyconn.carman.view.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58282b.lambda$initContent$1(i8, i7);
            }
        });
    }

    public void setClickListener(b bVar) {
    }

    public void setContent(@StringRes final int i7, final int i8) {
        post(new Runnable() { // from class: net.easyconn.carman.view.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58272b.lambda$setContent$0(i8, i7);
            }
        });
    }

    public void setIgnoreErrorType(boolean z6) {
        this.ignoreErrorType = z6;
    }

    public void setVisible(final int i7) {
        post(new Runnable() { // from class: net.easyconn.carman.view.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58319b.lambda$setVisible$3(i7);
            }
        });
    }

    public void showContentWithoutImg(final String str) {
        post(new Runnable() { // from class: net.easyconn.carman.view.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58325b.lambda$showContentWithoutImg$2(str);
            }
        });
    }

    public void switchNoNetworkContent() {
        post(new Runnable() { // from class: net.easyconn.carman.view.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58268b.lambda$switchNoNetworkContent$4();
            }
        });
    }

    public MirrorCommonEmptyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.emptyType = 3;
        this.ignoreErrorType = false;
        init(context);
    }

    public MirrorCommonEmptyView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.emptyType = 3;
        this.ignoreErrorType = false;
        init(context);
    }
}
