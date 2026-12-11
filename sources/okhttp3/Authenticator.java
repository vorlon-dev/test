package okhttp3;

import okhttp3.internal.authenticator.JavaNetAuthenticator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Authenticator {
    public static final Companion Companion = Companion.f11915a;

    /* JADX INFO: renamed from: k */
    public static final Authenticator f11914k = new Companion.AuthenticatorNone();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f11915a = new Companion();

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class AuthenticatorNone implements Authenticator {
            @Override // okhttp3.Authenticator
            /* JADX INFO: renamed from: c */
            public final Request mo8163c(Route route, Response response) {
                return null;
            }
        }
    }

    static {
        new JavaNetAuthenticator();
    }

    /* JADX INFO: renamed from: c */
    Request mo8163c(Route route, Response response);
}
