package net.easyconn.carman.thirdapp.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import g5.f;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.thirdapp.adapter.ThirdAppRecycleAdapter;
import net.easyconn.carman.thirdapp.entity.AppChangeData;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper;

/* JADX INFO: loaded from: classes8.dex */
public class AppDisplayView extends RecyclerView implements f5.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private SparseArray f57638f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ThirdAppRecycleAdapter f57639g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Context f57640h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ThirdAppPageHelper f57641i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57642j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f57643k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final int f57644l0;

    class a extends RecyclerView.ItemDecoration {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, int i7, RecyclerView recyclerView) {
            if (i7 == 0) {
                rect.left = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                rect.bottom = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                return;
            }
            if (i7 == 1) {
                rect.left = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                rect.right = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                rect.bottom = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
            } else if (i7 == 2) {
                rect.left = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                rect.top = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
            } else if (i7 == 3) {
                rect.left = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                rect.right = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
                rect.top = ((BaseActivity) AppDisplayView.this.f57640h0).b0();
            }
        }
    }

    public AppDisplayView(Context context, ThirdAppPageHelper thirdAppPageHelper) {
        super(context);
        this.f57638f0 = new SparseArray();
        this.f57644l0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f57640h0 = context;
        this.f57641i0 = thirdAppPageHelper;
        k();
    }

    private int j(int i7, int i8) {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != null) {
                float f7 = i7;
                if (f7 > childAt.getX() && f7 < childAt.getX() + childAt.getWidth()) {
                    float f8 = i8;
                    if (f8 > childAt.getY() && f8 < childAt.getY() + childAt.getHeight()) {
                        return i9;
                    }
                }
            }
        }
        return -1;
    }

    private void k() {
        ThirdAppRecycleAdapter thirdAppRecycleAdapter = new ThirdAppRecycleAdapter(this.f57640h0, this.f57638f0, this.f57641i0, this);
        this.f57639g0 = thirdAppRecycleAdapter;
        setAdapter(thirdAppRecycleAdapter);
        RecyclerView.LayoutManager gridLayoutManager = new GridLayoutManager(this.f57640h0, 2, 1, false);
        addItemDecoration(new a());
        setLayoutManager(gridLayoutManager);
    }

    @Override // f5.a
    public void b(int i7) {
        this.f57641i0.t(i7);
    }

    @Override // f5.a
    public void c(int i7) {
        ThirdAppPageHelper thirdAppPageHelper = this.f57641i0;
        if (thirdAppPageHelper != null) {
            thirdAppPageHelper.q(i7);
        }
    }

    @Override // f5.a
    public void d(int i7, AppInfo appInfo) {
        ThirdAppPageHelper thirdAppPageHelper = this.f57641i0;
        if (thirdAppPageHelper != null) {
            thirdAppPageHelper.s(i7, appInfo);
        }
    }

    public void i(AppInfo appInfo) {
        if (appInfo != null) {
            this.f57638f0.put(appInfo.getPosition() % 4, appInfo);
        }
    }

    public void l() {
        this.f57639g0.notifyDataSetChanged();
    }

    public void m() {
        ThirdAppRecycleAdapter thirdAppRecycleAdapter = this.f57639g0;
        if (thirdAppRecycleAdapter != null) {
            thirdAppRecycleAdapter.notifyDataSetChanged();
            return;
        }
        ThirdAppRecycleAdapter thirdAppRecycleAdapter2 = new ThirdAppRecycleAdapter(this.f57640h0, this.f57638f0, this.f57641i0, this);
        this.f57639g0 = thirdAppRecycleAdapter2;
        setAdapter(thirdAppRecycleAdapter2);
    }

    public void n(AppChangeData appChangeData) {
        ThirdAppRecycleAdapter thirdAppRecycleAdapter = this.f57639g0;
        if (thirdAppRecycleAdapter != null) {
            thirdAppRecycleAdapter.notifyItemRangeChanged(0, this.f57638f0.size(), appChangeData);
        }
    }

    public void o(int i7) {
        this.f57638f0.remove(i7 % 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        f.b bVarC;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f57642j0 = (int) motionEvent.getX();
            this.f57643k0 = (int) motionEvent.getY();
        } else if (action == 1 && this.f57642j0 - motionEvent.getX() < this.f57644l0 && this.f57643k0 - motionEvent.getY() < this.f57644l0 && j((int) motionEvent.getX(), (int) motionEvent.getY()) == -1 && (bVarC = f.D().C()) != null && bVarC.b()) {
            bVarC.d(false);
            this.f57641i0.e(0);
        }
        return super.onTouchEvent(motionEvent);
    }
}
