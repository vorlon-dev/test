package p000;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h15 implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ h15 f6287b = new h15(1);

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ h15 f6288c = new h15(5);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6289a;

    public /* synthetic */ h15(int i) {
        this.f6289a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6289a) {
            case 0:
                return yk3.m11647h(((c15) obj).f1954a, ((c15) obj2).f1954a);
            case 1:
                return ((Scope) obj).f2418b.compareTo(((Scope) obj2).f2418b);
            case 2:
                return ((Scope) obj).f2418b.compareTo(((Scope) obj2).f2418b);
            case 3:
                int iM10649b = vc4.m10649b(obj);
                int iM10649b2 = vc4.m10649b(obj2);
                if (iM10649b != iM10649b2) {
                    return ba0.m1363b(iM10649b, iM10649b2);
                }
                int iM1357C = ba0.m1357C(iM10649b);
                if (iM1357C == 0) {
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (iM1357C == 1) {
                    return ((String) obj).compareTo((String) obj2);
                }
                if (iM1357C == 2) {
                    return ((Long) obj).compareTo((Long) obj2);
                }
                if (iM1357C == 3) {
                    return ((Double) obj).compareTo((Double) obj2);
                }
                throw null;
            case 4:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
            default:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    }
}
