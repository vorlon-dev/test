package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.Collections;
import java.util.List;
import p000.bx4;
import p000.ix4;
import p000.lx4;
import p000.r53;
import p000.xc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String TAG = xc2.m11247j("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        xc2.m11246h().m11249c(TAG, "Requesting diagnostics");
        try {
            ix4 ix4VarM5792b = ix4.m5792b(context);
            r53.Companion.getClass();
            List listSingletonList = Collections.singletonList(new lx4(DiagnosticsWorker.class).m7342r());
            if (listSingletonList.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new bx4(ix4VarM5792b, null, 2, listSingletonList).m1677a();
        } catch (IllegalStateException e) {
            xc2.m11246h().m11251f(TAG, "WorkManager is not initialized", e);
        }
    }
}
