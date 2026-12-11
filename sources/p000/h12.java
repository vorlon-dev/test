package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class h12 extends c22 implements f40 {

    /* JADX INFO: renamed from: c */
    public final boolean f6283c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h12(f12 f12Var) {
        super(true);
        boolean z = true;
        m1799w(f12Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c22.f1978b;
        InterfaceC2721qy interfaceC2721qy = (InterfaceC2721qy) atomicReferenceFieldUpdater.get(this);
        C2769ry c2769ry = interfaceC2721qy instanceof C2769ry ? (C2769ry) interfaceC2721qy : null;
        if (c2769ry == null) {
            z = false;
            break;
        }
        c22 c22VarM9923h = c2769ry.m9923h();
        while (!c22VarM9923h.mo1794r()) {
            InterfaceC2721qy interfaceC2721qy2 = (InterfaceC2721qy) atomicReferenceFieldUpdater.get(c22VarM9923h);
            C2769ry c2769ry2 = interfaceC2721qy2 instanceof C2769ry ? (C2769ry) interfaceC2721qy2 : null;
            if (c2769ry2 == null) {
                z = false;
                break;
            }
            c22VarM9923h = c2769ry2.m9923h();
        }
        this.f6283c = z;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m4397O() {
        return m1801z(Unit.INSTANCE);
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: r */
    public final boolean mo1794r() {
        return this.f6283c;
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: s */
    public final boolean mo1795s() {
        return true;
    }
}
