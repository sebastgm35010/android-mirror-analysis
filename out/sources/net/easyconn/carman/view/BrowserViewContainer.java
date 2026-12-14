package net.easyconn.carman.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.adapter.BrowseCardAdapter;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorShapeDialog;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class BrowserViewContainer extends FrameLayout {
    private static final int[] ICON_RES = {R.drawable.ico_browse_youtube, R.drawable.ico_browse_tiktok, R.drawable.ico_browse_cnn, R.drawable.ico_browse_bbc, R.drawable.ico_browse_nyt, R.drawable.ico_browse_guardian, R.drawable.ico_browse_reddit, R.drawable.ico_browse_forbes, R.drawable.ico_browse_weather, R.drawable.ico_browse_google, R.drawable.ico_browse_yahoo};
    private static final String PRE_KEY_SHOW_DIALOG = "sp_browse_remain_dialog_show";
    private static final int[] TEXT_RES;
    private static final int[] TEXT_RES_WEBINFO;
    public static final String[] URLS;
    private BrowseCardAdapter browseCardAdapter;
    private MirrorCommonEmptyView cl_empty_root;
    private MirrorShapeDialog dialog;
    private RecyclerView recyclerView;
    private boolean show;
    private c spacesItemDecoration;
    private TextView tv_keyboard;
    private ConstraintLayout vRoot;

    class a implements MirrorDialog.b {
        a() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            BrowserViewContainer.this.dialog = null;
        }
    }

    class b extends i2.h {
        b() {
        }

        @Override // i2.h
        public void onEnterClick() {
            super.onEnterClick();
            SpUtil.put(BrowserViewContainer.this.getContext(), BrowserViewContainer.PRE_KEY_SHOW_DIALOG, Boolean.TRUE);
            BrowserViewContainer.this.show = true;
        }
    }

    private static class c extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f57831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f57832b;

        c(int i7, int i8) {
            this.f57831a = i7;
            this.f57832b = i8;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            int i7 = this.f57831a;
            int i8 = childAdapterPosition % i7;
            if (childAdapterPosition >= i7) {
                rect.top = DimenUtil.dp2PixelSize(recyclerView.getContext(), 30.0f);
            }
            int i9 = this.f57832b;
            int i10 = this.f57831a;
            rect.left = i9 - ((i8 * i9) / i10);
            rect.right = ((i8 + 1) * i9) / i10;
            L.d("SpacesItemDecoration", "left: " + rect.left + ",right:" + rect.right);
        }
    }

    static {
        int i7 = net.easyconn.carman.common.R.string.url_youtube;
        int i8 = net.easyconn.carman.common.R.string.url_netflix;
        int i9 = net.easyconn.carman.common.R.string.url_tiktok;
        int i10 = net.easyconn.carman.common.R.string.url_vimeo;
        int i11 = net.easyconn.carman.common.R.string.url_dailymotion;
        int i12 = net.easyconn.carman.common.R.string.url_pandora;
        int i13 = net.easyconn.carman.common.R.string.url_tidal;
        int i14 = net.easyconn.carman.common.R.string.url_cnn;
        int i15 = net.easyconn.carman.common.R.string.url_bbc;
        int i16 = net.easyconn.carman.common.R.string.url_google_news;
        int i17 = net.easyconn.carman.common.R.string.url_yahoo_news;
        TEXT_RES = new int[]{i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17};
        TEXT_RES_WEBINFO = new int[]{i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17};
        URLS = new String[]{"https://www.youtube.com/", "https://www.tiktok.com/", "https://edition.cnn.com/", "https://www.bbc.com/news", "https://www.nytimes.com/", "https://www.theguardian.com/international", "https://www.reddit.com/", "https://www.forbes.com/", "https://weather.com/", "https://news.google.com", "https://tw.news.yahoo.com/"};
    }

    public BrowserViewContainer(@NonNull Context context) {
        this(context, null);
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        if (intrinsicHeight <= 0) {
            intrinsicHeight = 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$changeAdapter$1() {
        OrientationManager.get().isLand(getContext());
        int width = (((int) (((double) this.vRoot.getWidth()) * 0.78d)) + DimenUtil.dp2PixelSize(getContext(), 8.0f)) / DimenUtil.dp2PixelSize(getContext(), 88.0f);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), width));
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), width));
        int width2 = (this.recyclerView.getWidth() - (DimenUtil.dp2PixelSize(getContext(), 88.0f) * width)) / (width + 1);
        L.d(TAG(), "spanCount: " + width + ", space: " + width2);
        c cVar = this.spacesItemDecoration;
        if (cVar != null) {
            this.recyclerView.removeItemDecoration(cVar);
            this.spacesItemDecoration = null;
        }
        c cVar2 = new c(width, width2);
        this.spacesItemDecoration = cVar2;
        this.recyclerView.addItemDecoration(cVar2);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), width));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        int width = (((int) (((double) this.vRoot.getWidth()) * 0.78d)) + DimenUtil.dp2PixelSize(getContext(), 8.0f)) / DimenUtil.dp2PixelSize(getContext(), 88.0f);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), width));
        int width2 = (this.recyclerView.getWidth() - (DimenUtil.dp2PixelSize(getContext(), 88.0f) * width)) / (width + 1);
        L.d(TAG(), "spanCount: " + width + ", space: " + width2);
        c cVar = this.spacesItemDecoration;
        if (cVar != null) {
            this.recyclerView.removeItemDecoration(cVar);
            this.spacesItemDecoration = null;
        }
        c cVar2 = new c(width, width2);
        this.spacesItemDecoration = cVar2;
        this.recyclerView.addItemDecoration(cVar2);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), width));
        List arrayList = new ArrayList();
        if (!this.show) {
            int i7 = 0;
            while (true) {
                int[] iArr = ICON_RES;
                if (i7 >= iArr.length) {
                    break;
                }
                BrowseCardAdapter.a aVar = new BrowseCardAdapter.a();
                aVar.f53806a = drawableToBitmap(getContext().getDrawable(iArr[i7]));
                aVar.f53807b = getContext().getString(TEXT_RES_WEBINFO[i7]);
                aVar.f53808c = URLS[i7];
                p2.c.c(getContext()).a(aVar.f53807b, aVar.f53806a, aVar.f53808c);
                i7++;
            }
        }
        List listD = p2.c.c(getContext()).d();
        if (listD.size() > 0) {
            arrayList = listD;
        }
        BrowseCardAdapter browseCardAdapter = new BrowseCardAdapter(arrayList);
        this.browseCardAdapter = browseCardAdapter;
        this.recyclerView.setAdapter(browseCardAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNotifyChange$2() {
        List listD = p2.c.c(getContext()).d();
        L.d(TAG(), "onNotifyChange: " + listD.size());
        BrowseCardAdapter browseCardAdapter = this.browseCardAdapter;
        if (browseCardAdapter != null) {
            browseCardAdapter.d(listD);
            this.browseCardAdapter.notifyDataSetChanged();
        }
        if (listD.size() == 0) {
            showEmptyView(true);
        } else {
            showEmptyView(false);
            showEmptyView(false);
        }
    }

    public String TAG() {
        return "BrowserViewContainer";
    }

    public void changeAdapter() {
        this.recyclerView.post(new Runnable() { // from class: net.easyconn.carman.view.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f58257b.lambda$changeAdapter$1();
            }
        });
    }

    public void dismissSafeDialog() {
        MirrorShapeDialog mirrorShapeDialog = this.dialog;
        if (mirrorShapeDialog != null) {
            mirrorShapeDialog.dismiss();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        changeAdapter();
    }

    public void onNotifyChange() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: net.easyconn.carman.view.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58262b.lambda$onNotifyChange$2();
                }
            });
        }
    }

    public void onThemeChanged() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.recyclerView.setVerticalScrollbarThumbDrawable(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.web_web_scroll_bg));
        }
        BrowseCardAdapter browseCardAdapter = this.browseCardAdapter;
        if (browseCardAdapter != null) {
            browseCardAdapter.notifyDataSetChanged();
        }
    }

    public void setLayoutParams(View view) {
        if (this.dialog != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int width = iArr[0] + view.getWidth();
            this.dialog.setLayoutParams(iArr[1] + view.getHeight(), width);
        }
    }

    public void showEmptyView(boolean z6) {
        if (!z6) {
            this.cl_empty_root.setVisible(8);
            this.recyclerView.setVisibility(0);
        } else {
            this.cl_empty_root.setVisible(0);
            this.cl_empty_root.setContent(net.easyconn.carman.common.R.string.empty_favorite, 3);
            this.recyclerView.setVisibility(8);
        }
    }

    public void showSafeDialog(View view) {
        if (this.show) {
            return;
        }
        MirrorShapeDialog mirrorShapeDialog = (MirrorShapeDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorShapeDialog.class);
        this.dialog = mirrorShapeDialog;
        if (mirrorShapeDialog != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int width = iArr[0] + view.getWidth();
            int height = iArr[1] + view.getHeight();
            this.dialog.setContent(net.easyconn.carman.common.R.string.use_keyword);
            this.dialog.setTitle((String) null);
            this.dialog.setLayoutParams(height, width);
            this.dialog.setOnDismissListener(new a());
            this.dialog.setCanceledOnTouchOutside(false);
            this.dialog.setActionListener(new b());
            this.dialog.show();
        }
    }

    public BrowserViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BrowserViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, R.layout.browser_view_container, this);
        this.cl_empty_root = (MirrorCommonEmptyView) findViewById(R.id.cl_empty_root);
        this.show = SpUtil.getBoolean(getContext(), PRE_KEY_SHOW_DIALOG, false);
        this.vRoot = (ConstraintLayout) findViewById(R.id.rl_root);
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.vRoot);
        OrientationManager.get().isLand(getContext());
        constraintSet.constrainPercentWidth(R.id.recycler_view, 1.0f);
        constraintSet.applyTo(this.vRoot);
        this.recyclerView.post(new Runnable() { // from class: net.easyconn.carman.view.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f58198b.lambda$new$0();
            }
        });
    }
}
