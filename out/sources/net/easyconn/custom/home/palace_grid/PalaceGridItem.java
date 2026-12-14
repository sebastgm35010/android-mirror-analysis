package net.easyconn.custom.home.palace_grid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.easyconn.custom.home.CornerRadiusImageView;
import net.easyconn.custom.home.GridImageView;
import net.easyconn.custom.home.R;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PalaceGridItem implements j {
    private static final String TAG = "PalaceGridItem";
    private GridImageView iv_grid_view;

    @Nullable
    private net.easyconn.custom.home.palace_grid.a mHolder;

    @NonNull
    protected final Context pageContext;

    @NonNull
    protected final g palaceGrid;
    private CornerRadiusImageView vHintPoint;
    private CornerRadiusImageView vIcon;
    private CornerRadiusImageView vIconPause;
    private CornerRadiusImageView vIconTopRight;
    private CornerRadiusImageView vIcon_Bottom_Right;
    private PalaceGridItemLayout vLayout;
    private CornerRadiusImageView vNewSubscript;
    private CornerRadiusImageView vNewSubscriptHalf;
    private WaveProgressView vProgress;
    private CornerRadiusImageView vSubscript;
    private TextView vTitle;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58494a;

        static {
            int[] iArr = new int[n.values().length];
            f58494a = iArr;
            try {
                iArr[n.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58494a[n.WAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58494a[n.PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58494a[n.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public PalaceGridItem(@NonNull Context context, @NonNull g gVar) {
        this.pageContext = context;
        this.palaceGrid = gVar;
    }

    private int dip2px(float f7) {
        return (int) ((f7 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void initDefault() {
        Drawable drawable;
        this.vIcon.setImageTintList(m.a(getResources()));
        CornerRadiusImageView cornerRadiusImageView = this.vIcon;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        cornerRadiusImageView.setImageTintMode(mode);
        this.vSubscript.setImageTintList(m.a(getResources()));
        this.vSubscript.setImageTintMode(mode);
        Drawable drawable2 = null;
        if (this.palaceGrid.f58538c > 0) {
            try {
                drawable2 = ResourcesCompat.getDrawable(getResources(), this.palaceGrid.f58538c, null);
            } catch (Resources.NotFoundException e7) {
                net.easyconn.custom.home.b.f58460a.c(TAG, e7);
            }
        }
        if (drawable2 == null && (drawable = this.palaceGrid.f58539d) != null) {
            drawable2 = drawable;
        }
        if (drawable2 != null) {
            setIcon(drawable2);
        } else {
            net.easyconn.custom.home.b.f58460a.a(TAG, "iconResId:" + this.palaceGrid.f58538c + ", mDrawable: null !! ");
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
        float f7 = iApplyDimension;
        setIconShapeAppearanceModel(new ShapeAppearanceModel.Builder().setAllCorners(0, f7).build(), iApplyDimension);
        ShapeAppearanceModel shapeAppearanceModelBuild = new ShapeAppearanceModel.Builder().setAllCorners(new RoundedCornerTreatment()).setAllCornerSizes(new RelativeCornerSize(0.5f)).build();
        setSubscriptShapeAppearanceModel(shapeAppearanceModelBuild, iApplyDimension);
        setHintPointShapeAppearanceModel(shapeAppearanceModelBuild, iApplyDimension);
        setTitleColor(-1);
        setTitleSize(TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics()));
        setTitle(this.palaceGrid.f58537b);
        s5.b.a(this.vProgress, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIconClickListener$0(b bVar, View view) {
        bVar.a();
        net.easyconn.custom.home.palace_grid.a aVar = this.mHolder;
        if (aVar instanceof PalaceGridHolder) {
            ((PalaceGridHolder) aVar).getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIconClickListener$1(View view) {
        this.vIcon.performClick();
    }

    private void setProgressPause() {
        if (this.vProgress.a()) {
            this.vProgress.b();
        }
        this.vProgress.invalidate();
    }

    protected void addLayer(@NonNull Class<?> cls) {
        getHolder().addLayer(cls, null);
    }

    @NonNull
    protected Context getContext() {
        return this.pageContext;
    }

    @NonNull
    protected net.easyconn.custom.home.palace_grid.a getHolder() {
        net.easyconn.custom.home.palace_grid.a aVar = this.mHolder;
        if (aVar != null) {
            return aVar;
        }
        throw new RuntimeException("mHolder null");
    }

    @NonNull
    protected Resources getResources() {
        return this.pageContext.getResources();
    }

    @Override // net.easyconn.custom.home.palace_grid.j
    @CallSuper
    public void onCreate() {
        initDefault();
    }

    @Override // net.easyconn.custom.home.palace_grid.j
    @CallSuper
    public void onDestroy() {
        WaveProgressView waveProgressView = this.vProgress;
        if (waveProgressView != null) {
            waveProgressView.b();
        }
    }

    @CallSuper
    public void onReceiveMessage(@NonNull Message message) {
    }

    @NonNull
    public final View onViewCreate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        PalaceGridItemLayout palaceGridItemLayout = new PalaceGridItemLayout(getContext());
        this.vLayout = palaceGridItemLayout;
        this.vIcon = (CornerRadiusImageView) palaceGridItemLayout.findViewById(R.id.iv_icon);
        this.vTitle = (TextView) this.vLayout.findViewById(R.id.tv_title);
        this.vHintPoint = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_hint_point);
        this.vNewSubscript = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_new_subscript);
        this.vNewSubscriptHalf = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_new_subscript_half);
        this.vIcon_Bottom_Right = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_subscript_bottom_right);
        this.vIconTopRight = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_top_right);
        this.vSubscript = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_subscript);
        this.vProgress = (WaveProgressView) this.vLayout.findViewById(R.id.iv_progress);
        this.vIconPause = (CornerRadiusImageView) this.vLayout.findViewById(R.id.iv_pause);
        this.iv_grid_view = (GridImageView) this.vLayout.findViewById(R.id.iv_grid_view);
        if (this.palaceGrid.b()) {
            this.vTitle.setVisibility(8);
            this.vTitle = (TextView) this.vLayout.findViewById(R.id.tv_title_bg);
            ((ConstraintLayout) this.vLayout.findViewById(R.id.cl_title)).setVisibility(0);
        }
        return this.vLayout;
    }

    public boolean performClick() {
        return false;
    }

    protected void replaceAllLayer(@NonNull Class<?> cls) {
        getHolder().replaceAllLayer(cls, null);
    }

    protected void replaceLayer(@NonNull Class<?> cls) {
        getHolder().replaceLayer(cls, null);
    }

    public final void sendMessage2Holder(@NonNull Message message) {
        Handler messageHandler;
        net.easyconn.custom.home.palace_grid.a aVar = this.mHolder;
        if (!(aVar instanceof PalaceGridHolder) || (messageHandler = ((PalaceGridHolder) aVar).getMessageHandler()) == null) {
            return;
        }
        messageHandler.sendMessage(message);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    protected void setBottomRightHalf(int i7) {
        this.vIcon_Bottom_Right.setImageResource(i7);
    }

    protected void setHintPoint(int i7) {
        this.vHintPoint.setImageResource(i7);
    }

    protected void setHintPointShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel, int i7) {
        this.vHintPoint.setCornerRadius(i7);
    }

    protected void setIcon(@NonNull Drawable drawable) {
        this.vIcon.setImageDrawable(drawable);
    }

    protected void setIconBackground(@NonNull Drawable drawable) {
        this.vIcon.setBackground(drawable);
    }

    protected void setIconBackgroundColor(int i7) {
        this.vIcon.setBackgroundColor(i7);
    }

    protected void setIconBackgroundResource(@DrawableRes int i7) {
        this.vIcon.setBackgroundResource(i7);
    }

    protected void setIconClickListener(@Nullable final b bVar) {
        if (bVar == null) {
            this.vIcon.setOnClickListener(null);
            this.vIconTopRight.setOnClickListener(null);
        } else {
            this.vIcon.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.custom.home.palace_grid.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f58543b.lambda$setIconClickListener$0(bVar, view);
                }
            });
            this.vIconTopRight.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.custom.home.palace_grid.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f58545b.lambda$setIconClickListener$1(view);
                }
            });
        }
    }

    protected void setIconShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel, int i7) {
        this.vIcon.setCornerRadius(i7);
        this.vIconPause.setCornerRadius(i7);
        this.vNewSubscriptHalf.setCornerRounded(i7, 2);
        this.vIcon_Bottom_Right.setCornerRounded(i7, 3);
    }

    protected void setImageBitmaps(List<Bitmap> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bitmap> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new BitmapDrawable(it.next()));
        }
        this.iv_grid_view.setImages(arrayList);
    }

    protected void setImageDrawables(List<Drawable> list) {
        this.iv_grid_view.setImages(list);
    }

    protected void setNewSubscript(int i7) {
        this.vNewSubscript.setImageResource(i7);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    protected void setNewSubscriptHalf(int i7) {
        this.vNewSubscriptHalf.setImageResource(i7);
    }

    void setPalaceGridHolder(@NonNull net.easyconn.custom.home.palace_grid.a aVar) {
        this.mHolder = aVar;
    }

    protected void setProgress(int i7) {
        setProgressStatus(n.PROGRESS);
        this.vProgress.setProgress(i7);
        if (this.vProgress.a()) {
            return;
        }
        this.vProgress.c();
    }

    protected void setProgressStatus(n nVar) {
        if (this.vProgress == null) {
            Log.e(TAG, "setProgressStatus null");
        }
        int i7 = a.f58494a[nVar.ordinal()];
        if (i7 == 1) {
            this.vIcon.setPressed(false);
            this.vIcon.setSelected(false);
            this.vSubscript.setPressed(false);
            this.vSubscript.setSelected(false);
            this.vProgress.setVisibility(4);
            this.vIconPause.setVisibility(4);
            setProgressPause();
            return;
        }
        if (i7 == 2) {
            this.vIcon.setSelected(true);
            this.vSubscript.setSelected(true);
            this.vProgress.setVisibility(4);
            this.vIconPause.setVisibility(4);
            setProgressPause();
            return;
        }
        if (i7 == 3) {
            this.vIcon.setPressed(false);
            this.vProgress.setVisibility(0);
            this.vIconPause.setVisibility(4);
        } else {
            if (i7 != 4) {
                return;
            }
            this.vIcon.setPressed(false);
            this.vProgress.setVisibility(0);
            this.vIconPause.setVisibility(0);
            setProgressPause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSubscript(int i7) {
        this.vSubscript.setImageResource(i7);
    }

    protected void setSubscriptGravity(int i7) {
        this.vLayout.setSubscriptGravity(i7);
    }

    protected void setSubscriptShapeAppearanceModel(ShapeAppearanceModel shapeAppearanceModel, int i7) {
        this.vSubscript.setCornerRadius(i7);
    }

    @Deprecated
    protected void setSubscriptTop() {
        this.vLayout.setSubscriptGravity(BadgeDrawable.TOP_END);
    }

    protected void setTitle(String str) {
        this.vTitle.setText(str);
        this.vTitle.requestLayout();
    }

    protected void setTitleBackground(int i7) {
        TextView textView = this.vTitle;
        if (textView instanceof ShadeTittleTextView) {
            ((ShadeTittleTextView) textView).setBorderColor(i7);
        }
    }

    protected void setTitleColor(int i7) {
        this.vTitle.setTextColor(i7);
    }

    protected void setTitleSize(float f7) {
        this.vTitle.setTextSize(0, f7);
    }

    protected void setTopRightResource(int i7) {
        this.vIconTopRight.setImageResource(i7);
    }

    protected void addLayer(@NonNull Class<?> cls, @Nullable Bundle bundle) {
        getHolder().addLayer(cls, bundle);
    }

    protected void replaceAllLayer(@NonNull Class<?> cls, @Nullable Bundle bundle) {
        getHolder().replaceAllLayer(cls, bundle);
    }

    protected void replaceLayer(@NonNull Class<?> cls, @Nullable Bundle bundle) {
        getHolder().replaceLayer(cls, bundle);
    }

    protected void setBottomRightHalf(@Nullable Drawable drawable) {
        this.vIcon_Bottom_Right.setImageDrawable(drawable);
    }

    protected void setHintPoint(@Nullable Drawable drawable) {
        this.vHintPoint.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setIcon(@NonNull Bitmap bitmap) {
        this.vIcon.setImageBitmap(bitmap);
    }

    protected void setNewSubscript(@Nullable Drawable drawable) {
        this.vNewSubscript.setImageDrawable(drawable);
    }

    protected void setNewSubscriptHalf(@Nullable Drawable drawable) {
        this.vNewSubscriptHalf.setImageDrawable(drawable);
    }

    protected void setSubscript(@NonNull Drawable drawable) {
        this.vSubscript.setImageDrawable(drawable);
    }

    protected void setTopRightResource(Drawable drawable) {
        this.vIconTopRight.setImageDrawable(drawable);
    }

    protected void setBottomRightHalf(@NonNull Bitmap bitmap) {
        this.vIcon_Bottom_Right.setImageBitmap(bitmap);
    }

    protected void setHintPoint(@NonNull Bitmap bitmap) {
        this.vHintPoint.setImageBitmap(bitmap);
    }

    protected void setNewSubscript(@NonNull Bitmap bitmap) {
        this.vNewSubscript.setImageBitmap(bitmap);
    }

    protected void setNewSubscriptHalf(@NonNull Bitmap bitmap) {
        this.vNewSubscriptHalf.setImageBitmap(bitmap);
    }

    protected void setSubscript(@NonNull Bitmap bitmap) {
        this.vSubscript.setImageBitmap(bitmap);
    }

    protected void setTitle(@StringRes int i7) {
        this.vTitle.setText(getResources().getString(i7));
        this.vTitle.requestLayout();
    }

    protected void setTitleBackground(Drawable drawable, boolean z6) {
        this.vTitle.setBackground(drawable);
        if (z6) {
            int iDip2px = dip2px(8.0f);
            int iDip2px2 = dip2px(5.0f);
            this.vTitle.setPadding(iDip2px, iDip2px2, iDip2px, iDip2px2);
            this.vTitle.setMaxLines(1);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.vTitle.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = dip2px(1.0f);
            this.vTitle.setLayoutParams(layoutParams);
            ((ConstraintLayout) this.vTitle.getParent()).setPadding(iDip2px, 0, iDip2px, 0);
        }
    }
}
