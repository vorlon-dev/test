package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ge6 extends if6 {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5836f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ge6(String str, Class cls, boolean z, boolean z2, int i) {
        super(str, cls, z, z2);
        this.f5836f = i;
    }

    @Override // p000.if6
    /* JADX INFO: renamed from: a */
    public void mo4147a(Iterator it, mg6 mg6Var) {
        switch (this.f5836f) {
            case 0:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean zHasNext = it.hasNext();
                    String str = this.f7178a;
                    if (!zHasNext) {
                        mg6Var.m7478a(next, str);
                    } else {
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(next);
                        do {
                            sb.append(',');
                            sb.append(it.next());
                        } while (it.hasNext());
                        sb.append(']');
                        mg6Var.m7478a(sb.toString(), str);
                    }
                }
                break;
            default:
                super.mo4147a(it, mg6Var);
                break;
        }
    }

    @Override // p000.if6
    /* JADX INFO: renamed from: b */
    public void mo4148b(Object obj, mg6 mg6Var) {
        switch (this.f5836f) {
            case 1:
                s75 s75Var = (s75) obj;
                if (s75Var != null) {
                    n75 n75Var = s75Var.f15239a.f13209c;
                    n75Var.getClass();
                    int i = 0;
                    while (true) {
                        if (!(i < n75Var.m7680b() - n75Var.m7679a())) {
                            break;
                        } else if (i >= n75Var.m7680b() - n75Var.m7679a()) {
                            qg1.m9207o();
                            break;
                        } else {
                            p75 p75Var = n75Var.f11015b;
                            int iM7679a = n75Var.m7679a() + i;
                            i++;
                            Map.Entry entry = (Map.Entry) p75Var.f13207a[iM7679a];
                            if (((Set) entry.getValue()).isEmpty()) {
                                mg6Var.m7478a(null, (String) entry.getKey());
                            } else {
                                Iterator it = ((Set) entry.getValue()).iterator();
                                while (it.hasNext()) {
                                    mg6Var.m7478a(it.next(), (String) entry.getKey());
                                }
                            }
                        }
                    }
                }
                break;
            default:
                super.mo4148b(obj, mg6Var);
                break;
        }
    }
}
