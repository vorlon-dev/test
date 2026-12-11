package p000;

import io.ktor.client.engine.UtilsKt;
import io.ktor.util.StringValuesKt;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l74 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9717a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ba1 f9718b;

    public /* synthetic */ l74(ba1 ba1Var, int i) {
        this.f9717a = i;
        this.f9718b = ba1Var;
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f9717a;
        ba1 ba1Var = this.f9718b;
        String str = (String) obj;
        List list = (List) obj2;
        switch (i) {
            case 0:
                return StringValuesKt.flattenForEach$lambda$6(ba1Var, str, list);
            default:
                return UtilsKt.mergeHeaders$lambda$2(ba1Var, str, list);
        }
    }
}
