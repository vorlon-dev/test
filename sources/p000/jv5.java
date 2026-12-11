package p000;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jv5 {

    /* JADX INFO: renamed from: a */
    public static final Logger f8742a = Logger.getLogger(jv5.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f8743b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static boolean m6603a() {
        return f8743b.get();
    }
}
