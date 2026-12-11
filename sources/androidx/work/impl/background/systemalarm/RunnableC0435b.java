package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.x83;
import p000.xc2;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0435b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f1009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f1010b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BroadcastReceiver.PendingResult f1011c;

    public RunnableC0435b(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        this.f1009a = intent;
        this.f1010b = context;
        this.f1011c = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BroadcastReceiver.PendingResult pendingResult = this.f1011c;
        Context context = this.f1010b;
        Intent intent = this.f1009a;
        try {
            boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
            boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
            xc2.m11246h().m11249c(ConstraintProxyUpdateReceiver.TAG, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
            x83.m11186a(context, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
            x83.m11186a(context, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
            x83.m11186a(context, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
            x83.m11186a(context, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
        } finally {
            pendingResult.finish();
        }
    }
}
