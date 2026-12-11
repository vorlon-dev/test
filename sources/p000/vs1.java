package p000;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vs1 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rs1 f17845a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ju4 f17846b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs1(rs1 rs1Var, ju4 ju4Var) {
        super(0);
        this.f17845a = rs1Var;
        this.f17846b = ju4Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        ju4 ju4Var;
        AtomicReference atomicReference = this.f17845a.f14986i;
        do {
            ju4Var = this.f17846b;
            if (atomicReference.compareAndSet(ju4Var, null)) {
                break;
            }
        } while (atomicReference.get() == ju4Var);
        return Unit.INSTANCE;
    }
}
