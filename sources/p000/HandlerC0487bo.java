package p000;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: renamed from: bo */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0487bo extends pm2 {
    @Override // p000.pm2, android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", vc4.m10663p(i, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i).length() + 34)), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).m2037d(Status.f2422w);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first != null) {
            xh2.m11303i();
            return;
        }
        try {
            throw null;
        } catch (RuntimeException e) {
            mw0 mw0Var = BasePendingResult.f2428l;
            throw e;
        }
    }
}
