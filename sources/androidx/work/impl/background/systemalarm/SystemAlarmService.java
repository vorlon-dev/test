package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import p000.eb4;
import p000.tt4;
import p000.ut4;
import p000.xc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService {
    private static final String TAG = xc2.m11247j("SystemAlarmService");
    private eb4 mDispatcher;
    private boolean mIsShutdown;

    private void initializeDispatcher() {
        eb4 eb4Var = new eb4(this);
        this.mDispatcher = eb4Var;
        if (eb4Var.f4229x != null) {
            xc2.m11246h().m11250d(eb4.f4220y, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            eb4Var.f4229x = this;
        }
    }

    public void onAllCommandsCompleted() {
        this.mIsShutdown = true;
        xc2.m11246h().m11249c(TAG, "All commands completed in dispatcher");
        String str = tt4.f16495a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (ut4.f17201a) {
            linkedHashMap.putAll(ut4.f17202b);
            Unit unit = Unit.INSTANCE;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                xc2.m11246h().m11253k(tt4.f16495a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        initializeDispatcher();
        this.mIsShutdown = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.mIsShutdown = true;
        eb4 eb4Var = this.mDispatcher;
        eb4Var.getClass();
        xc2.m11246h().m11249c(eb4.f4220y, "Destroying SystemAlarmDispatcher");
        eb4Var.f4224d.m7196d(eb4Var);
        eb4Var.f4229x = null;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.mIsShutdown) {
            xc2.m11246h().m11252i(TAG, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            eb4 eb4Var = this.mDispatcher;
            eb4Var.getClass();
            xc2.m11246h().m11249c(eb4.f4220y, "Destroying SystemAlarmDispatcher");
            eb4Var.f4224d.m7196d(eb4Var);
            eb4Var.f4229x = null;
            initializeDispatcher();
            this.mIsShutdown = false;
        }
        if (intent == null) {
            return 3;
        }
        this.mDispatcher.m3353a(intent, i2);
        return 3;
    }
}
