package p000;

import android.content.BroadcastReceiver;
import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: jq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2378jq {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: f */
    public static final ScheduledThreadPoolExecutor f8612f;

    /* JADX INFO: renamed from: a */
    public final String f8613a;

    /* JADX INFO: renamed from: b */
    public final BroadcastReceiver.PendingResult f8614b;

    /* JADX INFO: renamed from: c */
    public final long f8615c;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f8616d;

    /* JADX INFO: renamed from: e */
    public final ScheduledFuture f8617e;

    static {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2126iq());
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setKeepAliveTime(30L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        f8612f = scheduledThreadPoolExecutor;
    }

    public C2378jq(String str, BroadcastReceiver.PendingResult pendingResult, Long l) {
        ScheduledFuture<?> scheduledFutureSchedule;
        str.getClass();
        this.f8613a = str;
        this.f8614b = pendingResult;
        this.f8615c = SystemClock.elapsedRealtime();
        this.f8616d = new AtomicBoolean(false);
        if (l != null) {
            long jLongValue = l.longValue();
            scheduledFutureSchedule = f8612f.schedule(new k61(this, 12), jLongValue, TimeUnit.MILLISECONDS);
        } else {
            scheduledFutureSchedule = null;
        }
        this.f8617e = scheduledFutureSchedule;
    }

    /* JADX INFO: renamed from: a */
    public final void m6561a(String str) {
        if (this.f8616d.compareAndSet(false, true)) {
            ScheduledFuture scheduledFuture = this.f8617e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            BroadcastReceiver.PendingResult pendingResult = this.f8614b;
            if (pendingResult != null) {
                pendingResult.finish();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f8615c;
            String str2 = this.f8613a;
            if (jElapsedRealtime >= 4000) {
                qd2.m9189d(str2 + " durable handoff finished after " + jElapsedRealtime + "ms (" + str + ')');
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(" durable handoff finished after ");
            sb.append(jElapsedRealtime);
            sb.append("ms (");
            String strM1379r = ba0.m1379r(sb, str, ')');
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, strM1379r, null);
        }
    }

    /* JADX INFO: renamed from: jq$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C2378jq(String str, BroadcastReceiver.PendingResult pendingResult, Long l, int i, si0 si0Var) {
        this(str, pendingResult, (i & 4) != 0 ? null : l);
    }
}
