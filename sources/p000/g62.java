package p000;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g62 implements uh3 {

    /* JADX INFO: renamed from: a */
    public volatile Set f5652a;

    /* JADX INFO: renamed from: b */
    public volatile Set f5653b;

    @Override // p000.uh3
    public final Object get() {
        if (this.f5653b == null) {
            synchronized (this) {
                try {
                    if (this.f5653b == null) {
                        this.f5653b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator it = this.f5652a.iterator();
                                while (it.hasNext()) {
                                    this.f5653b.add(((uh3) it.next()).get());
                                }
                                this.f5652a = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.f5653b);
    }
}
