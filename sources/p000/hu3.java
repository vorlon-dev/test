package p000;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hu3 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6808a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ iu3 f6809b;

    public /* synthetic */ hu3(iu3 iu3Var, int i) {
        this.f6808a = i;
        this.f6809b = iu3Var;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f6808a;
        iu3 iu3Var = this.f6809b;
        C1408ez c1408ez = (C1408ez) obj;
        switch (i) {
            case 0:
                c1408ez.getClass();
                C1408ez.m3484a(c1408ez, "type", BuiltinSerializersKt.serializer(a74.f140a).getDescriptor());
                C1408ez.m3484a(c1408ez, "value", t93.m9969d("kotlinx.serialization.Sealed<" + iu3Var.f7539a.m3239f() + '>', ax3.f1185o, new ww3[0], new hu3(iu3Var, 1)));
                List list = iu3Var.f7540b;
                list.getClass();
                c1408ez.f4682b = list;
                break;
            default:
                c1408ez.getClass();
                for (Map.Entry entry : iu3Var.f7543e.entrySet()) {
                    C1408ez.m3484a(c1408ez, (String) entry.getKey(), ((r42) entry.getValue()).getDescriptor());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
