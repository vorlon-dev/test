package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cr1 extends AbstractC2774s1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f3217a;

    /* JADX INFO: renamed from: b */
    public final Object f3218b;

    public cr1(Object obj, Object obj2) {
        this.f3217a = obj;
        this.f3218b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f3217a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f3218b;
    }

    @Override // p000.AbstractC2774s1, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
