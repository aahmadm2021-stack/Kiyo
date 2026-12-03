package com.kiyo.mobile.ui.message.fragment;

import com.netease.nimlib.sdk.msg.model.RecentContact;

// Source file: SourceFile
public final class e implements java.util.Comparator {
    public e() {
        super();
    }

    public final int compare(Object p0, Object p1) {
        int p0 = MessageListFragment.S3(((RecentContact) p0), ((RecentContact) p1));
        return p0;
    }

}