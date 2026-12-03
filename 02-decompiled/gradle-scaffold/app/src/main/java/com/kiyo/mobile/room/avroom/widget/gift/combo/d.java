package com.kiyo.mobile.room.avroom.widget.gift.combo;

import android.view.View;
import android.view.ViewParent;
import com.tongdaxing.xchat_core.pools.SimplePool;

// Source file: SourceFile
public final class d extends com.tongdaxing.xchat_core.pools.SimplePool {
    public d() {
        super(8);
    }

    public com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView a() {
        int v0 = this.getMPoolSize();
        if (v0 > 0) {
            int v0 = this.getMPoolSize();
            if (0 < v0) {
                Object[] v3 = this.getMPool();
                if ((v3[0] instanceof ComboGiftItemView) != 0) {
                } else {
                }
                if (0 == 0) {
                } else {
                    ViewParent v4 = 0.getParent();
                    if (v4 != 0) {
                        // loop back -> :goto_c
                    }
                    Object[] v0 = this.getMPool();
                    v0[(0 + 1)] = 0;
                    int v0 = this.getMPoolSize();
                    this.setMPoolSize((v0 + -1));
                    return 0;
                    return 0;
                }
            }
        }
    }

    public Object acquire() {
        ComboGiftItemView v0 = this.a();
        return v0;
    }

    public boolean b(com.kiyo.mobile.room.avroom.widget.gift.combo.ComboGiftItemView p0) {
        boolean v0 = this.isInPool(p0);
        if ((v0 ^ 1) != 0) {
            int v0 = this.getMPoolSize();
            Object[] v2 = this.getMPool();
            if (v0 < v2.length) {
                Object[] v0 = this.getMPool();
                if (0 < v0.length) {
                    Object[] v4 = this.getMPool();
                    if (v4[0] == 0) {
                        Object[] v0 = this.getMPool();
                        v0[0] = p0;
                        int p0 = this.getMPoolSize();
                        this.setMPoolSize((p0 + 1));
                        return 1;
                    }
                    // loop back -> :goto_1a
                }
            }
            return 0;
        }
        String v0 = "Already in the pool!".toString();
        IllegalStateException p0 = new IllegalStateException(v0);
        throw p0;
    }

    public void clear() {
        Object[] v0 = this.getMPool();
        if (v0.length == 0) {
        } else {
        }
        if (0 != 0) {
            return;
        }
        Object[] v0 = this.getMPool();
        if (0 < v0.length) {
            Object[] v3 = this.getMPool();
            if ((v3[0] instanceof ComboGiftItemView) != 0) {
            } else {
            }
            if (0 != 0) {
                0.q();
            }
            Object[] v3 = this.getMPool();
            v3[0] = 0;
            // loop back -> :goto_14
        }
        this.setMPoolSize(0);
    }

    public boolean release(Object p0) {
        boolean p0 = this.b(((ComboGiftItemView) p0));
        return p0;
    }

}