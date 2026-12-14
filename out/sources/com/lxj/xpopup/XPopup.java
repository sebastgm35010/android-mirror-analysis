package com.lxj.xpopup;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.core.PopupInfo;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.impl.AttachListPopupView;
import com.lxj.xpopup.impl.BottomListPopupView;
import com.lxj.xpopup.impl.CenterListPopupView;
import com.lxj.xpopup.impl.ConfirmPopupView;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.impl.LoadingPopupView;
import com.lxj.xpopup.interfaces.OnCancelListener;
import com.lxj.xpopup.interfaces.OnConfirmListener;
import com.lxj.xpopup.interfaces.OnImageViewerLongPressListener;
import com.lxj.xpopup.interfaces.OnInputConfirmListener;
import com.lxj.xpopup.interfaces.OnSelectListener;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.lxj.xpopup.interfaces.XPopupCallback;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.util.XPermission;
import com.lxj.xpopup.util.XPopupUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class XPopup {
    private static int primaryColor = Color.parseColor("#121212");
    private static int animationDuration = 300;
    private static int statusBarBgColor = Color.parseColor("#55000000");
    private static int navigationBarColor = 0;
    private static int shadowBgColor = Color.parseColor("#7F000000");
    public static int isLightStatusBar = 0;
    public static int isLightNavigationBar = 0;
    public static PointF longClickPoint = null;

    private XPopup() {
    }

    public static void fixLongClick(View view) {
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.lxj.xpopup.XPopup.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    XPopup.longClickPoint = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
                }
                if ("xpopup".equals(view2.getTag()) && motionEvent.getAction() == 2) {
                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (motionEvent.getAction() == 1) {
                    view2.getParent().requestDisallowInterceptTouchEvent(false);
                    view2.setTag(null);
                }
                return false;
            }
        });
        view.setTag("xpopup");
    }

    public static int getAnimationDuration() {
        return animationDuration;
    }

    public static int getNavigationBarColor() {
        return navigationBarColor;
    }

    public static int getPrimaryColor() {
        return primaryColor;
    }

    public static int getShadowBgColor() {
        return shadowBgColor;
    }

    public static int getStatusBarBgColor() {
        return statusBarBgColor;
    }

    @RequiresApi(api = 23)
    public static void requestOverlayPermission(Context context, XPermission.SimpleCallback simpleCallback) {
        XPermission.create(context, new String[0]).requestDrawOverlays(simpleCallback);
    }

    public static void setAnimationDuration(int i7) {
        if (i7 >= 0) {
            animationDuration = i7;
        }
    }

    public static void setIsLightNavigationBar(boolean z6) {
        isLightNavigationBar = z6 ? 1 : -1;
    }

    public static void setIsLightStatusBar(boolean z6) {
        isLightStatusBar = z6 ? 1 : -1;
    }

    public static void setNavigationBarColor(int i7) {
        navigationBarColor = i7;
    }

    public static void setPrimaryColor(int i7) {
        primaryColor = i7;
    }

    public static void setShadowBgColor(int i7) {
        shadowBgColor = i7;
    }

    public static void setStatusBarBgColor(int i7) {
        statusBarBgColor = i7;
    }

    public static class Builder {
        private Context context;
        private final PopupInfo popupInfo = new PopupInfo();

        public Builder(Context context) {
            this.context = context;
        }

        public Builder animationDuration(int i7) {
            this.popupInfo.animationDuration = i7;
            return this;
        }

        public AttachListPopupView asAttachList(String[] strArr, int[] iArr, OnSelectListener onSelectListener, int i7, int i8, int i9) {
            AttachListPopupView onSelectListener2 = new AttachListPopupView(this.context, i7, i8).setStringData(strArr, iArr).setContentGravity(i9).setOnSelectListener(onSelectListener);
            onSelectListener2.popupInfo = this.popupInfo;
            return onSelectListener2;
        }

        public BottomListPopupView asBottomList(CharSequence charSequence, String[] strArr, int[] iArr, int i7, OnSelectListener onSelectListener, int i8, int i9) {
            BottomListPopupView onSelectListener2 = new BottomListPopupView(this.context, i8, i9).setStringData(charSequence, strArr, iArr).setCheckedPosition(i7).setOnSelectListener(onSelectListener);
            onSelectListener2.popupInfo = this.popupInfo;
            return onSelectListener2;
        }

        public CenterListPopupView asCenterList(CharSequence charSequence, String[] strArr, int[] iArr, int i7, OnSelectListener onSelectListener, int i8, int i9) {
            CenterListPopupView onSelectListener2 = new CenterListPopupView(this.context, i8, i9).setStringData(charSequence, strArr, iArr).setCheckedPosition(i7).setOnSelectListener(onSelectListener);
            onSelectListener2.popupInfo = this.popupInfo;
            return onSelectListener2;
        }

        public ConfirmPopupView asConfirm(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, OnConfirmListener onConfirmListener, OnCancelListener onCancelListener, boolean z6, int i7) {
            ConfirmPopupView confirmPopupView = new ConfirmPopupView(this.context, i7);
            confirmPopupView.setTitleContent(charSequence, charSequence2, null);
            confirmPopupView.setCancelText(charSequence3);
            confirmPopupView.setConfirmText(charSequence4);
            confirmPopupView.setListener(onConfirmListener, onCancelListener);
            confirmPopupView.isHideCancel = z6;
            confirmPopupView.popupInfo = this.popupInfo;
            return confirmPopupView;
        }

        public BasePopupView asCustom(BasePopupView basePopupView) {
            basePopupView.popupInfo = this.popupInfo;
            return basePopupView;
        }

        public ImageViewerPopupView asImageViewer(ImageView imageView, Object obj, XPopupImageLoader xPopupImageLoader) {
            ImageViewerPopupView xPopupImageLoader2 = new ImageViewerPopupView(this.context).setSingleSrcView(imageView, obj).setXPopupImageLoader(xPopupImageLoader);
            xPopupImageLoader2.popupInfo = this.popupInfo;
            return xPopupImageLoader2;
        }

        public InputConfirmPopupView asInputConfirm(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, OnInputConfirmListener onInputConfirmListener, OnCancelListener onCancelListener, int i7) {
            InputConfirmPopupView inputConfirmPopupView = new InputConfirmPopupView(this.context, i7);
            inputConfirmPopupView.setTitleContent(charSequence, charSequence2, charSequence4);
            inputConfirmPopupView.inputContent = charSequence3;
            inputConfirmPopupView.setListener(onInputConfirmListener, onCancelListener);
            inputConfirmPopupView.popupInfo = this.popupInfo;
            return inputConfirmPopupView;
        }

        public LoadingPopupView asLoading(CharSequence charSequence, int i7, LoadingPopupView.Style style) {
            LoadingPopupView style2 = new LoadingPopupView(this.context, i7).setTitle(charSequence).setStyle(style);
            style2.popupInfo = this.popupInfo;
            return style2;
        }

        public Builder atView(View view) {
            this.popupInfo.atView = view;
            return this;
        }

        public Builder autoDismiss(Boolean bool) {
            this.popupInfo.autoDismiss = bool;
            return this;
        }

        public Builder autoFocusEditText(boolean z6) {
            this.popupInfo.autoFocusEditText = z6;
            return this;
        }

        public Builder autoOpenSoftInput(Boolean bool) {
            this.popupInfo.autoOpenSoftInput = bool;
            return this;
        }

        public Builder borderRadius(float f7) {
            this.popupInfo.borderRadius = f7;
            return this;
        }

        public Builder customAnimator(PopupAnimator popupAnimator) {
            this.popupInfo.customAnimator = popupAnimator;
            return this;
        }

        public Builder customHostLifecycle(Lifecycle lifecycle) {
            this.popupInfo.hostLifecycle = lifecycle;
            return this;
        }

        public Builder dismissOnBackPressed(Boolean bool) {
            this.popupInfo.isDismissOnBackPressed = bool;
            return this;
        }

        public Builder dismissOnTouchOutside(Boolean bool) {
            this.popupInfo.isDismissOnTouchOutside = bool;
            return this;
        }

        public Builder enableDrag(boolean z6) {
            this.popupInfo.enableDrag = Boolean.valueOf(z6);
            return this;
        }

        public Builder enableShowWhenAppBackground(boolean z6) {
            this.popupInfo.enableShowWhenAppBackground = z6;
            return this;
        }

        public Builder hasBlurBg(boolean z6) {
            this.popupInfo.hasBlurBg = Boolean.valueOf(z6);
            return this;
        }

        public Builder hasNavigationBar(boolean z6) {
            this.popupInfo.hasNavigationBar = Boolean.valueOf(z6);
            return this;
        }

        public Builder hasShadowBg(Boolean bool) {
            this.popupInfo.hasShadowBg = bool;
            return this;
        }

        public Builder hasStatusBar(boolean z6) {
            this.popupInfo.hasStatusBar = Boolean.valueOf(z6);
            return this;
        }

        public Builder hasStatusBarShadow(boolean z6) {
            this.popupInfo.hasStatusBarShadow = Boolean.valueOf(z6);
            return this;
        }

        public Builder isCenterHorizontal(boolean z6) {
            this.popupInfo.isCenterHorizontal = z6;
            return this;
        }

        public Builder isClickThrough(boolean z6) {
            this.popupInfo.isClickThrough = z6;
            return this;
        }

        public Builder isCoverSoftInput(Boolean bool) {
            this.popupInfo.isCoverSoftInput = bool;
            return this;
        }

        public Builder isDarkTheme(boolean z6) {
            this.popupInfo.isDarkTheme = z6;
            return this;
        }

        public Builder isDestroyOnDismiss(boolean z6) {
            this.popupInfo.isDestroyOnDismiss = z6;
            return this;
        }

        public Builder isLightNavigationBar(boolean z6) {
            this.popupInfo.isLightNavigationBar = z6 ? 1 : -1;
            return this;
        }

        public Builder isLightStatusBar(boolean z6) {
            this.popupInfo.isLightStatusBar = z6 ? 1 : -1;
            return this;
        }

        public Builder isRequestFocus(boolean z6) {
            this.popupInfo.isRequestFocus = z6;
            return this;
        }

        public Builder isThreeDrag(boolean z6) {
            this.popupInfo.isThreeDrag = z6;
            return this;
        }

        public Builder isTouchThrough(boolean z6) {
            this.popupInfo.isTouchThrough = z6;
            return this;
        }

        public Builder isViewMode(boolean z6) {
            this.popupInfo.isViewMode = z6;
            return this;
        }

        public Builder keepScreenOn(boolean z6) {
            this.popupInfo.keepScreenOn = z6;
            return this;
        }

        public Builder maxHeight(int i7) {
            this.popupInfo.maxHeight = i7;
            return this;
        }

        public Builder maxWidth(int i7) {
            this.popupInfo.maxWidth = i7;
            return this;
        }

        public Builder moveUpToKeyboard(Boolean bool) {
            this.popupInfo.isMoveUpToKeyboard = bool;
            return this;
        }

        public Builder navigationBarColor(int i7) {
            this.popupInfo.navigationBarColor = i7;
            return this;
        }

        public Builder notDismissWhenTouchInView(View view) {
            PopupInfo popupInfo = this.popupInfo;
            if (popupInfo.notDismissWhenTouchInArea == null) {
                popupInfo.notDismissWhenTouchInArea = new ArrayList<>();
            }
            this.popupInfo.notDismissWhenTouchInArea.add(XPopupUtils.getViewRect(view));
            return this;
        }

        public Builder offsetX(int i7) {
            this.popupInfo.offsetX = i7;
            return this;
        }

        public Builder offsetY(int i7) {
            this.popupInfo.offsetY = i7;
            return this;
        }

        public Builder popupAnimation(PopupAnimation popupAnimation) {
            this.popupInfo.popupAnimation = popupAnimation;
            return this;
        }

        public Builder popupHeight(int i7) {
            this.popupInfo.popupHeight = i7;
            return this;
        }

        public Builder popupPosition(PopupPosition popupPosition) {
            this.popupInfo.popupPosition = popupPosition;
            return this;
        }

        public Builder popupWidth(int i7) {
            this.popupInfo.popupWidth = i7;
            return this;
        }

        public Builder positionByWindowCenter(boolean z6) {
            this.popupInfo.positionByWindowCenter = z6;
            return this;
        }

        public Builder setPopupCallback(XPopupCallback xPopupCallback) {
            this.popupInfo.xPopupCallback = xPopupCallback;
            return this;
        }

        public Builder shadowBgColor(int i7) {
            this.popupInfo.shadowBgColor = i7;
            return this;
        }

        public Builder statusBarBgColor(int i7) {
            this.popupInfo.statusBarBgColor = i7;
            return this;
        }

        public Builder watchView(View view) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.lxj.xpopup.XPopup.Builder.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getAction() != 0) {
                        return false;
                    }
                    Builder.this.popupInfo.touchPoint = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
                    return false;
                }
            });
            return this;
        }

        public ImageViewerPopupView asImageViewer(ImageView imageView, Object obj, boolean z6, int i7, int i8, int i9, boolean z7, int i10, XPopupImageLoader xPopupImageLoader, OnImageViewerLongPressListener onImageViewerLongPressListener) {
            ImageViewerPopupView longPressListener = new ImageViewerPopupView(this.context).setSingleSrcView(imageView, obj).isInfinite(z6).setPlaceholderColor(i7).setPlaceholderStrokeColor(i8).setPlaceholderRadius(i9).isShowSaveButton(z7).setBgColor(i10).setXPopupImageLoader(xPopupImageLoader).setLongPressListener(onImageViewerLongPressListener);
            longPressListener.popupInfo = this.popupInfo;
            return longPressListener;
        }

        public LoadingPopupView asLoading(CharSequence charSequence) {
            return asLoading(charSequence, 0, LoadingPopupView.Style.Spinner);
        }

        public AttachListPopupView asAttachList(String[] strArr, int[] iArr, OnSelectListener onSelectListener, int i7, int i8) {
            return asAttachList(strArr, iArr, onSelectListener, i7, i8, 17);
        }

        public BottomListPopupView asBottomList(CharSequence charSequence, String[] strArr, int[] iArr, int i7, OnSelectListener onSelectListener) {
            return asBottomList(charSequence, strArr, iArr, i7, onSelectListener, 0, 0);
        }

        public CenterListPopupView asCenterList(CharSequence charSequence, String[] strArr, int[] iArr, int i7, OnSelectListener onSelectListener) {
            return asCenterList(charSequence, strArr, iArr, i7, onSelectListener, 0, 0);
        }

        public InputConfirmPopupView asInputConfirm(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, OnInputConfirmListener onInputConfirmListener) {
            return asInputConfirm(charSequence, charSequence2, charSequence3, charSequence4, onInputConfirmListener, null, 0);
        }

        public LoadingPopupView asLoading(CharSequence charSequence, LoadingPopupView.Style style) {
            return asLoading(charSequence, 0, style);
        }

        public AttachListPopupView asAttachList(String[] strArr, int[] iArr, OnSelectListener onSelectListener) {
            return asAttachList(strArr, iArr, onSelectListener, 0, 0, 17);
        }

        public BottomListPopupView asBottomList(CharSequence charSequence, String[] strArr, OnSelectListener onSelectListener) {
            return asBottomList(charSequence, strArr, null, -1, onSelectListener);
        }

        public CenterListPopupView asCenterList(CharSequence charSequence, String[] strArr, OnSelectListener onSelectListener) {
            return asCenterList(charSequence, strArr, null, -1, onSelectListener);
        }

        public InputConfirmPopupView asInputConfirm(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, OnInputConfirmListener onInputConfirmListener) {
            return asInputConfirm(charSequence, charSequence2, null, charSequence3, onInputConfirmListener, null, 0);
        }

        public LoadingPopupView asLoading() {
            return asLoading(null);
        }

        public BottomListPopupView asBottomList(CharSequence charSequence, String[] strArr, int[] iArr, OnSelectListener onSelectListener) {
            return asBottomList(charSequence, strArr, iArr, -1, onSelectListener);
        }

        public CenterListPopupView asCenterList(CharSequence charSequence, String[] strArr, int[] iArr, OnSelectListener onSelectListener) {
            return asCenterList(charSequence, strArr, iArr, -1, onSelectListener);
        }

        public ConfirmPopupView asConfirm(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, OnConfirmListener onConfirmListener, OnCancelListener onCancelListener, boolean z6) {
            return asConfirm(charSequence, charSequence2, charSequence3, charSequence4, onConfirmListener, onCancelListener, z6, 0);
        }

        public InputConfirmPopupView asInputConfirm(CharSequence charSequence, CharSequence charSequence2, OnInputConfirmListener onInputConfirmListener) {
            return asInputConfirm(charSequence, charSequence2, null, null, onInputConfirmListener, null, 0);
        }

        public ConfirmPopupView asConfirm(CharSequence charSequence, CharSequence charSequence2, OnConfirmListener onConfirmListener, OnCancelListener onCancelListener) {
            return asConfirm(charSequence, charSequence2, null, null, onConfirmListener, onCancelListener, false, 0);
        }

        public ConfirmPopupView asConfirm(CharSequence charSequence, CharSequence charSequence2, OnConfirmListener onConfirmListener) {
            return asConfirm(charSequence, charSequence2, null, null, onConfirmListener, null, false, 0);
        }

        public ImageViewerPopupView asImageViewer(ImageView imageView, int i7, List<Object> list, OnSrcViewUpdateListener onSrcViewUpdateListener, XPopupImageLoader xPopupImageLoader) {
            return asImageViewer(imageView, i7, list, false, true, -1, -1, -1, true, Color.rgb(32, 36, 46), onSrcViewUpdateListener, xPopupImageLoader, null);
        }

        public ImageViewerPopupView asImageViewer(ImageView imageView, int i7, List<Object> list, boolean z6, boolean z7, int i8, int i9, int i10, boolean z8, int i11, OnSrcViewUpdateListener onSrcViewUpdateListener, XPopupImageLoader xPopupImageLoader, OnImageViewerLongPressListener onImageViewerLongPressListener) {
            ImageViewerPopupView longPressListener = new ImageViewerPopupView(this.context).setSrcView(imageView, i7).setImageUrls(list).isInfinite(z6).isShowPlaceholder(z7).setPlaceholderColor(i8).setPlaceholderStrokeColor(i9).setPlaceholderRadius(i10).isShowSaveButton(z8).setBgColor(i11).setSrcViewUpdateListener(onSrcViewUpdateListener).setXPopupImageLoader(xPopupImageLoader).setLongPressListener(onImageViewerLongPressListener);
            longPressListener.popupInfo = this.popupInfo;
            return longPressListener;
        }
    }
}
