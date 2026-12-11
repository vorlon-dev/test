package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gh2 extends gk4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5917b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gh2(Iterator it, int i) {
        super(it);
        this.f5917b = i;
    }

    @Override // p000.gk4
    /* JADX INFO: renamed from: a */
    public final Object mo1876a(Object obj) {
        switch (this.f5917b) {
            case 0:
                return ((Map.Entry) obj).getKey();
            default:
                return ((Map.Entry) obj).getValue();
        }
    }
}
