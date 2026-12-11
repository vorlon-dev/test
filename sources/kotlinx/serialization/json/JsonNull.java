package kotlinx.serialization.json;

import p000.dx3;
import p000.f32;
import p000.r42;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3(with = f32.class)
public final class JsonNull extends AbstractC2429d {
    public static final JsonNull INSTANCE = new JsonNull();

    @Override // kotlinx.serialization.json.AbstractC2429d
    /* JADX INFO: renamed from: a */
    public final String mo1807a() {
        return "null";
    }

    @Override // kotlinx.serialization.json.AbstractC2429d
    /* JADX INFO: renamed from: b */
    public final boolean mo1808b() {
        return false;
    }

    public final r42 serializer() {
        return f32.f4756a;
    }
}
