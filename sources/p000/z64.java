package p000;

import java.util.Set;
import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z64 {

    /* JADX INFO: renamed from: a */
    public static final Set f20366a = i15.m4789u(BuiltinSerializersKt.serializer(gn4.Companion).getDescriptor(), BuiltinSerializersKt.serializer(mn4.Companion).getDescriptor(), BuiltinSerializersKt.serializer(an4.Companion).getDescriptor(), BuiltinSerializersKt.serializer(sn4.Companion).getDescriptor());

    /* JADX INFO: renamed from: a */
    public static final boolean m11895a(ww3 ww3Var) {
        ww3Var.getClass();
        return ww3Var.isInline() && f20366a.contains(ww3Var);
    }
}
