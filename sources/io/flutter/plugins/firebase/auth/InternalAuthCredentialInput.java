package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalAuthCredentialInput {
    public static final Companion Companion = new Companion(null);
    private final String accessToken;
    private final String providerId;
    private final String signInMethod;
    private final String token;

    public InternalAuthCredentialInput(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.providerId = str;
        this.signInMethod = str2;
        this.token = str3;
        this.accessToken = str4;
    }

    public static /* synthetic */ InternalAuthCredentialInput copy$default(InternalAuthCredentialInput internalAuthCredentialInput, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalAuthCredentialInput.providerId;
        }
        if ((i & 2) != 0) {
            str2 = internalAuthCredentialInput.signInMethod;
        }
        if ((i & 4) != 0) {
            str3 = internalAuthCredentialInput.token;
        }
        if ((i & 8) != 0) {
            str4 = internalAuthCredentialInput.accessToken;
        }
        return internalAuthCredentialInput.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.providerId;
    }

    public final String component2() {
        return this.signInMethod;
    }

    public final String component3() {
        return this.token;
    }

    public final String component4() {
        return this.accessToken;
    }

    public final InternalAuthCredentialInput copy(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        return new InternalAuthCredentialInput(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalAuthCredentialInput.class)) {
            if (this == obj) {
                return true;
            }
            InternalAuthCredentialInput internalAuthCredentialInput = (InternalAuthCredentialInput) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.providerId, internalAuthCredentialInput.providerId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.signInMethod, internalAuthCredentialInput.signInMethod) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.token, internalAuthCredentialInput.token) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.accessToken, internalAuthCredentialInput.accessToken)) {
                return true;
            }
        }
        return false;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getSignInMethod() {
        return this.signInMethod;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = InternalAuthCredentialInput.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.providerId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.signInMethod)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.token)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.accessToken);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.providerId, this.signInMethod, this.token, this.accessToken);
    }

    public String toString() {
        String str = this.providerId;
        String str2 = this.signInMethod;
        return ba0.m1380s(vc4.m10666s("InternalAuthCredentialInput(providerId=", str, ", signInMethod=", str2, ", token="), this.token, ", accessToken=", this.accessToken, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalAuthCredentialInput fromList(List<? extends Object> list) {
            String str = (String) ba0.m1368g(0, list);
            Object obj = list.get(1);
            obj.getClass();
            return new InternalAuthCredentialInput(str, (String) obj, (String) list.get(2), (String) list.get(3));
        }

        private Companion() {
        }
    }

    public /* synthetic */ InternalAuthCredentialInput(String str, String str2, String str3, String str4, int i, si0 si0Var) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
