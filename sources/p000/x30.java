package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x30 extends AbstractC2774s1 {

    /* JADX INFO: renamed from: a */
    public final Object f18689a;

    /* JADX INFO: renamed from: b */
    public int f18690b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y30 f18691c;

    public x30(y30 y30Var, int i) {
        this.f18691c = y30Var;
        Object obj = y30.f19348y;
        this.f18689a = y30Var.m11476j()[i];
        this.f18690b = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m11171a() {
        int i = this.f18690b;
        Object obj = this.f18689a;
        y30 y30Var = this.f18691c;
        if (i != -1 && i < y30Var.size()) {
            if (tx3.m10184l(obj, y30Var.m11476j()[this.f18690b])) {
                return;
            }
        }
        Object obj2 = y30.f19348y;
        this.f18690b = y30Var.m11471e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f18689a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        y30 y30Var = this.f18691c;
        Map mapM11469c = y30Var.m11469c();
        if (mapM11469c != null) {
            return mapM11469c.get(this.f18689a);
        }
        m11171a();
        int i = this.f18690b;
        if (i == -1) {
            return null;
        }
        return y30Var.m11477k()[i];
    }

    @Override // p000.AbstractC2774s1, java.util.Map.Entry
    public final Object setValue(Object obj) {
        y30 y30Var = this.f18691c;
        Map mapM11469c = y30Var.m11469c();
        Object obj2 = this.f18689a;
        if (mapM11469c != null) {
            return mapM11469c.put(obj2, obj);
        }
        m11171a();
        int i = this.f18690b;
        if (i == -1) {
            y30Var.put(obj2, obj);
            return null;
        }
        Object obj3 = y30Var.m11477k()[i];
        y30Var.m11477k()[this.f18690b] = obj;
        return obj3;
    }
}
