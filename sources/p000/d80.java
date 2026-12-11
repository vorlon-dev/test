package p000;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d80 {

    /* JADX INFO: renamed from: a */
    public static final g80 f3502a;

    static {
        g80 bd4Var;
        AtomicReference atomicReference = new AtomicReference();
        try {
            bd4Var = (g80) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(g80.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            atomicReference.set(e);
            bd4Var = new bd4();
        } catch (Exception e2) {
            xh2.m11308n("Storage override failed to initialize", e2);
            return;
        }
        f3502a = bd4Var;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            l80.f9723a.log(Level.FINE, "Storage override doesn't exist. Using default", th);
        }
    }
}
