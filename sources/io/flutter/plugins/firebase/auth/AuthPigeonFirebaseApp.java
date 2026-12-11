package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AuthPigeonFirebaseApp {
    public static final Companion Companion = new Companion(null);
    private final String appName;
    private final String customAuthDomain;
    private final String tenantId;

    public /* synthetic */ AuthPigeonFirebaseApp(String str, String str2, String str3, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ AuthPigeonFirebaseApp copy$default(AuthPigeonFirebaseApp authPigeonFirebaseApp, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authPigeonFirebaseApp.appName;
        }
        if ((i & 2) != 0) {
            str2 = authPigeonFirebaseApp.tenantId;
        }
        if ((i & 4) != 0) {
            str3 = authPigeonFirebaseApp.customAuthDomain;
        }
        return authPigeonFirebaseApp.copy(str, str2, str3);
    }

    public final String component1() {
        return this.appName;
    }

    public final String component2() {
        return this.tenantId;
    }

    public final String component3() {
        return this.customAuthDomain;
    }

    public final AuthPigeonFirebaseApp copy(String str, String str2, String str3) {
        str.getClass();
        return new AuthPigeonFirebaseApp(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(AuthPigeonFirebaseApp.class)) {
            if (this == obj) {
                return true;
            }
            AuthPigeonFirebaseApp authPigeonFirebaseApp = (AuthPigeonFirebaseApp) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.appName, authPigeonFirebaseApp.appName) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.tenantId, authPigeonFirebaseApp.tenantId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.customAuthDomain, authPigeonFirebaseApp.customAuthDomain)) {
                return true;
            }
        }
        return false;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getCustomAuthDomain() {
        return this.customAuthDomain;
    }

    public final String getTenantId() {
        return this.tenantId;
    }

    public int hashCode() {
        int iHashCode = AuthPigeonFirebaseApp.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.appName)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.tenantId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.customAuthDomain);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.appName, this.tenantId, this.customAuthDomain);
    }

    public String toString() {
        String str = this.appName;
        String str2 = this.tenantId;
        return vc4.m10665r(vc4.m10666s("AuthPigeonFirebaseApp(appName=", str, ", tenantId=", str2, ", customAuthDomain="), this.customAuthDomain, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AuthPigeonFirebaseApp fromList(List<? extends Object> list) {
            return new AuthPigeonFirebaseApp((String) ba0.m1368g(0, list), (String) list.get(1), (String) list.get(2));
        }

        private Companion() {
        }
    }

    public AuthPigeonFirebaseApp(String str, String str2, String str3) {
        str.getClass();
        this.appName = str;
        this.tenantId = str2;
        this.customAuthDomain = str3;
    }
}
