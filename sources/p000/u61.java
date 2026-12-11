package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u61 implements jt3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16788a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16789b;

    public /* synthetic */ u61(Object obj, int i) {
        this.f16788a = i;
        this.f16789b = obj;
    }

    @Override // p000.jt3
    public final Bundle saveState() {
        c93[] c93VarArr;
        int i = this.f16788a;
        Object obj = this.f16789b;
        switch (i) {
            case 0:
                y61 y61Var = (y61) obj;
                y61Var.markFragmentsCreated();
                y61Var.mFragmentLifecycleRegistry.m4832e(u62.ON_STOP);
                return new Bundle();
            case 1:
                return d50.m2904g((d50) obj);
            case 2:
                return ((q71) obj).m9121U();
            default:
                w92 w92Var = (w92) obj;
                for (Map.Entry entry : jh2.m6514T((LinkedHashMap) w92Var.f18168e).entrySet()) {
                    w92Var.m10904h(((e64) ((cr2) entry.getValue())).m3322c(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : jh2.m6514T((LinkedHashMap) w92Var.f18166c).entrySet()) {
                    w92Var.m10904h(((jt3) entry2.getValue()).saveState(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) w92Var.f18165b;
                if (linkedHashMap.isEmpty()) {
                    c93VarArr = new c93[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new c93((String) entry3.getKey(), entry3.getValue()));
                    }
                    c93VarArr = (c93[]) arrayList.toArray(new c93[0]);
                }
                return i15.m4774e((c93[]) Arrays.copyOf(c93VarArr, c93VarArr.length));
        }
    }
}
