package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.C0434a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eb4 implements ut0 {

    /* JADX INFO: renamed from: y */
    public static final String f4220y = xc2.m11247j("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: a */
    public final Context f4221a;

    /* JADX INFO: renamed from: b */
    public final jf4 f4222b;

    /* JADX INFO: renamed from: c */
    public final yx4 f4223c;

    /* JADX INFO: renamed from: d */
    public final lg3 f4224d;

    /* JADX INFO: renamed from: e */
    public final ix4 f4225e;

    /* JADX INFO: renamed from: f */
    public final C0434a f4226f;

    /* JADX INFO: renamed from: v */
    public final ArrayList f4227v;

    /* JADX INFO: renamed from: w */
    public Intent f4228w;

    /* JADX INFO: renamed from: x */
    public SystemAlarmService f4229x;

    public eb4(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.f4221a = applicationContext;
        this.f4226f = new C0434a(applicationContext, new q54());
        ix4 ix4VarM5792b = ix4.m5792b(systemAlarmService);
        this.f4225e = ix4VarM5792b;
        this.f4223c = new yx4((gr3) ix4VarM5792b.f7590b.f8837h);
        lg3 lg3Var = ix4VarM5792b.f7594f;
        this.f4224d = lg3Var;
        this.f4222b = ix4VarM5792b.f7592d;
        lg3Var.m7194a(this);
        this.f4227v = new ArrayList();
        this.f4228w = null;
    }

    /* JADX INFO: renamed from: b */
    public static void m3352b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        C0522cg.m1953m("Needs to be invoked on the main thread.");
    }

    /* JADX INFO: renamed from: a */
    public final void m3353a(Intent intent, int i) {
        xc2 xc2VarM11246h = xc2.m11246h();
        String str = f4220y;
        xc2VarM11246h.m11249c(str, "Adding command " + intent + " (" + i + ")");
        m3352b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            xc2.m11246h().m11253k(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m3352b();
            synchronized (this.f4227v) {
                try {
                    Iterator it = this.f4227v.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.f4227v) {
            try {
                boolean zIsEmpty = this.f4227v.isEmpty();
                this.f4227v.add(intent);
                if (zIsEmpty) {
                    m3354c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m3354c() {
        m3352b();
        PowerManager.WakeLock wakeLockM10130a = tt4.m10130a(this.f4221a, "ProcessCommand");
        try {
            wakeLockM10130a.acquire();
            this.f4225e.f7592d.m6477d(new db4(this, 0));
        } finally {
            wakeLockM10130a.release();
        }
    }

    @Override // p000.ut0
    public final void onExecuted(gx4 gx4Var, boolean z) {
        rf1 rf1Var = (rf1) this.f4222b.f8405d;
        String str = C0434a.f1004e;
        Intent intent = new Intent(this.f4221a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        C0434a.m1185c(intent, gx4Var);
        rf1Var.execute(new RunnableC0517cc(this, 0, 3, intent));
    }
}
