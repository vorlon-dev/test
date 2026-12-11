package p000;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: renamed from: gx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1499gx {

    /* JADX INFO: renamed from: c */
    public static final Logger f6221c = Logger.getLogger(AbstractC3062yw.class.getName());

    /* JADX INFO: renamed from: a */
    public final Object f6222a = new Object();

    /* JADX INFO: renamed from: b */
    public final vy1 f6223b;

    public C1499gx(vy1 vy1Var, long j, String str) {
        this.f6223b = vy1Var;
        m4346b(new oy1(str.concat(" created"), ny1.f11455a, j, null));
    }

    /* JADX INFO: renamed from: a */
    public static void m4345a(vy1 vy1Var, Level level, String str) {
        Logger logger = f6221c;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + vy1Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4346b(oy1 oy1Var) {
        Level level;
        int iOrdinal = oy1Var.f13001b.ordinal();
        if (iOrdinal != 2) {
            level = iOrdinal != 3 ? Level.FINEST : Level.FINE;
        } else {
            level = Level.FINER;
        }
        synchronized (this.f6222a) {
        }
        m4345a(this.f6223b, level, oy1Var.f13000a);
    }
}
