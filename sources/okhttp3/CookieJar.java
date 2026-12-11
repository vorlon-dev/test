package okhttp3;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface CookieJar {
    public static final Companion Companion = Companion.f12008a;

    /* JADX INFO: renamed from: a */
    public static final CookieJar f12007a = new Companion.NoCookies();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f12008a = new Companion();

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class NoCookies implements CookieJar {
            @Override // okhttp3.CookieJar
            /* JADX INFO: renamed from: a */
            public final void mo8194a(HttpUrl httpUrl) {
                httpUrl.getClass();
            }

            @Override // okhttp3.CookieJar
            /* JADX INFO: renamed from: b */
            public final void mo8195b(HttpUrl httpUrl, List list) {
                httpUrl.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo8194a(HttpUrl httpUrl);

    /* JADX INFO: renamed from: b */
    void mo8195b(HttpUrl httpUrl, List list);
}
