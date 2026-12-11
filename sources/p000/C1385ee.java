package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: ee */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1385ee implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: a */
    public int f4264a;

    /* JADX INFO: renamed from: b */
    public int f4265b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f4266c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1478ge f4267d;

    public C1385ee(C1478ge c1478ge) {
        this.f4267d = c1478ge;
        this.f4264a = c1478ge.f18035c - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f4266c) {
            C0522cg.m1953m("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.f4265b;
            C1478ge c1478ge = this.f4267d;
            if (nz1.m7903b(key, c1478ge.m10832f(i)) && nz1.m7903b(entry.getValue(), c1478ge.m10835i(this.f4265b))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f4266c) {
            return this.f4267d.m10832f(this.f4265b);
        }
        C0522cg.m1953m("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f4266c) {
            return this.f4267d.m10835i(this.f4265b);
        }
        C0522cg.m1953m("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4265b < this.f4264a;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f4266c) {
            C0522cg.m1953m("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.f4265b;
        C1478ge c1478ge = this.f4267d;
        Object objM10832f = c1478ge.m10832f(i);
        Object objM10835i = c1478ge.m10835i(this.f4265b);
        return (objM10832f == null ? 0 : objM10832f.hashCode()) ^ (objM10835i != null ? objM10835i.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        this.f4265b++;
        this.f4266c = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f4266c) {
            a73.m192c();
            return;
        }
        this.f4267d.m10833g(this.f4265b);
        this.f4265b--;
        this.f4264a--;
        this.f4266c = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f4266c) {
            return this.f4267d.m10834h(this.f4265b, obj);
        }
        C0522cg.m1953m("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
