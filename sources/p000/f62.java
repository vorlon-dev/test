package p000;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f62 {

    /* JADX INFO: renamed from: a */
    public final Object f4846a = new Object();

    /* JADX INFO: renamed from: b */
    public final String f4847b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f4848c;

    public f62(Class cls) {
        this.f4847b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m3558a() {
        Logger logger = this.f4848c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f4846a) {
            try {
                Logger logger2 = this.f4848c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f4847b);
                this.f4848c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
