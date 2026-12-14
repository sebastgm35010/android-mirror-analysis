package com.mapbox.search.ui.view.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mapbox.search.ui.R;
import com.mapbox.search.ui.view.UiError;
import com.mapbox.search.ui.view.common.MapboxSdkUiErrorView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB+\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\b\u0010\u001e\u001a\u00020\u0012H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/mapbox/search/ui/view/common/MapboxSdkUiErrorView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "errorSubtitleTextView", "Landroid/widget/TextView;", "errorTitleTextView", "onRetryClickListener", "Lkotlin/Function0;", "", "getOnRetryClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnRetryClickListener", "(Lkotlin/jvm/functions/Function0;)V", EasyDriveProp.VALUE, "Lcom/mapbox/search/ui/view/UiError;", "uiError", "getUiError", "()Lcom/mapbox/search/ui/view/UiError;", "setUiError", "(Lcom/mapbox/search/ui/view/UiError;)V", "updateErrorView", "mapbox-search-android-ui-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSdkUiErrorView extends LinearLayout {

    @NotNull
    private final TextView errorSubtitleTextView;

    @NotNull
    private final TextView errorTitleTextView;

    @Nullable
    private Function0<Unit> onRetryClickListener;

    @NotNull
    private UiError uiError;

    public MapboxSdkUiErrorView(@Nullable Context context) {
        super(context);
        this.uiError = UiError.NoInternetConnectionError.INSTANCE;
        LayoutInflater.from(getContext()).inflate(R.layout.mapbox_search_sdk_error_view, this);
        setOrientation(1);
        setGravity(1);
        View viewFindViewById = findViewById(R.id.error_title);
        Intrinsics.i(viewFindViewById, "findViewById(R.id.error_title)");
        this.errorTitleTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.error_subtitle);
        Intrinsics.i(viewFindViewById2, "findViewById(R.id.error_subtitle)");
        this.errorSubtitleTextView = (TextView) viewFindViewById2;
        findViewById(R.id.retry_button).setOnClickListener(new View.OnClickListener() { // from class: e0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapboxSdkUiErrorView.m2434_init_$lambda0(this.f47332b, view);
            }
        });
        updateErrorView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m2434_init_$lambda0(MapboxSdkUiErrorView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        Function0<Unit> onRetryClickListener = this$0.getOnRetryClickListener();
        if (onRetryClickListener == null) {
            return;
        }
        onRetryClickListener.invoke();
    }

    private final void updateErrorView() {
        UiError uiError = this.uiError;
        if (Intrinsics.e(uiError, UiError.NoInternetConnectionError.INSTANCE)) {
            this.errorTitleTextView.setText(R.string.mapbox_search_sdk_no_internet_connection_title);
            this.errorSubtitleTextView.setText(R.string.mapbox_search_sdk_no_internet_connection_subtitle);
        } else if (Intrinsics.e(uiError, UiError.ServerError.INSTANCE)) {
            this.errorTitleTextView.setText(R.string.mapbox_search_sdk_server_error_title);
            this.errorSubtitleTextView.setText(R.string.mapbox_search_sdk_server_error_subtitle);
        } else if (Intrinsics.e(uiError, UiError.ClientError.INSTANCE) || Intrinsics.e(uiError, UiError.UnknownError.INSTANCE)) {
            this.errorTitleTextView.setText(R.string.mapbox_search_sdk_unknown_error_title);
            this.errorSubtitleTextView.setText(R.string.mapbox_search_sdk_unknown_error_subtitle);
        }
    }

    @Nullable
    public final Function0<Unit> getOnRetryClickListener() {
        return this.onRetryClickListener;
    }

    @NotNull
    public final UiError getUiError() {
        return this.uiError;
    }

    public final void setOnRetryClickListener(@Nullable Function0<Unit> function0) {
        this.onRetryClickListener = function0;
    }

    public final void setUiError(@NotNull UiError value) {
        Intrinsics.j(value, "value");
        if (Intrinsics.e(this.uiError, value)) {
            return;
        }
        this.uiError = value;
        updateErrorView();
    }

    public MapboxSdkUiErrorView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.uiError = UiError.NoInternetConnectionError.INSTANCE;
        LayoutInflater.from(getContext()).inflate(R.layout.mapbox_search_sdk_error_view, this);
        setOrientation(1);
        setGravity(1);
        View viewFindViewById = findViewById(R.id.error_title);
        Intrinsics.i(viewFindViewById, "findViewById(R.id.error_title)");
        this.errorTitleTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.error_subtitle);
        Intrinsics.i(viewFindViewById2, "findViewById(R.id.error_subtitle)");
        this.errorSubtitleTextView = (TextView) viewFindViewById2;
        findViewById(R.id.retry_button).setOnClickListener(new View.OnClickListener() { // from class: e0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapboxSdkUiErrorView.m2434_init_$lambda0(this.f47332b, view);
            }
        });
        updateErrorView();
    }

    public MapboxSdkUiErrorView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.uiError = UiError.NoInternetConnectionError.INSTANCE;
        LayoutInflater.from(getContext()).inflate(R.layout.mapbox_search_sdk_error_view, this);
        setOrientation(1);
        setGravity(1);
        View viewFindViewById = findViewById(R.id.error_title);
        Intrinsics.i(viewFindViewById, "findViewById(R.id.error_title)");
        this.errorTitleTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.error_subtitle);
        Intrinsics.i(viewFindViewById2, "findViewById(R.id.error_subtitle)");
        this.errorSubtitleTextView = (TextView) viewFindViewById2;
        findViewById(R.id.retry_button).setOnClickListener(new View.OnClickListener() { // from class: e0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapboxSdkUiErrorView.m2434_init_$lambda0(this.f47332b, view);
            }
        });
        updateErrorView();
    }

    public MapboxSdkUiErrorView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.uiError = UiError.NoInternetConnectionError.INSTANCE;
        LayoutInflater.from(getContext()).inflate(R.layout.mapbox_search_sdk_error_view, this);
        setOrientation(1);
        setGravity(1);
        View viewFindViewById = findViewById(R.id.error_title);
        Intrinsics.i(viewFindViewById, "findViewById(R.id.error_title)");
        this.errorTitleTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.error_subtitle);
        Intrinsics.i(viewFindViewById2, "findViewById(R.id.error_subtitle)");
        this.errorSubtitleTextView = (TextView) viewFindViewById2;
        findViewById(R.id.retry_button).setOnClickListener(new View.OnClickListener() { // from class: e0.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapboxSdkUiErrorView.m2434_init_$lambda0(this.f47332b, view);
            }
        });
        updateErrorView();
    }
}
