package ai;

import kotlin.q;
import kotlinx.coroutines.m;

public final class e$a implements Runnable {
    final /* synthetic */ m a;
    final /* synthetic */ e b;

    public e$a(m mVar, e eVar) {
        this.a = mVar;
        this.b = eVar;
    }

    public final void run() {
        this.a.s(this.b, q.a);
    }
}