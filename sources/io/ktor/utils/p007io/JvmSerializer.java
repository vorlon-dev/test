package io.ktor.utils.p007io;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public interface JvmSerializer<T> extends Serializable {
    T jvmDeserialize(byte[] bArr);

    byte[] jvmSerialize(T t);
}
