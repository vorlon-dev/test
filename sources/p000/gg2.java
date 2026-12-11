package p000;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gg2 extends WeakReference {

    /* JADX INFO: renamed from: f */
    public static final boolean f5859f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

    /* JADX INFO: renamed from: g */
    public static final RuntimeException f5860g;

    /* JADX INFO: renamed from: a */
    public final ReferenceQueue f5861a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f5862b;

    /* JADX INFO: renamed from: c */
    public final String f5863c;

    /* JADX INFO: renamed from: d */
    public final SoftReference f5864d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f5865e;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        f5860g = runtimeException;
    }

    public gg2(hg2 hg2Var, eg2 eg2Var, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(hg2Var, referenceQueue);
        this.f5865e = new AtomicBoolean();
        this.f5864d = new SoftReference(f5859f ? new RuntimeException("ManagedChannel allocation site") : f5860g);
        this.f5863c = eg2Var.toString();
        this.f5861a = referenceQueue;
        this.f5862b = concurrentMap;
        concurrentMap.put(this, this);
        m4157a(referenceQueue);
    }

    /* JADX INFO: renamed from: a */
    public static void m4157a(ReferenceQueue referenceQueue) {
        while (true) {
            gg2 gg2Var = (gg2) referenceQueue.poll();
            if (gg2Var == null) {
                return;
            }
            SoftReference softReference = gg2Var.f5864d;
            RuntimeException runtimeException = (RuntimeException) softReference.get();
            super.clear();
            gg2Var.f5862b.remove(gg2Var);
            softReference.clear();
            if (!gg2Var.f5865e.get()) {
                Level level = Level.SEVERE;
                Logger logger = hg2.f6602e;
                if (logger.isLoggable(level)) {
                    LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                    logRecord.setLoggerName(logger.getName());
                    logRecord.setParameters(new Object[]{gg2Var.f5863c});
                    logRecord.setThrown(runtimeException);
                    logger.log(logRecord);
                }
            }
        }
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        super.clear();
        this.f5862b.remove(this);
        this.f5864d.clear();
        m4157a(this.f5861a);
    }
}
