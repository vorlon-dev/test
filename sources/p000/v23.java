package p000;

import java.util.ListIterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class v23 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17431a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ c33 f17432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v23(c33 c33Var, int i) {
        super(1);
        this.f17431a = i;
        this.f17432b = c33Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    @Override // p000.n91
    public final Object invoke(Object obj) {
        u23 u23Var;
        int i = this.f17431a;
        Object obj2 = null;
        c33 c33Var = this.f17432b;
        switch (i) {
            case 0:
                C2751rm c2751rm = (C2751rm) obj;
                c2751rm.getClass();
                C2869ud c2869ud = c33Var.f1995b;
                ListIterator listIterator = c2869ud.listIterator(c2869ud.mo213a());
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (((u23) objPrevious).isEnabled()) {
                        obj2 = objPrevious;
                        u23Var = (u23) obj2;
                        if (c33Var.f1996c != null) {
                            c33Var.m1810b();
                        }
                        c33Var.f1996c = u23Var;
                        if (u23Var != null) {
                            u23Var.handleOnBackStarted(c2751rm);
                        }
                        break;
                    }
                }
                u23Var = (u23) obj2;
                if (c33Var.f1996c != null) {
                    c33Var.m1810b();
                }
                c33Var.f1996c = u23Var;
                if (u23Var != null) {
                    u23Var.handleOnBackStarted(c2751rm);
                }
                break;
            default:
                C2751rm c2751rm2 = (C2751rm) obj;
                c2751rm2.getClass();
                u23 u23Var2 = c33Var.f1996c;
                if (u23Var2 == null) {
                    C2869ud c2869ud2 = c33Var.f1995b;
                    ListIterator listIterator2 = c2869ud2.listIterator(c2869ud2.mo213a());
                    while (listIterator2.hasPrevious()) {
                        Object objPrevious2 = listIterator2.previous();
                        if (((u23) objPrevious2).isEnabled()) {
                            obj2 = objPrevious2;
                            u23Var2 = (u23) obj2;
                        }
                    }
                    u23Var2 = (u23) obj2;
                }
                if (u23Var2 != null) {
                    u23Var2.handleOnBackProgressed(c2751rm2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
