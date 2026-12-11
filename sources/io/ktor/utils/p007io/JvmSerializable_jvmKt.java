package io.ktor.utils.p007io;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmSerializable_jvmKt {
    @InternalAPI
    public static final <T> Object JvmSerializerReplacement(JvmSerializer<T> jvmSerializer, T t) {
        jvmSerializer.getClass();
        t.getClass();
        return new DefaultJvmSerializerReplacement(jvmSerializer, t);
    }

    @InternalAPI
    public static /* synthetic */ void JvmSerializable$annotations() {
    }
}
