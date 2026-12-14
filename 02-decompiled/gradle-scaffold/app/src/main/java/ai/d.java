package ai;

import vh.l;

public final /* synthetic */ class d implements l {
    public final /* synthetic */ e a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ d(e eVar, Runnable runnable) {
        this.a = eVar;
        this.b = runnable;
    }

    public final Object invoke(Object obj) {
        return e.n1(this.a, this.b, (Throwable) obj);
    }
}