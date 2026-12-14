package com.lxj.xpopup.core;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.PopupAnimator;
import com.lxj.xpopup.animator.ScaleAlphaAnimator;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BubbleLayout;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BubbleAttachPopupView extends BasePopupView {
    protected BubbleLayout bubbleContainer;
    float centerY;
    protected int defaultOffsetX;
    protected int defaultOffsetY;
    public boolean isShowLeft;
    public boolean isShowUp;
    float maxY;
    int overflow;
    float translationX;
    float translationY;

    public BubbleAttachPopupView(@NonNull Context context) {
        super(context);
        this.defaultOffsetY = 0;
        this.defaultOffsetX = 0;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        this.maxY = XPopupUtils.getAppHeight(getContext());
        this.overflow = XPopupUtils.dp2px(getContext(), 10.0f);
        this.centerY = 0.0f;
        this.bubbleContainer = (BubbleLayout) findViewById(R.id.bubbleContainer);
    }

    protected void addInnerContent() {
        this.bubbleContainer.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.bubbleContainer, false));
    }

    public void doAttach() {
        int screenHeight;
        int i7;
        float screenHeight2;
        int i8;
        this.maxY = XPopupUtils.getAppHeight(getContext()) - this.overflow;
        final boolean zIsLayoutRtl = XPopupUtils.isLayoutRtl(getContext());
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo.touchPoint == null) {
            final Rect atViewRect = popupInfo.getAtViewRect();
            int i9 = (atViewRect.left + atViewRect.right) / 2;
            boolean z6 = ((float) (atViewRect.bottom + getPopupContentView().getMeasuredHeight())) > this.maxY;
            this.centerY = (atViewRect.top + atViewRect.bottom) / 2.0f;
            if (z6) {
                this.isShowUp = true;
            } else {
                this.isShowUp = false;
            }
            this.isShowLeft = i9 < XPopupUtils.getAppWidth(getContext()) / 2;
            ViewGroup.LayoutParams layoutParams = getPopupContentView().getLayoutParams();
            if (isShowUpToTarget()) {
                screenHeight = atViewRect.top - XPopupUtils.getStatusBarHeight();
                i7 = this.overflow;
            } else {
                screenHeight = XPopupUtils.getScreenHeight(getContext()) - atViewRect.bottom;
                i7 = this.overflow;
            }
            int i10 = screenHeight - i7;
            int appWidth = (this.isShowLeft ? XPopupUtils.getAppWidth(getContext()) - atViewRect.left : atViewRect.right) - this.overflow;
            if (getPopupContentView().getMeasuredHeight() > i10) {
                layoutParams.height = i10;
            }
            if (getPopupContentView().getMeasuredWidth() > appWidth) {
                layoutParams.width = appWidth;
            }
            getPopupContentView().setLayoutParams(layoutParams);
            getPopupContentView().post(new Runnable() { // from class: com.lxj.xpopup.core.BubbleAttachPopupView.3
                @Override // java.lang.Runnable
                public void run() {
                    int measuredWidth;
                    int i11;
                    BubbleAttachPopupView bubbleAttachPopupView = BubbleAttachPopupView.this;
                    if (bubbleAttachPopupView.popupInfo == null) {
                        return;
                    }
                    if (zIsLayoutRtl) {
                        bubbleAttachPopupView.translationX = -(bubbleAttachPopupView.isShowLeft ? ((XPopupUtils.getAppWidth(bubbleAttachPopupView.getContext()) - atViewRect.left) - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth()) - BubbleAttachPopupView.this.defaultOffsetX : (XPopupUtils.getAppWidth(bubbleAttachPopupView.getContext()) - atViewRect.right) + BubbleAttachPopupView.this.defaultOffsetX);
                    } else {
                        if (bubbleAttachPopupView.isShowLeft) {
                            measuredWidth = atViewRect.left;
                            i11 = bubbleAttachPopupView.defaultOffsetX;
                        } else {
                            measuredWidth = atViewRect.right - bubbleAttachPopupView.getPopupContentView().getMeasuredWidth();
                            i11 = BubbleAttachPopupView.this.defaultOffsetX;
                        }
                        bubbleAttachPopupView.translationX = measuredWidth + i11;
                    }
                    BubbleAttachPopupView bubbleAttachPopupView2 = BubbleAttachPopupView.this;
                    if (bubbleAttachPopupView2.popupInfo.isCenterHorizontal) {
                        if (bubbleAttachPopupView2.isShowLeft) {
                            if (zIsLayoutRtl) {
                                bubbleAttachPopupView2.translationX -= (atViewRect.width() - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                            } else {
                                bubbleAttachPopupView2.translationX += (atViewRect.width() - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                            }
                        } else if (zIsLayoutRtl) {
                            bubbleAttachPopupView2.translationX += (atViewRect.width() - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                        } else {
                            bubbleAttachPopupView2.translationX -= (atViewRect.width() - BubbleAttachPopupView.this.getPopupContentView().getMeasuredWidth()) / 2.0f;
                        }
                    }
                    if (BubbleAttachPopupView.this.isShowUpToTarget()) {
                        BubbleAttachPopupView bubbleAttachPopupView3 = BubbleAttachPopupView.this;
                        bubbleAttachPopupView3.translationY = (atViewRect.top - bubbleAttachPopupView3.getPopupContentView().getMeasuredHeight()) - BubbleAttachPopupView.this.defaultOffsetY;
                    } else {
                        BubbleAttachPopupView bubbleAttachPopupView4 = BubbleAttachPopupView.this;
                        bubbleAttachPopupView4.translationY = atViewRect.bottom + bubbleAttachPopupView4.defaultOffsetY;
                    }
                    if (BubbleAttachPopupView.this.isShowUpToTarget()) {
                        BubbleAttachPopupView.this.bubbleContainer.setLook(BubbleLayout.Look.BOTTOM);
                    } else {
                        BubbleAttachPopupView.this.bubbleContainer.setLook(BubbleLayout.Look.TOP);
                    }
                    BubbleAttachPopupView bubbleAttachPopupView5 = BubbleAttachPopupView.this;
                    if (bubbleAttachPopupView5.popupInfo.isCenterHorizontal) {
                        bubbleAttachPopupView5.bubbleContainer.setLookPositionCenter(true);
                    } else {
                        BubbleLayout bubbleLayout = bubbleAttachPopupView5.bubbleContainer;
                        Rect rect = atViewRect;
                        int iWidth = rect.left + (rect.width() / 2);
                        BubbleAttachPopupView bubbleAttachPopupView6 = BubbleAttachPopupView.this;
                        bubbleLayout.setLookPosition((int) ((iWidth - (bubbleAttachPopupView6.bubbleContainer.mLookWidth / 2)) - bubbleAttachPopupView6.translationX));
                    }
                    BubbleAttachPopupView.this.bubbleContainer.invalidate();
                    BubbleAttachPopupView bubbleAttachPopupView7 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView7.translationX -= bubbleAttachPopupView7.getActivityContentLeft();
                    BubbleAttachPopupView.this.getPopupContentView().setTranslationX(BubbleAttachPopupView.this.translationX);
                    BubbleAttachPopupView.this.getPopupContentView().setTranslationY(BubbleAttachPopupView.this.translationY);
                    BubbleAttachPopupView.this.initAndStartAnimation();
                }
            });
            return;
        }
        PointF pointF = XPopup.longClickPoint;
        if (pointF != null) {
            popupInfo.touchPoint = pointF;
        }
        float f7 = popupInfo.touchPoint.y;
        this.centerY = f7;
        if (f7 + getPopupContentView().getMeasuredHeight() > this.maxY) {
            this.isShowUp = this.popupInfo.touchPoint.y > ((float) (XPopupUtils.getScreenHeight(getContext()) / 2));
        } else {
            this.isShowUp = false;
        }
        this.isShowLeft = this.popupInfo.touchPoint.x < ((float) (XPopupUtils.getAppWidth(getContext()) / 2));
        ViewGroup.LayoutParams layoutParams2 = getPopupContentView().getLayoutParams();
        if (isShowUpToTarget()) {
            screenHeight2 = this.popupInfo.touchPoint.y - XPopupUtils.getStatusBarHeight();
            i8 = this.overflow;
        } else {
            screenHeight2 = XPopupUtils.getScreenHeight(getContext()) - this.popupInfo.touchPoint.y;
            i8 = this.overflow;
        }
        int i11 = (int) (screenHeight2 - i8);
        int appWidth2 = (int) ((this.isShowLeft ? XPopupUtils.getAppWidth(getContext()) - this.popupInfo.touchPoint.x : this.popupInfo.touchPoint.x) - this.overflow);
        if (getPopupContentView().getMeasuredHeight() > i11) {
            layoutParams2.height = i11;
        }
        if (getPopupContentView().getMeasuredWidth() > appWidth2) {
            layoutParams2.width = appWidth2;
        }
        getPopupContentView().setLayoutParams(layoutParams2);
        getPopupContentView().post(new Runnable() { // from class: com.lxj.xpopup.core.BubbleAttachPopupView.2
            @Override // java.lang.Runnable
            public void run() {
                float measuredWidth;
                BubbleAttachPopupView bubbleAttachPopupView = BubbleAttachPopupView.this;
                PopupInfo popupInfo2 = bubbleAttachPopupView.popupInfo;
                if (popupInfo2 == null) {
                    return;
                }
                if (zIsLayoutRtl) {
                    if (bubbleAttachPopupView.isShowLeft) {
                        float appWidth3 = XPopupUtils.getAppWidth(bubbleAttachPopupView.getContext());
                        BubbleAttachPopupView bubbleAttachPopupView2 = BubbleAttachPopupView.this;
                        measuredWidth = ((appWidth3 - bubbleAttachPopupView2.popupInfo.touchPoint.x) - bubbleAttachPopupView2.getPopupContentView().getMeasuredWidth()) - BubbleAttachPopupView.this.defaultOffsetX;
                    } else {
                        float appWidth4 = XPopupUtils.getAppWidth(bubbleAttachPopupView.getContext());
                        BubbleAttachPopupView bubbleAttachPopupView3 = BubbleAttachPopupView.this;
                        measuredWidth = (appWidth4 - bubbleAttachPopupView3.popupInfo.touchPoint.x) + bubbleAttachPopupView3.defaultOffsetX;
                    }
                    bubbleAttachPopupView.translationX = -measuredWidth;
                } else {
                    boolean z7 = bubbleAttachPopupView.isShowLeft;
                    float f8 = popupInfo2.touchPoint.x;
                    bubbleAttachPopupView.translationX = z7 ? f8 + bubbleAttachPopupView.defaultOffsetX : (f8 - bubbleAttachPopupView.getPopupContentView().getMeasuredWidth()) - BubbleAttachPopupView.this.defaultOffsetX;
                }
                BubbleAttachPopupView bubbleAttachPopupView4 = BubbleAttachPopupView.this;
                if (bubbleAttachPopupView4.popupInfo.isCenterHorizontal) {
                    if (bubbleAttachPopupView4.isShowLeft) {
                        if (zIsLayoutRtl) {
                            bubbleAttachPopupView4.translationX += bubbleAttachPopupView4.getPopupContentView().getMeasuredWidth() / 2.0f;
                        } else {
                            bubbleAttachPopupView4.translationX -= bubbleAttachPopupView4.getPopupContentView().getMeasuredWidth() / 2.0f;
                        }
                    } else if (zIsLayoutRtl) {
                        bubbleAttachPopupView4.translationX -= bubbleAttachPopupView4.getPopupContentView().getMeasuredWidth() / 2.0f;
                    } else {
                        bubbleAttachPopupView4.translationX += bubbleAttachPopupView4.getPopupContentView().getMeasuredWidth() / 2.0f;
                    }
                }
                if (BubbleAttachPopupView.this.isShowUpToTarget()) {
                    BubbleAttachPopupView bubbleAttachPopupView5 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView5.translationY = (bubbleAttachPopupView5.popupInfo.touchPoint.y - bubbleAttachPopupView5.getPopupContentView().getMeasuredHeight()) - BubbleAttachPopupView.this.defaultOffsetY;
                } else {
                    BubbleAttachPopupView bubbleAttachPopupView6 = BubbleAttachPopupView.this;
                    bubbleAttachPopupView6.translationY = bubbleAttachPopupView6.popupInfo.touchPoint.y + bubbleAttachPopupView6.defaultOffsetY;
                }
                if (BubbleAttachPopupView.this.isShowUpToTarget()) {
                    BubbleAttachPopupView.this.bubbleContainer.setLook(BubbleLayout.Look.BOTTOM);
                } else {
                    BubbleAttachPopupView.this.bubbleContainer.setLook(BubbleLayout.Look.TOP);
                }
                BubbleAttachPopupView bubbleAttachPopupView7 = BubbleAttachPopupView.this;
                if (bubbleAttachPopupView7.popupInfo.isCenterHorizontal) {
                    bubbleAttachPopupView7.bubbleContainer.setLookPositionCenter(true);
                } else if (bubbleAttachPopupView7.isShowLeft) {
                    bubbleAttachPopupView7.bubbleContainer.setLookPosition(XPopupUtils.dp2px(bubbleAttachPopupView7.getContext(), 1.0f));
                } else {
                    BubbleLayout bubbleLayout = bubbleAttachPopupView7.bubbleContainer;
                    bubbleLayout.setLookPosition(bubbleLayout.getMeasuredWidth() - XPopupUtils.dp2px(BubbleAttachPopupView.this.getContext(), 1.0f));
                }
                BubbleAttachPopupView.this.bubbleContainer.invalidate();
                BubbleAttachPopupView bubbleAttachPopupView8 = BubbleAttachPopupView.this;
                bubbleAttachPopupView8.translationX -= bubbleAttachPopupView8.getActivityContentLeft();
                BubbleAttachPopupView.this.getPopupContentView().setTranslationX(BubbleAttachPopupView.this.translationX);
                BubbleAttachPopupView.this.getPopupContentView().setTranslationY(BubbleAttachPopupView.this.translationY);
                BubbleAttachPopupView.this.initAndStartAnimation();
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected final int getInnerLayoutId() {
        return R.layout._xpopup_bubble_attach_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected PopupAnimator getPopupAnimator() {
        return new ScaleAlphaAnimator(getPopupContentView(), getAnimationDuration(), PopupAnimation.ScaleAlphaFromCenter);
    }

    protected void initAndStartAnimation() {
        initAnimator();
        doShowAnimation();
        doAfterShow();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected void initPopupContent() {
        super.initPopupContent();
        if (this.bubbleContainer.getChildCount() == 0) {
            addInnerContent();
        }
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo.atView == null && popupInfo.touchPoint == null) {
            throw new IllegalArgumentException("atView() or watchView() must be called for BubbleAttachPopupView before show()！");
        }
        this.bubbleContainer.setElevation(XPopupUtils.dp2px(getContext(), 10.0f));
        this.bubbleContainer.setShadowRadius(XPopupUtils.dp2px(getContext(), 0.0f));
        PopupInfo popupInfo2 = this.popupInfo;
        this.defaultOffsetY = popupInfo2.offsetY;
        this.defaultOffsetX = popupInfo2.offsetX;
        XPopupUtils.applyPopupSize((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), getPopupWidth(), getPopupHeight(), new Runnable() { // from class: com.lxj.xpopup.core.BubbleAttachPopupView.1
            @Override // java.lang.Runnable
            public void run() {
                BubbleAttachPopupView.this.doAttach();
            }
        });
    }

    protected boolean isShowUpToTarget() {
        PopupInfo popupInfo = this.popupInfo;
        if (popupInfo.positionByWindowCenter) {
            return this.centerY > ((float) (XPopupUtils.getAppHeight(getContext()) / 2));
        }
        return (this.isShowUp || popupInfo.popupPosition == PopupPosition.Top) && popupInfo.popupPosition != PopupPosition.Bottom;
    }

    public BubbleAttachPopupView setArrowHeight(int i7) {
        this.bubbleContainer.setLookLength(i7);
        this.bubbleContainer.invalidate();
        return this;
    }

    public BubbleAttachPopupView setArrowRadius(int i7) {
        this.bubbleContainer.setArrowRadius(i7);
        this.bubbleContainer.invalidate();
        return this;
    }

    public BubbleAttachPopupView setArrowWidth(int i7) {
        this.bubbleContainer.setLookWidth(i7);
        this.bubbleContainer.invalidate();
        return this;
    }

    public BubbleAttachPopupView setBubbleBgColor(int i7) {
        this.bubbleContainer.setBubbleColor(i7);
        this.bubbleContainer.invalidate();
        return this;
    }

    public BubbleAttachPopupView setBubbleRadius(int i7) {
        this.bubbleContainer.setBubbleRadius(i7);
        this.bubbleContainer.invalidate();
        return this;
    }

    public BubbleAttachPopupView setBubbleShadowColor(int i7) {
        this.bubbleContainer.setShadowColor(i7);
        this.bubbleContainer.invalidate();
        return this;
    }

    public BubbleAttachPopupView setBubbleShadowSize(int i7) {
        this.bubbleContainer.setShadowRadius(i7);
        this.bubbleContainer.invalidate();
        return this;
    }
}
