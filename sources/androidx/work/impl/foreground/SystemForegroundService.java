package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleService;
import java.util.UUID;
import p000.C2717qv;
import p000.eo3;
import p000.gb4;
import p000.ie0;
import p000.ix4;
import p000.xc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService {
    private static final String TAG = xc2.m11247j("SystemFgService");
    private static SystemForegroundService sForegroundService = null;
    gb4 mDispatcher;
    private Handler mHandler;
    private boolean mIsShutdown;
    NotificationManager mNotificationManager;

    public static SystemForegroundService getInstance() {
        return sForegroundService;
    }

    private void initializeDispatcher() {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mNotificationManager = (NotificationManager) getApplicationContext().getSystemService("notification");
        gb4 gb4Var = new gb4(getApplicationContext());
        this.mDispatcher = gb4Var;
        if (gb4Var.f5757x != null) {
            xc2.m11246h().m11250d(gb4.f5748y, "A callback already exists.");
        } else {
            gb4Var.f5757x = this;
        }
    }

    public void cancelNotification(int i) {
        this.mHandler.post(new RunnableC0437b(this, i));
    }

    public void notify(int i, Notification notification) {
        this.mHandler.post(new RunnableC0436a(this, i, notification));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        sForegroundService = this;
        initializeDispatcher();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.mDispatcher.m4117f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = false;
        Object[] objArr = 0;
        if (this.mIsShutdown) {
            xc2.m11246h().m11252i(TAG, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.mDispatcher.m4117f();
            initializeDispatcher();
            this.mIsShutdown = false;
        }
        if (intent == null) {
            return 3;
        }
        gb4 gb4Var = this.mDispatcher;
        gb4Var.getClass();
        String str = gb4.f5748y;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            xc2.m11246h().m11252i(str, "Started foreground service " + intent);
            gb4Var.f5750b.m6477d(new eo3(gb4Var, intent.getStringExtra("KEY_WORKSPEC_ID"), 9, z));
            gb4Var.m4116d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            gb4Var.m4116d(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            xc2.m11246h().m11252i(str, "Stopping foreground service");
            SystemForegroundService systemForegroundService = gb4Var.f5757x;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.stop();
            return 3;
        }
        xc2.m11246h().m11252i(str, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        ix4 ix4Var = gb4Var.f5749a;
        UUID uuidFromString = UUID.fromString(stringExtra);
        ix4Var.getClass();
        ix4Var.f7592d.m6477d(new C2717qv(ix4Var, uuidFromString, objArr == true ? 1 : 0));
        return 3;
    }

    public void startForeground(int i, int i2, Notification notification) {
        this.mHandler.post(new ie0(this, i, notification, i2));
    }

    public void stop() {
        this.mIsShutdown = true;
        xc2.m11246h().m11249c(TAG, "All commands completed.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        sForegroundService = null;
        stopSelf();
    }
}
