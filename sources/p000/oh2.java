package p000;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oh2 extends AbstractC2815t {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ph2 f11831a;

    public oh2(ph2 ph2Var) {
        this.f11831a = ph2Var;
    }

    @Override // p000.AbstractC2815t
    /* JADX INFO: renamed from: a */
    public final int mo2843a() {
        return this.f11831a.f13441a.groupCount() + 1;
    }

    /* JADX INFO: renamed from: b */
    public final kh2 m8135b(int i) {
        Matcher matcher = this.f11831a.f13441a;
        ey1 ey1VarM10964z = w95.m10964z(matcher.start(i), matcher.end(i));
        if (ey1VarM10964z.f3315a < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new kh2(strGroup, ey1VarM10964z);
    }

    @Override // p000.AbstractC2815t, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof kh2) {
            return super.contains((kh2) obj);
        }
        return false;
    }

    @Override // p000.AbstractC2815t, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ik4(tw3.m10161T(new C2561ne(new ey1(0, mo2843a() - 1, 1), 1), new C2771s(this, 18)));
    }
}
