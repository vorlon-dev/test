package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o46 {

    /* JADX INFO: renamed from: b */
    public static final e75 f11597b = e75.m3328a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final HashMap f11598a;

    public o46(HashMap map) {
        this.f11598a = map;
    }

    /* JADX INFO: renamed from: a */
    public final Iterable m7960a(byte[] bArr) {
        List list;
        e75 e75Var = f11597b;
        HashMap map = this.f11598a;
        List list2 = (List) map.get(e75Var);
        if (bArr.length >= 5) {
            list = (List) map.get(new e75(bArr, 5 > bArr.length ? bArr.length : 5));
        } else {
            list = null;
        }
        if (list2 == null && list == null) {
            return new ArrayList();
        }
        if (list2 == null) {
            return list;
        }
        return list == null ? list2 : new z44(this, list, list2);
    }
}
