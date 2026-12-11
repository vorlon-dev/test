package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v30 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f17440a;

    /* JADX INFO: renamed from: b */
    public int f17441b;

    /* JADX INFO: renamed from: c */
    public int f17442c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ y30 f17443d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f17444e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ y30 f17445f;

    public v30(y30 y30Var, int i) {
        this.f17444e = i;
        this.f17445f = y30Var;
        this.f17443d = y30Var;
        this.f17440a = y30Var.f19353e;
        this.f17441b = y30Var.isEmpty() ? -1 : 0;
        this.f17442c = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17441b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object x30Var;
        y30 y30Var = this.f17443d;
        if (y30Var.f19353e != this.f17440a) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f17441b;
        this.f17442c = i;
        int i2 = this.f17444e;
        y30 y30Var2 = this.f17445f;
        switch (i2) {
            case 0:
                x30Var = y30Var2.m11476j()[i];
                break;
            case 1:
                x30Var = new x30(y30Var2, i);
                break;
            default:
                x30Var = y30Var2.m11477k()[i];
                break;
        }
        int i3 = this.f17441b + 1;
        if (i3 >= y30Var.f19354f) {
            i3 = -1;
        }
        this.f17441b = i3;
        return x30Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        y30 y30Var = this.f17443d;
        if (y30Var.f19353e != this.f17440a) {
            throw new ConcurrentModificationException();
        }
        jd1.m6401A(this.f17442c >= 0, "no calls to next() since the last call to remove()");
        this.f17440a += 32;
        y30Var.remove(y30Var.m11476j()[this.f17442c]);
        this.f17441b--;
        this.f17442c = -1;
    }
}
