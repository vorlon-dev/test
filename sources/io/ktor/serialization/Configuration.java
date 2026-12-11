package io.ktor.serialization;

import io.ktor.http.ContentType;
import kotlin.Unit;
import p000.C2440ky;
import p000.a34;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Configuration {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static /* synthetic */ void register$default(Configuration configuration, ContentType contentType, ContentConverter contentConverter, n91 n91Var, int i, Object obj) {
            if (obj != null) {
                a34.m138k("Super calls with default arguments not supported in this target, function: register");
                return;
            }
            if ((i & 4) != 0) {
                n91Var = new C2440ky(1);
            }
            configuration.register(contentType, contentConverter, n91Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit register$lambda$0(ContentConverter contentConverter) {
            contentConverter.getClass();
            return Unit.INSTANCE;
        }
    }

    <T extends ContentConverter> void register(ContentType contentType, T t, n91 n91Var);
}
