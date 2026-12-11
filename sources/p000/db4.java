package p000;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.C0434a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class db4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3571a;

    /* JADX INFO: renamed from: b */
    public final eb4 f3572b;

    public /* synthetic */ db4(eb4 eb4Var, int i) {
        this.f3571a = i;
        this.f3572b = eb4Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x001b, B:8:0x001f, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:68:0x001b, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0096 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:6:0x001b, B:8:0x001f, B:10:0x0044, B:13:0x004a, B:14:0x0051, B:15:0x0052, B:16:0x005c, B:20:0x0066, B:22:0x006e, B:23:0x0070, B:27:0x007a, B:29:0x0087, B:37:0x0099, B:33:0x008d, B:34:0x008e, B:36:0x0096, B:41:0x009d, B:24:0x0071, B:25:0x0077, B:17:0x005d, B:18:0x0063), top: B:68:0x001b, inners: #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        rf1 rf1Var;
        db4 db4Var;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        switch (this.f3571a) {
            case 0:
                synchronized (this.f3572b.f4227v) {
                    eb4 eb4Var = this.f3572b;
                    eb4Var.f4228w = (Intent) eb4Var.f4227v.get(0);
                    break;
                }
                Intent intent = this.f3572b.f4228w;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.f3572b.f4228w.getIntExtra("KEY_START_ID", 0);
                    xc2 xc2VarM11246h = xc2.m11246h();
                    String str = eb4.f4220y;
                    xc2VarM11246h.m11249c(str, "Processing command " + this.f3572b.f4228w + ", " + intExtra);
                    PowerManager.WakeLock wakeLockM10130a = tt4.m10130a(this.f3572b.f4221a, action + " (" + intExtra + ")");
                    int i = 1;
                    try {
                        xc2.m11246h().m11249c(str, "Acquiring operation wake lock (" + action + ") " + wakeLockM10130a);
                        wakeLockM10130a.acquire();
                        eb4 eb4Var2 = this.f3572b;
                        eb4Var2.f4226f.m1186a(eb4Var2.f4228w, intExtra, eb4Var2);
                        xc2.m11246h().m11249c(str, "Releasing operation wake lock (" + action + ") " + wakeLockM10130a);
                        wakeLockM10130a.release();
                        eb4 eb4Var3 = this.f3572b;
                        rf1Var = (rf1) eb4Var3.f4222b.f8405d;
                        db4Var = new db4(eb4Var3, i);
                    } catch (Throwable th) {
                        try {
                            xc2 xc2VarM11246h2 = xc2.m11246h();
                            String str2 = eb4.f4220y;
                            xc2VarM11246h2.m11251f(str2, "Unexpected error in onHandleIntent", th);
                            xc2.m11246h().m11249c(str2, "Releasing operation wake lock (" + action + ") " + wakeLockM10130a);
                            wakeLockM10130a.release();
                            eb4 eb4Var4 = this.f3572b;
                            rf1Var = (rf1) eb4Var4.f4222b.f8405d;
                            db4Var = new db4(eb4Var4, i);
                        } catch (Throwable th2) {
                            xc2.m11246h().m11249c(eb4.f4220y, "Releasing operation wake lock (" + action + ") " + wakeLockM10130a);
                            wakeLockM10130a.release();
                            eb4 eb4Var5 = this.f3572b;
                            ((rf1) eb4Var5.f4222b.f8405d).execute(new db4(eb4Var5, i));
                            throw th2;
                        }
                    }
                    rf1Var.execute(db4Var);
                    return;
                }
                return;
            default:
                eb4 eb4Var6 = this.f3572b;
                xc2 xc2VarM11246h3 = xc2.m11246h();
                String str3 = eb4.f4220y;
                xc2VarM11246h3.m11249c(str3, "Checking if commands are complete.");
                eb4.m3352b();
                synchronized (eb4Var6.f4227v) {
                    try {
                        if (eb4Var6.f4228w != null) {
                            xc2.m11246h().m11249c(str3, "Removing command " + eb4Var6.f4228w);
                            if (!((Intent) eb4Var6.f4227v.remove(0)).equals(eb4Var6.f4228w)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            eb4Var6.f4228w = null;
                        }
                        ExecutorC2514ma executorC2514ma = (ExecutorC2514ma) eb4Var6.f4222b.f8403b;
                        C0434a c0434a = eb4Var6.f4226f;
                        synchronized (c0434a.f1007c) {
                            zIsEmpty = c0434a.f1006b.isEmpty();
                            break;
                        }
                        if (zIsEmpty && eb4Var6.f4227v.isEmpty()) {
                            synchronized (executorC2514ma.f10429d) {
                                zIsEmpty2 = executorC2514ma.f10427b.isEmpty();
                                break;
                            }
                            if (zIsEmpty2) {
                                xc2.m11246h().m11249c(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = eb4Var6.f4229x;
                                if (systemAlarmService != null) {
                                    systemAlarmService.onAllCommandsCompleted();
                                }
                            } else if (!eb4Var6.f4227v.isEmpty()) {
                                eb4Var6.m3354c();
                            }
                        } else if (!eb4Var6.f4227v.isEmpty()) {
                            eb4Var6.m3354c();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
