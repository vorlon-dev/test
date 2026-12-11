package p000;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ux3 {

    /* JADX INFO: renamed from: a */
    public final String f17332a;

    /* JADX INFO: renamed from: b */
    public final List f17333b;

    public ux3(se3 se3Var) {
        String str = (String) se3Var.f15404b;
        this.f17332a = str;
        ArrayList<sl2> arrayList = (ArrayList) se3Var.f15405c;
        HashSet hashSet = new HashSet(arrayList.size());
        for (sl2 sl2Var : arrayList) {
            jd1.m6448t(sl2Var, Constants.METHOD);
            String str2 = sl2Var.f15523b;
            String str3 = sl2Var.f15524c;
            jd1.m6445q(str.equals(str3), "service names %s != %s", str3, str);
            jd1.m6437l(str2, "duplicate name %s", hashSet.add(str2));
        }
        this.f17333b = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f17332a, "name");
        u11VarM9565A.m10230b(null, "schemaDescriptor");
        u11VarM9565A.m10230b(this.f17333b, "methods");
        u11VarM9565A.f16666b = true;
        return u11VarM9565A.toString();
    }
}
