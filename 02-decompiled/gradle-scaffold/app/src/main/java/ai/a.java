package ai;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.internal.p;

public final class a implements p {
    @Override // kotlinx.coroutines.internal.p
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.p
    public c2 b(List list) throws IllegalStateException {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            throw new IllegalStateException("The main looper is not available");
        }
        String str = null;
        return new e(g.a(mainLooper, true), str, 2, str);
    }

    @Override // kotlinx.coroutines.internal.p
    public int c() {
        return 1073741823;
    }
}