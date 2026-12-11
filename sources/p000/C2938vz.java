package p000;

import java.util.Iterator;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: renamed from: vz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2938vz implements Iterator {

    /* JADX INFO: renamed from: a */
    public final ArrayBlockingQueue f17991a = new ArrayBlockingQueue(3);

    /* JADX INFO: renamed from: b */
    public final C2896uz f17992b = new C2896uz(this);

    /* JADX INFO: renamed from: c */
    public final AbstractC2634oz f17993c;

    /* JADX INFO: renamed from: d */
    public Object f17994d;

    public C2938vz(AbstractC2634oz abstractC2634oz) {
        this.f17993c = abstractC2634oz;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    @Override // java.util.Iterator
    public final boolean hasNext() throws Throwable {
        Object obj;
        Object objTake;
        while (true) {
            obj = this.f17994d;
            boolean z = true;
            boolean z2 = false;
            if (obj != null) {
                break;
            }
            while (true) {
                try {
                    objTake = this.f17991a.take();
                    break;
                } catch (InterruptedException e) {
                    try {
                        this.f17993c.cancel("Thread interrupted", e);
                        z2 = true;
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = z2;
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            this.f17994d = objTake;
        }
        if (!(obj instanceof m64)) {
            return obj != this;
        }
        m64 m64Var = (m64) obj;
        j64 j64Var = m64Var.f10377a;
        fl2 fl2Var = m64Var.f10378b;
        j64Var.getClass();
        throw new m64(j64Var, fl2Var);
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f17994d;
        if (!(obj instanceof m64) && obj != this) {
            this.f17993c.request(1);
        }
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        Object obj2 = this.f17994d;
        this.f17994d = null;
        return obj2;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
