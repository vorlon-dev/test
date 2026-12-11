package p000;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j83 extends d61 {

    /* JADX INFO: renamed from: a */
    public final HashMap f8259a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final double m6355b() {
        HashMap map = this.f8259a;
        if (map.isEmpty()) {
            return 0.0d;
        }
        Iterator it = map.values().iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            i2++;
            if (((i83) it.next()).m4859d()) {
                i++;
            }
        }
        return (((double) i) / ((double) i2)) * 100.0d;
    }

    @Override // p000.e61
    public final Object delegate() {
        return this.f8259a;
    }

    @Override // p000.d61, p000.e61
    public final Map delegate() {
        return this.f8259a;
    }
}
