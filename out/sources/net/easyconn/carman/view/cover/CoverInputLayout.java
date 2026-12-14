package net.easyconn.carman.view.cover;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.easyconn.carman.common.inter.CoverInputView;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.EditTextBackMirror;
import net.easyconn.carman.utils.KeyboardStatus;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.InputDividerItemDecoration;
import org.jetbrains.annotations.NotNull;
import q2.h0;

/* JADX INFO: loaded from: classes8.dex */
public class CoverInputLayout extends CoverInputView {
    private static final int MSG_SET_SHADE_STATE = 1;
    public static final String TAG = "CoverInputLayout";
    private ImageView btn_image_right;
    private ConstraintLayout ct_empty_view;
    private EditText etContent;
    private final Handler handler;
    private boolean isShowing;
    private ImageView ivBack;
    private boolean keyboardShowState;
    private i2.a listenerObject;
    private SearchAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private final ArrayList<Pair<String, String>> resultList;
    private TextView tvSearch;
    private View v_drive;

    public class SearchAdapter extends RecyclerView.Adapter<d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f58203b;

        class a extends net.easyconn.carman.common.view.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f58205b;

            a(d dVar) {
                this.f58205b = dVar;
            }

            @Override // net.easyconn.carman.common.view.f
            public void onSingleClick(View view) {
                if (CoverInputLayout.this.listenerObject == null || CoverInputLayout.this.listenerObject.getCallBack() == null) {
                    return;
                }
                CoverInputLayout.this.listenerObject.getCallBack().onItemClick(this.f58205b.getAdapterPosition());
            }
        }

        public SearchAdapter(Context context) {
            this.f58203b = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(d dVar, int i7) {
            Pair pair = (Pair) CoverInputLayout.this.resultList.get(dVar.getAdapterPosition());
            dVar.f58211g0.setText((CharSequence) pair.first);
            String[] strArrSplit = ((String) pair.second).split("/");
            String str = strArrSplit[0];
            String str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            dVar.f58210f0.setText(str);
            dVar.f58212h0.setText(str2);
            if (TextUtils.isEmpty((CharSequence) pair.second)) {
                dVar.f58210f0.setVisibility(8);
            } else {
                dVar.f58210f0.setVisibility(0);
                dVar.f58210f0.setText((CharSequence) pair.second);
            }
            dVar.itemView.setOnClickListener(new a(dVar));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d onCreateViewHolder(ViewGroup viewGroup, int i7) {
            return new d(LayoutInflater.from(this.f58203b).inflate(R.layout.item_input_cover_search, viewGroup, false), null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return CoverInputLayout.this.resultList.size();
        }
    }

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                L.d(CoverInputLayout.TAG, "handleMessage setShadeState isShow = " + message.obj);
                if (CoverInputLayout.this.listenerObject != null) {
                    Object obj = message.obj;
                    if (obj instanceof Boolean) {
                        CoverInputLayout.this.listenerObject.getCallBack().setShadeState(((Boolean) obj).booleanValue());
                        CoverInputLayout.this.resultList.clear();
                        CoverInputLayout.this.mAdapter.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (R.id.tv_search == id) {
                if (TextUtils.isEmpty(CoverInputLayout.this.etContent.getText().toString().trim())) {
                    l2.e.b(CoverInputLayout.this.getContext(), net.easyconn.carman.common.R.string.please_enter_content);
                    return;
                }
                if (CoverInputLayout.this.listenerObject != null && CoverInputLayout.this.listenerObject.getCallBack() != null) {
                    CoverInputLayout.this.listenerObject.getCallBack().onEditDown();
                }
                CoverInputLayout.this.hideSoftInput();
                return;
            }
            if (R.id.iv_back == id) {
                CoverInputLayout.this.hideSoftInput();
                ((CoverStateView) CoverInputLayout.this).mActivity.t().addToCover(BaseCoverLayout.ADD_COVER_FROM_HIDE_INPUT);
                if (CoverInputLayout.this.listenerObject == null || CoverInputLayout.this.listenerObject.getCallBack() == null) {
                    return;
                }
                CoverInputLayout.this.listenerObject.getCallBack().setShadeState(false);
            }
        }
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int minLen;
            if (CoverInputLayout.this.listenerObject == null || editable == null) {
                minLen = 0;
            } else {
                CoverInputLayout.this.listenerObject.onEditContentChange(editable.toString(), CoverInputLayout.this.etContent.getSelectionStart(), CoverInputLayout.this.etContent.getSelectionEnd());
                minLen = CoverInputLayout.this.listenerObject.getMinLen();
            }
            String strTrim = editable.toString().trim();
            if (strTrim.isEmpty()) {
                CoverInputLayout.this.resultList.clear();
                CoverInputLayout.this.btn_image_right.setVisibility(8);
            } else {
                CoverInputLayout.this.btn_image_right.setVisibility(0);
            }
            CoverInputLayout.this.changeViewVisibility(strTrim.isEmpty() ? 8 : 0);
            CoverInputLayout.this.changeEmptyViewVisibility(strTrim.isEmpty() ? 0 : 8);
            if (minLen == 0) {
                CoverInputLayout.this.setShadeState(editable.toString().trim().length() == 0);
            } else {
                CoverInputLayout.this.setShadeState(!(editable.toString().trim().length() >= minLen));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            if (!CoverInputLayout.this.isVM2SoftInput() || CoverInputLayout.this.listenerObject == null) {
                return;
            }
            CoverInputLayout.this.listenerObject.getCallBack().onTextChanged(charSequence, i7, i8, i9);
        }
    }

    private static class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        TextView f58210f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        TextView f58211g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        TextView f58212h0;

        /* synthetic */ d(View view, a aVar) {
            this(view);
        }

        private d(View view) {
            super(view);
            this.f58210f0 = (TextView) view.findViewById(R.id.tv_district);
            this.f58211g0 = (TextView) view.findViewById(R.id.tv_address);
            this.f58212h0 = (TextView) view.findViewById(R.id.tv_distance);
        }
    }

    public CoverInputLayout(Context context) {
        super(context);
        this.handler = new a(Looper.getMainLooper());
        this.resultList = new ArrayList<>();
        this.isShowing = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeEmptyViewVisibility(int i7) {
        ConstraintLayout constraintLayout = this.ct_empty_view;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeViewVisibility(int i7) {
        View view = this.v_drive;
        if (view != null) {
            view.setVisibility(i7);
        }
        ImageView imageView = this.btn_image_right;
        if (imageView != null) {
            imageView.setVisibility(i7);
        }
        TextView textView = this.tvSearch;
        if (textView != null) {
            textView.setVisibility(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideSoftInput() {
        KeyboardStatus.hideKeyboard(this.mActivity);
    }

    private void initData() {
        this.etContent.requestFocus();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initListener() {
        b bVar = new b();
        this.ivBack.setOnClickListener(bVar);
        this.tvSearch.setOnClickListener(bVar);
        this.etContent.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: net.easyconn.carman.view.cover.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i7, KeyEvent keyEvent) {
                return this.f58241b.lambda$initListener$2(textView, i7, keyEvent);
            }
        });
        this.etContent.addTextChangedListener(new c());
        this.etContent.setOnTouchListener(new View.OnTouchListener() { // from class: net.easyconn.carman.view.cover.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f58242b.lambda$initListener$4(view, motionEvent);
            }
        });
    }

    private void initView(View view) {
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.setTextDark(getContext(), true);
            TranslucentStatusUtil.applyStatusBarPadding(findViewById(R.id.rl_root));
        }
        this.etContent = (EditText) view.findViewById(R.id.et_input);
        this.tvSearch = (TextView) view.findViewById(R.id.tv_search);
        this.ivBack = (ImageView) view.findViewById(R.id.iv_back);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.ct_empty_view);
        this.ct_empty_view = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.cover.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CoverInputLayout.lambda$initView$0(view2);
            }
        });
        this.v_drive = findViewById(R.id.v_drive);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.mirror_search_result_view);
        SearchAdapter searchAdapter = new SearchAdapter(this.mActivity);
        this.mAdapter = searchAdapter;
        this.mRecyclerView.setAdapter(searchAdapter);
        this.mRecyclerView.addItemDecoration(new InputDividerItemDecoration(0, ScreenUtils.dp2px(getContext(), 1), ScreenUtils.dp2px(getContext(), 52), 0));
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        ImageView imageView = (ImageView) findViewById(R.id.btn_image_right);
        this.btn_image_right = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.view.cover.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f58240b.lambda$initView$1(view2);
            }
        });
        changeViewVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isVM2SoftInput() {
        i2.a aVar = this.listenerObject;
        return aVar != null && aVar.getViewId() == 98765;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initListener$2(TextView textView, int i7, KeyEvent keyEvent) {
        if (i7 != 3) {
            return false;
        }
        this.tvSearch.performClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3() {
        i2.a aVar = this.listenerObject;
        if (aVar != null) {
            aVar.onEditContentChange(this.etContent.getText().toString(), this.etContent.getSelectionStart(), this.etContent.getSelectionEnd());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$initListener$4(View view, MotionEvent motionEvent) {
        if (isVM2SoftInput()) {
            return true;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        this.etContent.post(new Runnable() { // from class: net.easyconn.carman.view.cover.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f58239b.lambda$initListener$3();
            }
        });
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initView$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.etContent.getText().clear();
    }

    @Override // net.easyconn.carman.common.inter.CoverInputView
    public void clearInputContent() {
        EditText editText = this.etContent;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // net.easyconn.carman.common.inter.CoverInputView
    public String getInputContent() {
        return this.etContent.getText().toString();
    }

    @Override // net.easyconn.carman.common.inter.CoverInputView
    @IdRes
    public int getInputId() {
        i2.a aVar = this.listenerObject;
        if (aVar != null) {
            return aVar.getViewId();
        }
        return -1;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected int getLayoutId() {
        return R.layout.fragment_cover_input;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public BaseCoverLayout.a getPage() {
        return BaseCoverLayout.a.PAGE_INPUT;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public boolean onBackPressed() {
        this.mActivity.t().addToCover(BaseCoverLayout.ADD_COVER_FROM_HIDE_INPUT);
        return true;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected void onCreate() {
        initView(this);
        initListener();
        initData();
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onHide() {
        hideSoftInput();
        i2.a aVar = this.listenerObject;
        if (aVar != null) {
            aVar.setFocus(true);
            if (this.listenerObject.getCallBack() != null) {
                this.listenerObject.getCallBack().setShadeState(false);
            }
        }
        setStatusBarColor(0);
        this.isShowing = false;
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.setTextDark(getContext(), false);
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onShow() {
        if (!this.isShowing) {
            this.etContent.requestFocus();
            this.etContent.setFocusable(true);
            this.isShowing = true;
        }
        setStatusBarColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_bg));
        showSoftInput();
        this.mActivity.B();
    }

    @Override // net.easyconn.carman.common.inter.CoverInputView
    @SuppressLint({"NotifyDataSetChanged"})
    public void sendDatas(ArrayList<Pair<String, String>> arrayList) {
        if (arrayList == null) {
            if (this.resultList.isEmpty()) {
                this.mRecyclerView.setVisibility(8);
                return;
            } else {
                this.resultList.clear();
                return;
            }
        }
        if (arrayList.isEmpty()) {
            this.resultList.clear();
        } else {
            L.d(TAG, "datas.size:" + arrayList.size());
            this.resultList.clear();
            this.resultList.addAll(arrayList);
        }
        if (!this.resultList.isEmpty()) {
            this.mRecyclerView.setVisibility(0);
        }
        this.mAdapter.notifyDataSetChanged();
    }

    public void setListenerObject(@NotNull i2.a aVar) {
        if (this.etContent != null) {
            i2.a aVar2 = this.listenerObject;
            if (aVar2 != null) {
                aVar2.setFocus(false);
                this.listenerObject = null;
            }
            L.d(TAG, "text in Edit =" + ((Object) this.etContent.getText()) + ", isEmpty = " + TextUtils.isEmpty(this.etContent.getText()));
            if (TextUtils.isEmpty(this.etContent.getText())) {
                setShadeState(true);
            }
            this.etContent.setText(aVar.getText());
            this.etContent.setHint(aVar.getHint());
            if (!TextUtils.isEmpty(aVar.getBtnText())) {
                this.tvSearch.setText(aVar.getBtnText());
            }
            if (aVar instanceof EditTextBackMirror) {
                EditTextBackMirror editTextBackMirror = (EditTextBackMirror) aVar;
                this.etContent.setSelection(editTextBackMirror.getSelectionStart(), editTextBackMirror.getSelectionEnd());
            } else {
                this.etContent.setSelection(aVar.getText().length());
            }
            this.etContent.setFilters(aVar.getFilters());
            this.etContent.setInputType(aVar.getInputType());
        }
        this.listenerObject = aVar;
    }

    @Override // net.easyconn.carman.common.inter.CoverInputView
    public void setShadeState(boolean z6) {
        if (this.keyboardShowState != z6) {
            L.d(TAG, "setShadeState isShow = " + z6);
            this.keyboardShowState = z6;
            this.handler.removeMessages(1);
            this.handler.sendMessageDelayed(this.handler.obtainMessage(1, Boolean.valueOf(z6)), 200L);
        }
    }

    @Override // net.easyconn.carman.common.inter.CoverInputView
    public void showSoftInput() {
        if (l2.z.k()) {
            net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.not_support_operation_unlock_screen);
            return;
        }
        if (!l2.g.m(this.mActivity)) {
            this.mActivity.K();
            postDelayed(new Runnable() { // from class: net.easyconn.carman.view.cover.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58243b.showSoftInput();
                }
            }, 600L);
        } else {
            if (h0.F().D() != null) {
                InputMethodManager inputMethodManager = (InputMethodManager) net.easyconn.carman.b.n().o().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(this.etContent, 0);
                    return;
                }
                return;
            }
            InputMethodManager inputMethodManager2 = (InputMethodManager) this.mActivity.getSystemService("input_method");
            if (inputMethodManager2 != null) {
                inputMethodManager2.showSoftInput(this.etContent, 0);
            }
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    @NonNull
    public String tag() {
        return TAG;
    }
}
