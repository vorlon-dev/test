package p000;

import android.content.Context;
import com.google.firebase.C0618a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j50 implements uh3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8183b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8184c;

    public /* synthetic */ j50(int i, Object obj, Object obj2) {
        this.f8182a = i;
        this.f8183b = obj;
        this.f8184c = obj2;
    }

    @Override // p000.uh3
    public final Object get() {
        int i = this.f8182a;
        Object obj = this.f8184c;
        Object obj2 = this.f8183b;
        switch (i) {
            case 0:
                k50 k50Var = (k50) obj2;
                p40 p40Var = (p40) obj;
                h50 h50Var = p40Var.f13124f;
                mj4 mj4Var = new mj4();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<xl0> set = p40Var.f13121c;
                Set set2 = p40Var.f13125g;
                for (xl0 xl0Var : set) {
                    int i2 = xl0Var.f19048c;
                    int i3 = xl0Var.f19047b;
                    boolean z = i2 == 0;
                    mj3 mj3Var = xl0Var.f19046a;
                    if (z) {
                        if (i3 == 2) {
                            hashSet4.add(mj3Var);
                        } else {
                            hashSet.add(mj3Var);
                        }
                    } else if (i2 == 2) {
                        hashSet3.add(mj3Var);
                    } else if (i3 == 2) {
                        hashSet5.add(mj3Var);
                    } else {
                        hashSet2.add(mj3Var);
                    }
                }
                if (!set2.isEmpty()) {
                    hashSet.add(mj3.m7512a(gi3.class));
                }
                mj4Var.f10651a = Collections.unmodifiableSet(hashSet);
                mj4Var.f10652b = Collections.unmodifiableSet(hashSet2);
                mj4Var.f10653c = Collections.unmodifiableSet(hashSet3);
                mj4Var.f10654d = Collections.unmodifiableSet(hashSet4);
                mj4Var.f10655e = Collections.unmodifiableSet(hashSet5);
                mj4Var.f10656f = set2;
                mj4Var.f10657v = k50Var;
                return h50Var.mo146p(mj4Var);
            case 1:
                return new og1((Context) obj2, (String) obj);
            default:
                C0618a c0618a = (C0618a) obj2;
                Object obj3 = C0618a.f2639k;
                return new jf0((Context) obj, c0618a.m2203g(), (gi3) c0618a.f2644d.get(gi3.class));
        }
    }
}
