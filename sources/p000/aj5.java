package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class aj5 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f395a;

    /* JADX INFO: renamed from: b */
    public int f396b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f397c;

    public /* synthetic */ aj5(Object obj, int i) {
        this.f395a = i;
        this.f397c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f395a) {
            case 0:
                return this.f396b < ((ej5) this.f397c).f4441a.length();
            case 1:
                return this.f396b < ((ej5) this.f397c).f4441a.length();
            default:
                return this.f396b < ((ga5) this.f397c).m4090i();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i = this.f395a;
        Object obj = this.f397c;
        switch (i) {
            case 0:
                String str = ((ej5) obj).f4441a;
                int i2 = this.f396b;
                if (i2 < str.length()) {
                    this.f396b = i2 + 1;
                    return new ej5(String.valueOf(i2));
                }
                qg1.m9207o();
                return null;
            case 1:
                ej5 ej5Var = (ej5) obj;
                String str2 = ej5Var.f4441a;
                int i3 = this.f396b;
                if (i3 < str2.length()) {
                    this.f396b = i3 + 1;
                    return new ej5(String.valueOf(ej5Var.f4441a.charAt(i3)));
                }
                qg1.m9207o();
                return null;
            default:
                ga5 ga5Var = (ga5) obj;
                int i4 = this.f396b;
                int iM4090i = ga5Var.m4090i();
                int i5 = this.f396b;
                if (i4 >= iM4090i) {
                    throw new NoSuchElementException(vc4.m10663p(i5, "Out of bounds index: ", new StringBuilder(String.valueOf(i5).length() + 21)));
                }
                this.f396b = i5 + 1;
                return ga5Var.m4091j(i5);
        }
    }
}
