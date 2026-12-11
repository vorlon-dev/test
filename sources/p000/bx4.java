package p000;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bx4 {

    /* JADX INFO: renamed from: i */
    public static final String f1838i = xc2.m11247j("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    public final ix4 f1839a;

    /* JADX INFO: renamed from: b */
    public final String f1840b;

    /* JADX INFO: renamed from: c */
    public final int f1841c;

    /* JADX INFO: renamed from: d */
    public final List f1842d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f1843e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f1844f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public boolean f1845g;

    /* JADX INFO: renamed from: h */
    public bm0 f1846h;

    public bx4(ix4 ix4Var, String str, int i, List list) {
        this.f1839a = ix4Var;
        this.f1840b = str;
        this.f1841c = i;
        this.f1842d = list;
        this.f1843e = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            String string = ((px4) list.get(i2)).f13747a.toString();
            string.getClass();
            this.f1843e.add(string);
            this.f1844f.add(string);
        }
    }

    /* JADX INFO: renamed from: b */
    public static HashSet m1676b(bx4 bx4Var) {
        HashSet hashSet = new HashSet();
        bx4Var.getClass();
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final w53 m1677a() {
        if (this.f1845g) {
            xc2.m11246h().m11253k(f1838i, "Already enqueued work ids (" + TextUtils.join(", ", this.f1843e) + ")");
        } else {
            as0 as0Var = new as0(this);
            this.f1839a.f7592d.m6477d(as0Var);
            this.f1846h = as0Var.f1072b;
        }
        return this.f1846h;
    }
}
