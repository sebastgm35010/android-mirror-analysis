package net.easyconn.carman.permission;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.common.base.b2;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.AppInfoUtil;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PermissionRequestManager;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
public class CheckPermissionView extends ConstraintLayout implements ViewSwitcher.ViewFactory, o {
    private static final String TAG = "CheckPermissionView";
    private e checkingPermission;
    private ConstraintLayout cslContainer;
    private int currentIndicatorIndex;
    private final b handler;
    private ImageView imageSwicher;
    private List<Object> imageTextPairs;
    private boolean isFistCreate;
    private ImageView ivExplain;
    private p mAdapter;
    private Context mContext;
    private TextView mImageDesc;
    private TextView mImageSubDesc;
    private LinearLayout mIndicatorLinearLayout;
    private DisplayMetrics mMetrics;
    private RecyclerView mRecyclerView;
    private ConstraintLayout mRoot;
    private TextView mTitle;
    private final ArrayList<e> permissions;
    private TextView tvExplain;
    private View vLeftBg;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            CheckPermissionView.this.setVisibility(0);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            L.d(CheckPermissionView.TAG, "width = " + CheckPermissionView.this.getWidth() + ", height = " + CheckPermissionView.this.getHeight() + ", 600dp = " + DimenUtil.dp2Pixel(CheckPermissionView.this.getContext(), 600.0f) + ", isFistCreate = " + CheckPermissionView.this.isFistCreate);
            if (!CheckPermissionView.this.isFistCreate) {
                L.d(CheckPermissionView.TAG, "skip when not first create layer = " + CheckPermissionView.this);
                return;
            }
            CheckPermissionView.this.mRoot.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            CheckPermissionView.this.setDisplay();
            CheckPermissionView.this.setCurrentDisplayImg(0);
            CheckPermissionView.this.post(new Runnable() { // from class: net.easyconn.carman.permission.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56426b.b();
                }
            });
            CheckPermissionView.this.isFistCreate = false;
        }
    }

    static class b extends WeakReferenceHandler {
        public b(CheckPermissionView checkPermissionView) {
            super(checkPermissionView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            CheckPermissionView checkPermissionView = (CheckPermissionView) this.mWeakReferenceInstance.get();
            if (checkPermissionView != null && message.what == 1) {
                removeCallbacksAndMessages(null);
                List list = checkPermissionView.imageTextPairs;
                if (list != null) {
                    if (checkPermissionView.currentIndicatorIndex < checkPermissionView.imageTextPairs.size() - 1) {
                        CheckPermissionView.access$408(checkPermissionView);
                    } else {
                        checkPermissionView.currentIndicatorIndex = 0;
                    }
                    int i7 = checkPermissionView.currentIndicatorIndex;
                    com.google.android.libraries.navigation.internal.zi.q.a(list.get(checkPermissionView.currentIndicatorIndex));
                    L.d(CheckPermissionView.TAG, "currentIndicatorIndex: " + i7);
                    ImageView unused = checkPermissionView.imageSwicher;
                    throw null;
                }
            }
        }
    }

    public CheckPermissionView(Context context) {
        this(context, null);
    }

    static /* synthetic */ int access$408(CheckPermissionView checkPermissionView) {
        int i7 = checkPermissionView.currentIndicatorIndex;
        checkPermissionView.currentIndicatorIndex = i7 + 1;
        return i7;
    }

    private void initDisplay() {
        setVisibility(4);
        this.mRoot.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplay() {
        b0 b0VarM = h0.k(getContext()).m();
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams((ConstraintLayout.LayoutParams) this.mRoot.getLayoutParams());
        int i7 = 0;
        layoutParams.leftToLeft = 0;
        layoutParams.topToTop = 0;
        layoutParams.rightToRight = 0;
        layoutParams.bottomToBottom = 0;
        if (OrientationManager.get().isLand(getContext())) {
            if ((getWidth() - DimenUtil.dp2Pixel(getContext(), 60.0f)) * 0.85f > DimenUtil.dp2Pixel(getContext(), 600.0f)) {
                L.d(TAG, "change width layout");
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) DimenUtil.dp2Pixel(getContext(), 600.0f);
            }
            if (getHeight() * 0.85f > DimenUtil.dp2Pixel(getContext(), 360.0f)) {
                L.d(TAG, "change height layout");
                ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) DimenUtil.dp2Pixel(getContext(), 360.0f);
            }
        } else {
            if (getWidth() > DimenUtil.dp2Pixel(getContext(), 520.0f) + DimenUtil.dp2Pixel(getContext(), 80.0f)) {
                L.d(TAG, "change width layout");
                ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) DimenUtil.dp2Pixel(getContext(), 520.0f);
            }
            if (getHeight() * 0.85f > DimenUtil.dp2Pixel(getContext(), 400.0f)) {
                L.d(TAG, "change height layout");
                ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) DimenUtil.dp2Pixel(getContext(), 400.0f);
            }
        }
        this.mRoot.setLayoutParams(layoutParams);
        boolean z6 = (b0VarM.c0() || !OrientationManager.get().isLand(getContext()) || b0VarM.d0()) ? false : !b0VarM.e0();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.cslContainer.getLayoutParams();
        if (z1.A().b() && z1.A().e() == b2.START) {
            i7 = s.f56454o0;
        }
        if (!z6) {
            layoutParams2.setMarginStart(i7);
        } else if (s.f56453n0) {
            layoutParams2.setMarginStart(DimenUtil.getDimensionPixelSize(getContext(), net.easyconn.carman.theme.dark.R.dimen.L_d) + i7);
        } else if (!z1.A().b()) {
            layoutParams2.setMarginEnd(DimenUtil.getDimensionPixelSize(getContext(), net.easyconn.carman.theme.dark.R.dimen.L_d) + i7);
        }
        L.d(TAG, "params = " + layoutParams2 + ", showSideBar = " + z6);
        this.cslContainer.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIndicatorAndDesc() {
        updateFrontDisplayTips();
        int childCount = this.mIndicatorLinearLayout.getChildCount();
        if (childCount > 1) {
            for (int i7 = 0; i7 < childCount; i7++) {
                if (i7 == this.currentIndicatorIndex) {
                    ImageView imageView = (ImageView) this.mIndicatorLinearLayout.getChildAt(i7).findViewById(net.easyconn.carman.ec.R.id.img_dot);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                    layoutParams.width = (int) TypedValue.applyDimension(1, 10.0f, this.mMetrics);
                    layoutParams.height = (int) TypedValue.applyDimension(1, 6.0f, this.mMetrics);
                    imageView.setBackgroundResource(net.easyconn.carman.ec.R.drawable.theme_dot_check);
                    imageView.setLayoutParams(layoutParams);
                } else {
                    ImageView imageView2 = (ImageView) this.mIndicatorLinearLayout.getChildAt(i7).findViewById(net.easyconn.carman.ec.R.id.img_dot);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) imageView2.getLayoutParams();
                    layoutParams2.width = (int) TypedValue.applyDimension(1, 6.0f, this.mMetrics);
                    layoutParams2.height = (int) TypedValue.applyDimension(1, 6.0f, this.mMetrics);
                    imageView2.setBackgroundResource(net.easyconn.carman.ec.R.drawable.theme_dot_normal);
                    imageView2.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public void initView() {
        Context context = getContext();
        this.mContext = context;
        this.mMetrics = context.getResources().getDisplayMetrics();
        View viewInflate = LayoutInflater.from(this.mContext).inflate(OrientationManager.get().isLand(getContext()) ? net.easyconn.carman.ec.R.layout.mirror_checking_permission_land : net.easyconn.carman.ec.R.layout.mirror_checking_permission_port, this);
        this.cslContainer = (ConstraintLayout) viewInflate.findViewById(net.easyconn.carman.ec.R.id.csl_container);
        this.ivExplain = (ImageView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.iv_explain);
        this.mTitle = (TextView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.tv_main);
        this.mRoot = (ConstraintLayout) viewInflate.findViewById(net.easyconn.carman.ec.R.id.cl_root);
        this.mImageDesc = (TextView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.tv_description);
        this.mImageSubDesc = (TextView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.tv_sub_description);
        this.vLeftBg = viewInflate.findViewById(net.easyconn.carman.ec.R.id.v_left_bg);
        this.tvExplain = (TextView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.tv_explain);
        this.mRecyclerView = (RecyclerView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.rcv_permission);
        OutlineProvider.clipRoundRect((View) this.mRoot, net.easyconn.carman.theme.dark.R.dimen.r_2);
        this.mIndicatorLinearLayout = (LinearLayout) viewInflate.findViewById(net.easyconn.carman.ec.R.id.indicator_viewGroup);
        this.imageSwicher = (ImageView) viewInflate.findViewById(net.easyconn.carman.ec.R.id.image_switcher);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        ImageView imageView = new ImageView(this.mContext);
        imageView.setBackgroundColor(0);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return imageView;
    }

    @Override // net.easyconn.carman.permission.o
    public void onSwitchPosition() {
        setDisplay();
    }

    public void onThemeChanged() {
        this.mTitle.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.ivExplain.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_purview_ic_explain);
        this.mImageDesc.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.mImageSubDesc.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1));
        this.mRoot.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_popup_bg));
        this.vLeftBg.setBackgroundColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_permission_left));
        this.tvExplain.setTextColor(getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t8));
        p pVar = this.mAdapter;
        if (pVar != null) {
            pVar.notifyDataSetChanged();
        }
    }

    public void onViewDestroy() {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mAdapter = null;
        this.permissions.clear();
    }

    @Override // net.easyconn.carman.permission.o
    public void setAgainRequest(boolean z6) {
    }

    @Override // net.easyconn.carman.permission.o
    public void setCurrentDisplayImg(int i7) {
        p pVar = this.mAdapter;
        if (pVar != null) {
            pVar.c(i7);
            this.mAdapter.notifyDataSetChanged();
        }
        L.d(TAG, "setCurrentDisplayImg " + i7);
        this.handler.removeMessages(1);
        if (this.permissions.size() == 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.mRecyclerView.getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i7, 0);
        } else {
            this.mRecyclerView.smoothScrollToPosition(i7);
        }
        e eVar = this.permissions.get(i7);
        this.checkingPermission = eVar;
        this.imageTextPairs = eVar.n();
        this.currentIndicatorIndex = 0;
        if (!net.easyconn.carman.b.n().q()) {
            this.imageSwicher.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_setting);
        } else if (this.checkingPermission.t()) {
            this.imageSwicher.setImageResource(this.checkingPermission.l());
        } else if (!this.checkingPermission.s() && SpUtil.getBoolean(this.mContext, this.checkingPermission.q(), false)) {
            this.imageSwicher.setImageResource(this.checkingPermission.l());
        } else {
            this.imageSwicher.setImageResource(this.checkingPermission.k());
        }
        List<Object> list = this.imageTextPairs;
        if (list != null) {
            if (list.size() > 0) {
                com.google.android.libraries.navigation.internal.zi.q.a(this.imageTextPairs.get(0));
                throw null;
            }
            updateIndicatorAndDesc();
            if (this.imageTextPairs.size() > 1) {
                this.handler.sendEmptyMessageDelayed(1, 4500L);
            }
        }
        this.mIndicatorLinearLayout.removeAllViews();
    }

    @Override // net.easyconn.carman.permission.o
    public void setResources(ArrayList<e> arrayList) {
        if (this.permissions.size() != 0) {
            this.permissions.clear();
        }
        this.permissions.addAll(arrayList);
        L.d(TAG, " permissions size: " + this.permissions.size());
        p pVar = new p(this.permissions);
        this.mAdapter = pVar;
        this.mRecyclerView.setAdapter(pVar);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    @Override // net.easyconn.carman.permission.o
    public void updateFrontDisplayTips() {
        boolean zQ = net.easyconn.carman.b.n().q();
        boolean z6 = SpUtil.getBoolean(this.mContext, this.checkingPermission.q(), false);
        if (zQ || PermissionRequestManager.getManager().isRequestedState()) {
            e eVar = this.checkingPermission;
            if (eVar == null) {
                L.e(TAG, "updateFrontDisplayTips3 checkingPermission null");
            } else if (eVar.t() || z6) {
                this.mImageDesc.setText(this.checkingPermission.i());
            } else {
                this.mImageDesc.setText(this.checkingPermission.g());
            }
        } else {
            this.mImageDesc.setText(String.format(Locale.getDefault(), this.mContext.getString(net.easyconn.carman.common.R.string.please_open_app_and_go_setting), (String) AppInfoUtil.getSelfAppName(this.mContext)));
        }
        String strR = this.checkingPermission.r();
        if (TextUtils.isEmpty(strR) || this.checkingPermission.t() || z6) {
            this.mImageSubDesc.setVisibility(8);
        } else {
            this.mImageSubDesc.setText(strR);
            this.mImageSubDesc.setVisibility(0);
        }
        if (!zQ) {
            this.imageSwicher.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_common_img_setting);
            return;
        }
        if (this.checkingPermission.t()) {
            this.imageSwicher.setImageResource(this.checkingPermission.l());
            return;
        }
        if (this.checkingPermission.s()) {
            this.imageSwicher.setImageResource(this.checkingPermission.k());
        } else if (z6) {
            this.imageSwicher.setImageResource(this.checkingPermission.l());
        } else {
            this.imageSwicher.setImageResource(this.checkingPermission.k());
        }
    }

    public CheckPermissionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckPermissionView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.permissions = new ArrayList<>();
        this.isFistCreate = true;
        this.handler = new b(this);
        initView();
        initDisplay();
        onThemeChanged();
    }
}
