package io.ktor.http;

import io.ktor.util.StringValues;
import p000.ba1;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Headers extends StringValues {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Headers Empty = EmptyHeaders.INSTANCE;

        private Companion() {
        }

        public final Headers build(n91 n91Var) {
            n91Var.getClass();
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
            n91Var.invoke(headersBuilder);
            return headersBuilder.build();
        }

        public final Headers getEmpty() {
            return Empty;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static boolean contains(Headers headers, String str, String str2) {
            str.getClass();
            str2.getClass();
            return StringValues.DefaultImpls.contains(headers, str, str2);
        }

        public static void forEach(Headers headers, ba1 ba1Var) {
            ba1Var.getClass();
            StringValues.DefaultImpls.forEach(headers, ba1Var);
        }

        public static String get(Headers headers, String str) {
            str.getClass();
            return StringValues.DefaultImpls.get(headers, str);
        }

        public static boolean contains(Headers headers, String str) {
            str.getClass();
            return StringValues.DefaultImpls.contains(headers, str);
        }
    }
}
