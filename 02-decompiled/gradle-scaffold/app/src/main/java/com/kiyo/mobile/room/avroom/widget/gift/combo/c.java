package com.kiyo.mobile.room.avroom.widget.gift.combo;

import com.tongdaxing.xchat_core.bean.gift.ComboGiftVoInfo;
import com.tongdaxing.xchat_core.pools.SimplePool;

// Source file: SourceFile
public final class c extends com.tongdaxing.xchat_core.pools.SimplePool {
    public c() {
        super(8);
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
            if ((v3[0] instanceof ComboGiftVoInfo) != 0) {
            } else {
            }
            if (0 != 0) {
                0.clear();
            }
            Object[] v3 = this.getMPool();
            v3[0] = 0;
            // loop back -> :goto_14
        }
        this.setMPoolSize(0);
    }

}