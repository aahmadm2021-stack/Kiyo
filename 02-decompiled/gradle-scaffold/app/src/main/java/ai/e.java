package ai;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.i;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.r;
import kotlin.q;
import kotlin.ranges.n;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.m;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.x1;
import kotlinx.coroutines.z0;

public final class e extends f implements u0 {

    private final Handler f٣٠٨b;

    private final String f٣٠٩c;
    private final boolean d;

    private final e f٣١٠e;

    private e(Handler handler, String str, boolean z5) {
        super(null);
        this.f٣٠٨b = handler;
        this.f٣٠٩c = str;
        this.d = z5;
        this.f٣١٠e = z5 ? this : new e(handler, str, true);
    }

    private final void o1(i iVar, Runnable runnable) {
        x1.c(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        z0.b().K0(iVar, runnable);
    }

    public static final void q1(e eVar, Runnable runnable) {
        eVar.f٣٠٨b.removeCallbacks(runnable);
    }

    public static final q r1(e eVar, Runnable runnable, Throwable th) {
        eVar.f٣٠٨b.removeCallbacks(runnable);
        return q.f٦٧١٤a;
    }

    @Override // kotlinx.coroutines.i0
    public void K0(i iVar, Runnable runnable) {
        if (this.f٣٠٨b.post(runnable)) {
            return;
        }
        o1(iVar, runnable);
    }

    @Override // kotlinx.coroutines.u0
    public b1 Q(long j6, Runnable runnable, i iVar) {
        if (this.f٣٠٨b.postDelayed(runnable, n.h(j6, 4611686018427387903L))) {
            return new c(this, runnable);
        }
        o1(iVar, runnable);
        return f2.f٦٧٨٤a;
    }

    @Override // kotlinx.coroutines.i0
    public boolean T0(i iVar) {
        return (this.d && r.c(Looper.myLooper(), this.f٣٠٨b.getLooper())) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f٣٠٨b == this.f٣٠٨b && eVar.d == this.d;
    }

    public int hashCode() {
        return System.identityHashCode(this.f٣٠٨b) ^ (this.d ? 1231 : 1237);
    }

    @Override // ai.f
    public e l1() {
        return this.f٣١٠e;
    }

    @Override // kotlinx.coroutines.i0
    public String toString() {
        String strK1 = k1();
        if (strK1 != null) {
            return strK1;
        }
        String string = this.f٣٠٩c;
        if (string == null) {
            string = this.f٣٠٨b.toString();
        }
        if (!this.d) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // kotlinx.coroutines.u0
    public void w(long j6, m mVar) {
        a aVar = new a(mVar, this);
        if (this.f٣٠٨b.postDelayed(aVar, n.h(j6, 4611686018427387903L))) {
            mVar.x(new d(this, aVar));
        } else {
            o1(mVar.getContext(), aVar);
        }
    }

    public /* synthetic */ e(Handler handler, String str, int i, k kVar) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public e(Handler handler, String str) {
        this(handler, str, false);
    }
}