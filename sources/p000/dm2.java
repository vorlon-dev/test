package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dm2 extends fx3 {

    /* JADX INFO: renamed from: a */
    public final List f3810a;

    /* JADX WARN: Illegal instructions before constructor call */
    public dm2(String str, ArrayList arrayList) {
        String strM1380s;
        str.getClass();
        if (arrayList.size() == 1) {
            strM1380s = ba0.m1380s(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", str, "', but it was missing");
        } else {
            strM1380s = "Fields " + arrayList + " are required for type with serial name '" + str + "', but they were missing";
        }
        super(strM1380s, null);
        this.f3810a = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm2(List list, String str, dm2 dm2Var) {
        super(str, dm2Var);
        list.getClass();
        this.f3810a = list;
    }
}
