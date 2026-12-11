package p000;

import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g74 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        i74 i74Var = (i74) obj;
        CharSequence charSequence = (CharSequence) obj2;
        oq4.m8563C(i74Var.f7032a);
        if (!i74Var.f7034c) {
            i74Var.f7032a.append(i74Var.f7033b);
        }
        i74Var.f7032a.append((Object) charSequence);
        i74Var.f7034c = false;
    }
}
