package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: me */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2518me implements Iterable, h42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10523a;

    /* JADX INFO: renamed from: b */
    public final Object f10524b;

    public /* synthetic */ C2518me(Object obj, int i) {
        this.f10523a = i;
        this.f10524b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.f10523a;
        Object obj = this.f10524b;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new C0455b1(objArr);
            case 1:
                return new wo0(pd6.m8835B((Object[]) ((C2465le) obj).f9844b));
            case 2:
                return new vl0((wl0) obj);
            default:
                return new C0455b1((fs0) obj);
        }
    }
}
