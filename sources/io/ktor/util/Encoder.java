package io.ktor.util;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import p000.a34;
import p000.fa0;
import p000.jr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Encoder {
    ByteReadChannel decode(ByteReadChannel byteReadChannel, fa0 fa0Var);

    ByteReadChannel encode(ByteReadChannel byteReadChannel, fa0 fa0Var);

    ByteWriteChannel encode(ByteWriteChannel byteWriteChannel, fa0 fa0Var);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static /* synthetic */ ByteReadChannel decode$default(Encoder encoder, ByteReadChannel byteReadChannel, fa0 fa0Var, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: decode");
                return null;
            }
            if ((i & 2) != 0) {
                fa0Var = jr0.f8629a;
            }
            return encoder.decode(byteReadChannel, fa0Var);
        }

        public static /* synthetic */ ByteReadChannel encode$default(Encoder encoder, ByteReadChannel byteReadChannel, fa0 fa0Var, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: encode");
                return null;
            }
            if ((i & 2) != 0) {
                fa0Var = jr0.f8629a;
            }
            return encoder.encode(byteReadChannel, fa0Var);
        }

        public static /* synthetic */ ByteWriteChannel encode$default(Encoder encoder, ByteWriteChannel byteWriteChannel, fa0 fa0Var, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: encode");
                return null;
            }
            if ((i & 2) != 0) {
                fa0Var = jr0.f8629a;
            }
            return encoder.encode(byteWriteChannel, fa0Var);
        }
    }
}
