package com.onesignal;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.m0;
import androidx.customview.widget.c;

// Source file: SourceFile
class DraggableRelativeLayout extends android.widget.RelativeLayout {
    private static final int EXTRA_PX_DISMISS;
    private static final int MARGIN_PX_SIZE;
    private boolean dismissing;
    private boolean draggingDisabled;
    private androidx.customview.widget.c mDragHelper;
    private com.onesignal.DraggableRelativeLayout$DraggableListener mListener;
    private com.onesignal.DraggableRelativeLayout$Params params;

    static {
        int v0 = OSViewUtils.dpToPx(28);
        DraggableRelativeLayout.MARGIN_PX_SIZE = v0;
        int v0 = OSViewUtils.dpToPx(64);
        DraggableRelativeLayout.EXTRA_PX_DISMISS = v0;
    }

    public DraggableRelativeLayout(android.content.Context p0) {
        super(p0);
        this.setClipChildren(0);
        this.createDragHelper();
    }

    static com.onesignal.DraggableRelativeLayout$Params access$300(com.onesignal.DraggableRelativeLayout p0) {
        return p0.params;
    }

    static com.onesignal.DraggableRelativeLayout$DraggableListener access$400(com.onesignal.DraggableRelativeLayout p0) {
        return p0.mListener;
    }

    static boolean access$500(com.onesignal.DraggableRelativeLayout p0) {
        return p0.dismissing;
    }

    static boolean access$502(com.onesignal.DraggableRelativeLayout p0, boolean p1) {
        p0.dismissing = p1;
        return p1;
    }

    static androidx.customview.widget.c access$600(com.onesignal.DraggableRelativeLayout p0) {
        return p0.mDragHelper;
    }

    private void createDragHelper() {
        DraggableRelativeLayout$1 v0 = new DraggableRelativeLayout$1(this);
        c v0 = c.l(this, 1065353216, v0);
        this.mDragHelper = v0;
    }

    public void computeScroll() {
        this.computeScroll();
        boolean v0 = this.mDragHelper.k(1);
        if (v0 != 0) {
            m0.g0(this);
        }
    }

    public void dismiss() {
        this.dismissing = 1;
        int v1 = this.getLeft();
        int v2 = DraggableRelativeLayout$Params.access$000(this.params);
        this.mDragHelper.I(this, v1, v2);
        m0.g0(this);
    }

    public boolean onInterceptTouchEvent(android.view.MotionEvent p0) {
        if (this.dismissing != 0) {
            return 1;
        }
        int v0 = 1.getAction();
        if (v0 != 0) {
            if (v0 != 5) {
            } else {
                if (this.mListener != 0) {
                    this.mListener.onDragEnd();
                }
            }
            this.mDragHelper.A(1);
            return 0;
        }
    }

    void setListener(com.onesignal.DraggableRelativeLayout$DraggableListener p0) {
        this.mListener = p0;
    }

    void setParams(com.onesignal.DraggableRelativeLayout$Params p0) {
        this.params = p0;
        Resources v1 = Resources.getSystem();
        DisplayMetrics v1 = v1.getDisplayMetrics();
        DraggableRelativeLayout$Params.access$002(p0, (((p0.messageHeight + p0.posY) + ((v1.heightPixels - p0.messageHeight) - p0.posY)) + DraggableRelativeLayout.EXTRA_PX_DISMISS));
        int v0 = OSViewUtils.dpToPx(3000);
        DraggableRelativeLayout$Params.access$102(p0, v0);
        if (p0.dragDirection == 0) {
            DraggableRelativeLayout$Params.access$002(p0, ((-p0.messageHeight) - DraggableRelativeLayout.MARGIN_PX_SIZE));
            int v0 = DraggableRelativeLayout$Params.access$100(p0);
            DraggableRelativeLayout$Params.access$102(p0, (-v0));
            int v0 = DraggableRelativeLayout$Params.access$000(p0);
            DraggableRelativeLayout$Params.access$202(p0, (v0 / 3));
        } else {
            DraggableRelativeLayout$Params.access$202(p0, ((p0.messageHeight / 3) + (p0.maxYPos * 2)));
        }
    }

    // === Inner / Anonymous Class: DraggableRelativeLayout$1 ===
    // Source file: SourceFile
    class DraggableRelativeLayout$1 extends androidx.customview.widget.c$c {
        private int lastYPos;
        final com.onesignal.DraggableRelativeLayout this$0;

        DraggableRelativeLayout$1(com.onesignal.DraggableRelativeLayout p0) {
            this.this$0 = p0;
            super();
        }

        public int clampViewPositionHorizontal(android.view.View p0, int p1, int p2) {
            DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
            return p0.maxXPos;
        }

        public int clampViewPositionVertical(android.view.View p0, int p1, int p2) {
            DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
            if (p0.draggingDisabled != 0) {
                DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                return p0.maxYPos;
            }
            this.lastYPos = p1;
            DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
            if (p0.dragDirection == 1) {
                DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                if (p1 >= p0.dragThresholdY) {
                    DraggableRelativeLayout$DraggableListener p0 = DraggableRelativeLayout.access$400(this.this$0);
                    if (p0 != 0) {
                        DraggableRelativeLayout$DraggableListener p0 = DraggableRelativeLayout.access$400(this.this$0);
                        p0.onDragStart();
                    }
                }
                DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                if (p1 < p0.maxYPos) {
                    DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                    return p0.maxYPos;
                    DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                    if (p1 <= p0.dragThresholdY) {
                        DraggableRelativeLayout$DraggableListener p0 = DraggableRelativeLayout.access$400(this.this$0);
                        if (p0 != 0) {
                            DraggableRelativeLayout$DraggableListener p0 = DraggableRelativeLayout.access$400(this.this$0);
                            p0.onDragStart();
                        }
                    }
                    DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                    if (p1 > p0.maxYPos) {
                        DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                        return p0.maxYPos;
                    }
                }
                return p1;
            }
        }

        public void onViewReleased(android.view.View p0, float p1, float p2) {
            DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
            boolean p1 = DraggableRelativeLayout.access$500(this.this$0);
            if (p1 == 0) {
                DraggableRelativeLayout$Params p1 = DraggableRelativeLayout.access$300(this.this$0);
                if (p1.dragDirection == 1) {
                    DraggableRelativeLayout$Params v1 = DraggableRelativeLayout.access$300(this.this$0);
                    int v1 = DraggableRelativeLayout$Params.access$200(v1);
                    if (this.lastYPos <= v1) {
                        DraggableRelativeLayout$Params p1 = DraggableRelativeLayout.access$300(this.this$0);
                        int p1 = DraggableRelativeLayout$Params.access$100(p1);
                        if (Double.compare(p2, ((float) p1)) > 0) {
                            DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                            int p0 = DraggableRelativeLayout$Params.access$000(p0);
                            DraggableRelativeLayout.access$502(this.this$0, 1);
                            DraggableRelativeLayout$DraggableListener p1 = DraggableRelativeLayout.access$400(this.this$0);
                            if (p1 != 0) {
                                DraggableRelativeLayout$DraggableListener p1 = DraggableRelativeLayout.access$400(this.this$0);
                                p1.onDismiss();
                                DraggableRelativeLayout$Params v1 = DraggableRelativeLayout.access$300(this.this$0);
                                int v1 = DraggableRelativeLayout$Params.access$200(v1);
                                if (this.lastYPos >= v1) {
                                    DraggableRelativeLayout$Params p1 = DraggableRelativeLayout.access$300(this.this$0);
                                    int p1 = DraggableRelativeLayout$Params.access$100(p1);
                                    if (Double.compare(p2, ((float) p1)) < 0) {
                                    DraggableRelativeLayout$Params p0 = DraggableRelativeLayout.access$300(this.this$0);
                                    int p0 = DraggableRelativeLayout$Params.access$000(p0);
                                    DraggableRelativeLayout.access$502(this.this$0, 1);
                                    DraggableRelativeLayout$DraggableListener p1 = DraggableRelativeLayout.access$400(this.this$0);
                                    if (p1 != 0) {
                                    DraggableRelativeLayout$DraggableListener p1 = DraggableRelativeLayout.access$400(this.this$0);
                                    p1.onDismiss();
                                    }
                                    }
                                    c p1 = DraggableRelativeLayout.access$600(this.this$0);
                                    DraggableRelativeLayout$Params p2 = DraggableRelativeLayout.access$300(this.this$0);
                                    boolean p0 = p1.G(p2.maxXPos, p0);
                                    if (p0 != 0) {
                                    m0.g0(this.this$0);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean tryCaptureView(android.view.View p0, int p1) {
            return 1;
        }

    }

    // === Inner / Anonymous Class: DraggableRelativeLayout$DraggableListener ===
    // Source file: SourceFile
    abstract interface DraggableRelativeLayout$DraggableListener {
        public abstract void onDismiss();

        public abstract void onDragEnd();

        public abstract void onDragStart();

    }

    // === Inner / Anonymous Class: DraggableRelativeLayout$Params ===
    // Source file: SourceFile
    class DraggableRelativeLayout$Params {
        static final int DRAGGABLE_DIRECTION_DOWN;
        static final int DRAGGABLE_DIRECTION_UP;
        private int dismissingYPos;
        private int dismissingYVelocity;
        int dragDirection;
        int dragThresholdY;
        boolean draggingDisabled;
        int height;
        int maxXPos;
        int maxYPos;
        int messageHeight;
        private int offScreenYPos;
        int posY;

        DraggableRelativeLayout$Params() {
            super();
        }

        static int access$000(com.onesignal.DraggableRelativeLayout$Params p0) {
            return p0.offScreenYPos;
        }

        static int access$002(com.onesignal.DraggableRelativeLayout$Params p0, int p1) {
            p0.offScreenYPos = p1;
            return p1;
        }

        static int access$100(com.onesignal.DraggableRelativeLayout$Params p0) {
            return p0.dismissingYVelocity;
        }

        static int access$102(com.onesignal.DraggableRelativeLayout$Params p0, int p1) {
            p0.dismissingYVelocity = p1;
            return p1;
        }

        static int access$200(com.onesignal.DraggableRelativeLayout$Params p0) {
            return p0.dismissingYPos;
        }

        static int access$202(com.onesignal.DraggableRelativeLayout$Params p0, int p1) {
            p0.dismissingYPos = p1;
            return p1;
        }

    }
}
