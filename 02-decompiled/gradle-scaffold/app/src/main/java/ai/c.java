package ai;

import kotlinx.coroutines.b1;

public final /* synthetic */ class c implements b1 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ c(e eVar, Runnable runnable) {
        this.a = eVar;
        this.b = runnable;
    }

    public final void dispose() {
        e.m1(this.a, this.b);
    }
}