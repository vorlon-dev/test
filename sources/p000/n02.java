package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n02 extends mo4 {

    /* JADX INFO: renamed from: b */
    public int f10905b;

    /* JADX INFO: renamed from: c */
    public Object f10906c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f10907d;

    /* JADX INFO: renamed from: e */
    public final Iterator f10908e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f10909f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n02(wz3 wz3Var) {
        this();
        this.f10907d = 1;
        this.f10909f = wz3Var;
        this.f10908e = wz3Var.f18628a.iterator();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        jd1.m6454z(this.f10905b != 4);
        int iM1357C = ba0.m1357C(this.f10905b);
        if (iM1357C == 0) {
            return true;
        }
        if (iM1357C != 2) {
            this.f10905b = 4;
            int i = this.f10907d;
            Object obj = null;
            Object obj2 = this.f10909f;
            Iterator it = this.f10908e;
            switch (i) {
                case 0:
                    while (true) {
                        if (!it.hasNext()) {
                            this.f10905b = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((je3) obj2).apply(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
                default:
                    while (true) {
                        if (!it.hasNext()) {
                            this.f10905b = 3;
                            break;
                        } else {
                            next = it.next();
                            if (((wz3) obj2).f18629b.contains(next)) {
                                obj = next;
                                break;
                            }
                        }
                    }
                    break;
            }
            this.f10906c = obj;
            if (this.f10905b != 3) {
                this.f10905b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        this.f10905b = 2;
        Object obj = this.f10906c;
        this.f10906c = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n02(Iterator it, je3 je3Var) {
        this();
        this.f10907d = 0;
        this.f10908e = it;
        this.f10909f = je3Var;
    }

    public n02() {
        super(0);
        this.f10905b = 2;
    }
}
