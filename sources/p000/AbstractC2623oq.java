package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1;

/* JADX INFO: renamed from: oq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2623oq extends g70 {

    /* JADX INFO: renamed from: f */
    public final BroadcastReceiverConstraintTracker$broadcastReceiver$1 f12833f;

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1] */
    public AbstractC2623oq(Context context, jf4 jf4Var) {
        super(context, jf4Var);
        this.f12833f = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                context2.getClass();
                intent.getClass();
                this.this$0.mo7543g(intent);
            }
        };
    }

    @Override // p000.g70
    /* JADX INFO: renamed from: d */
    public final void mo4062d() {
        xc2.m11246h().m11249c(AbstractC2669pq.f13585a, getClass().getSimpleName().concat(": registering receiver"));
        this.f5668b.registerReceiver(this.f12833f, mo7542f());
    }

    @Override // p000.g70
    /* JADX INFO: renamed from: e */
    public final void mo4063e() {
        xc2.m11246h().m11249c(AbstractC2669pq.f13585a, getClass().getSimpleName().concat(": unregistering receiver"));
        this.f5668b.unregisterReceiver(this.f12833f);
    }

    /* JADX INFO: renamed from: f */
    public abstract IntentFilter mo7542f();

    /* JADX INFO: renamed from: g */
    public abstract void mo7543g(Intent intent);
}
