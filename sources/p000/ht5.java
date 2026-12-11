package p000;

import com.google.android.gms.measurement.internal.C0538b;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ht5 extends af2 {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ pt5 f6798g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht5(pt5 pt5Var) {
        super(20);
        this.f6798g = pt5Var;
    }

    @Override // p000.af2
    /* JADX INFO: renamed from: a */
    public final Object mo345a(Object obj) throws Throwable {
        String str = (String) obj;
        lh0.m7225h(str);
        pt5 pt5Var = this.f6798g;
        pt5Var.m4804P();
        lh0.m7225h(str);
        qj5 qj5Var = pt5Var.f17438b.f2485c;
        C0538b.m2059U(qj5Var);
        jf4 jf4VarM9257W0 = qj5Var.m9257W0(str);
        if (jf4VarM9257W0 == null) {
            return null;
        }
        cs5 cs5Var = ((gu5) pt5Var.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(str, "Populate EES config from database on cache miss. appId");
        pt5Var.m8994W(str, pt5Var.m8995X(str, (byte[]) jf4VarM9257W0.f8403b));
        ht5 ht5Var = pt5Var.f13681z;
        ht5Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (ht5Var.f262c) {
            try {
                Set<Map.Entry> setEntrySet = ((LinkedHashMap) ht5Var.f261b.f9110b).entrySet();
                setEntrySet.getClass();
                for (Map.Entry entry : setEntrySet) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (sl5) linkedHashMap.get(str);
    }
}
