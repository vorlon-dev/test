package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p40 {

    /* JADX INFO: renamed from: a */
    public final String f13119a;

    /* JADX INFO: renamed from: b */
    public final Set f13120b;

    /* JADX INFO: renamed from: c */
    public final Set f13121c;

    /* JADX INFO: renamed from: d */
    public final int f13122d;

    /* JADX INFO: renamed from: e */
    public final int f13123e;

    /* JADX INFO: renamed from: f */
    public final h50 f13124f;

    /* JADX INFO: renamed from: g */
    public final Set f13125g;

    public p40(String str, Set set, Set set2, int i, int i2, h50 h50Var, Set set3) {
        this.f13119a = str;
        this.f13120b = Collections.unmodifiableSet(set);
        this.f13121c = Collections.unmodifiableSet(set2);
        this.f13122d = i;
        this.f13123e = i2;
        this.f13124f = h50Var;
        this.f13125g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: a */
    public static o40 m8733a(mj3 mj3Var) {
        return new o40(mj3Var, new mj3[0]);
    }

    /* JADX INFO: renamed from: b */
    public static o40 m8734b(Class cls) {
        return new o40(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: c */
    public static p40 m8735c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(mj3.m7512a(cls));
        for (Class cls2 : clsArr) {
            nz1.m7907f(cls2, "Null interface");
            hashSet.add(mj3.m7512a(cls2));
        }
        return new p40(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new n40(obj, 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f13120b.toArray()) + ">{" + this.f13122d + ", type=" + this.f13123e + ", deps=" + Arrays.toString(this.f13121c.toArray()) + "}";
    }
}
