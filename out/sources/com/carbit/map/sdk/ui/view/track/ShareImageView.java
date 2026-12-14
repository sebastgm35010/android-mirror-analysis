package com.carbit.map.sdk.ui.view.track;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import com.carbit.base.utils.XPopupUtil;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.databinding.ViewShareImageBinding;
import com.carbit.map.sdk.ui.view.CarbitMapView;
import com.carbit.map.sdk.ui.view.CustomView;
import com.carbit.map.sdk.utils.ImageUtil;
import com.carbit.map.server.MapResourceUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/carbit/map/sdk/ui/view/track/ShareImageView;", "Lcom/carbit/map/sdk/ui/view/CustomView;", "Lcom/carbit/map/sdk/databinding/ViewShareImageBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "bitmap", "Landroid/graphics/Bitmap;", "showExplore", "", "onExploreClickListener", "Lkotlin/Function0;", "", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/graphics/Bitmap;ZLkotlin/jvm/functions/Function0;)V", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShareImageView extends CustomView<ViewShareImageBinding> {

    @NotNull
    private static final String TAG = "ShareImageView";

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareImageView(@NotNull Context context, @NotNull Bitmap bitmap, boolean z6) {
        this(context, null, bitmap, z6, null, 18, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(bitmap, "bitmap");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1727_init_$lambda0(ShareImageView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m1728_init_$lambda1(Context context, Bitmap bitmap, ShareImageView this$0, View view) {
        Intrinsics.j(context, "$context");
        Intrinsics.j(bitmap, "$bitmap");
        Intrinsics.j(this$0, "this$0");
        ImageUtil.INSTANCE.saveBitmapToAlbum(context, bitmap, "image/jpg", Bitmap.CompressFormat.JPEG);
        XPopupUtil.INSTANCE.showToast(R.string.share_save_success);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1729_init_$lambda2(ShareImageView this$0, Function0 function0, View view) {
        Intrinsics.j(this$0, "this$0");
        this$0.finish();
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-4, reason: not valid java name */
    public static final void m1730_init_$lambda4(Bitmap bitmap, Context context, final ShareImageView this$0, View view) {
        CarbitMapView carbitMapView;
        Function2<File, Function0<Unit>, Unit> shareImageCallback;
        Intrinsics.j(bitmap, "$bitmap");
        Intrinsics.j(context, "$context");
        Intrinsics.j(this$0, "this$0");
        File fileSaveLocal = ImageUtil.INSTANCE.saveLocal(bitmap, String.valueOf(System.currentTimeMillis()), MapResourceUtil.INSTANCE.getShareFolder(context));
        if (fileSaveLocal == null || (carbitMapView = this$0.getCarbitMapView()) == null || (shareImageCallback = carbitMapView.getShareImageCallback()) == null) {
            return;
        }
        shareImageCallback.invoke(fileSaveLocal, new Function0<Unit>() { // from class: com.carbit.map.sdk.ui.view.track.ShareImageView$4$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1731invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1731invoke() {
                XPopupUtil.INSTANCE.showToast(R.string.share_success);
                this.this$0.finish();
            }
        });
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull Bitmap bitmap, boolean z6) {
        this(context, attributeSet, bitmap, z6, null, 16, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(bitmap, "bitmap");
    }

    public /* synthetic */ ShareImageView(Context context, AttributeSet attributeSet, Bitmap bitmap, boolean z6, Function0 function0, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? null : attributeSet, bitmap, z6, (i7 & 16) != 0 ? null : function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShareImageView(@NotNull final Context context, @Nullable AttributeSet attributeSet, @NotNull final Bitmap bitmap, boolean z6, @Nullable final Function0<Unit> function0) {
        super(context, attributeSet, null, 4, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(bitmap, "bitmap");
        inflate(R.layout.view_share_image);
        getMBinding().setShowExplore(Boolean.valueOf(z6));
        getMBinding().ivSnapshot.setImageBitmap(bitmap);
        getMBinding().btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareImageView.m1727_init_$lambda0(this.f2165b, view);
            }
        });
        getMBinding().btnSaveToAlbum.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareImageView.m1728_init_$lambda1(context, bitmap, this, view);
            }
        });
        getMBinding().btnSaveToExplore.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareImageView.m1729_init_$lambda2(this.f2171b, function0, view);
            }
        });
        getMBinding().btnSaveToOther.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.track.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareImageView.m1730_init_$lambda4(bitmap, context, this, view);
            }
        });
    }
}
