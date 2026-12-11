package io.flutter.plugins.firebase.auth;

import java.util.List;
import java.util.Map;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalIdTokenResult {
    public static final Companion Companion = new Companion(null);
    private final Long authTimestamp;
    private final Map<String, Object> claims;
    private final Long expirationTimestamp;
    private final Long issuedAtTimestamp;
    private final String signInProvider;
    private final String signInSecondFactor;
    private final String token;

    public /* synthetic */ InternalIdTokenResult(String str, Long l, Long l2, Long l3, String str2, Map map, String str3, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, (i & 8) != 0 ? null : l3, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InternalIdTokenResult copy$default(InternalIdTokenResult internalIdTokenResult, String str, Long l, Long l2, Long l3, String str2, Map map, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalIdTokenResult.token;
        }
        if ((i & 2) != 0) {
            l = internalIdTokenResult.expirationTimestamp;
        }
        if ((i & 4) != 0) {
            l2 = internalIdTokenResult.authTimestamp;
        }
        if ((i & 8) != 0) {
            l3 = internalIdTokenResult.issuedAtTimestamp;
        }
        if ((i & 16) != 0) {
            str2 = internalIdTokenResult.signInProvider;
        }
        if ((i & 32) != 0) {
            map = internalIdTokenResult.claims;
        }
        if ((i & 64) != 0) {
            str3 = internalIdTokenResult.signInSecondFactor;
        }
        Map map2 = map;
        String str4 = str3;
        String str5 = str2;
        Long l4 = l2;
        return internalIdTokenResult.copy(str, l, l4, l3, str5, map2, str4);
    }

    public final String component1() {
        return this.token;
    }

    public final Long component2() {
        return this.expirationTimestamp;
    }

    public final Long component3() {
        return this.authTimestamp;
    }

    public final Long component4() {
        return this.issuedAtTimestamp;
    }

    public final String component5() {
        return this.signInProvider;
    }

    public final Map<String, Object> component6() {
        return this.claims;
    }

    public final String component7() {
        return this.signInSecondFactor;
    }

    public final InternalIdTokenResult copy(String str, Long l, Long l2, Long l3, String str2, Map<String, ? extends Object> map, String str3) {
        return new InternalIdTokenResult(str, l, l2, l3, str2, map, str3);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalIdTokenResult.class)) {
            if (this == obj) {
                return true;
            }
            InternalIdTokenResult internalIdTokenResult = (InternalIdTokenResult) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.token, internalIdTokenResult.token) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.expirationTimestamp, internalIdTokenResult.expirationTimestamp) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.authTimestamp, internalIdTokenResult.authTimestamp) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.issuedAtTimestamp, internalIdTokenResult.issuedAtTimestamp) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.signInProvider, internalIdTokenResult.signInProvider) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.claims, internalIdTokenResult.claims) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.signInSecondFactor, internalIdTokenResult.signInSecondFactor)) {
                return true;
            }
        }
        return false;
    }

    public final Long getAuthTimestamp() {
        return this.authTimestamp;
    }

    public final Map<String, Object> getClaims() {
        return this.claims;
    }

    public final Long getExpirationTimestamp() {
        return this.expirationTimestamp;
    }

    public final Long getIssuedAtTimestamp() {
        return this.issuedAtTimestamp;
    }

    public final String getSignInProvider() {
        return this.signInProvider;
    }

    public final String getSignInSecondFactor() {
        return this.signInSecondFactor;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = InternalIdTokenResult.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.token)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.expirationTimestamp)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.authTimestamp)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.issuedAtTimestamp)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.signInProvider)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.claims)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.signInSecondFactor);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.token, this.expirationTimestamp, this.authTimestamp, this.issuedAtTimestamp, this.signInProvider, this.claims, this.signInSecondFactor);
    }

    public String toString() {
        String str = this.token;
        Long l = this.expirationTimestamp;
        Long l2 = this.authTimestamp;
        Long l3 = this.issuedAtTimestamp;
        String str2 = this.signInProvider;
        Map<String, Object> map = this.claims;
        String str3 = this.signInSecondFactor;
        StringBuilder sb = new StringBuilder("InternalIdTokenResult(token=");
        sb.append(str);
        sb.append(", expirationTimestamp=");
        sb.append(l);
        sb.append(", authTimestamp=");
        sb.append(l2);
        sb.append(", issuedAtTimestamp=");
        sb.append(l3);
        sb.append(", signInProvider=");
        sb.append(str2);
        sb.append(", claims=");
        sb.append(map);
        sb.append(", signInSecondFactor=");
        return vc4.m10665r(sb, str3, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalIdTokenResult fromList(List<? extends Object> list) {
            list.getClass();
            return new InternalIdTokenResult((String) list.get(0), (Long) list.get(1), (Long) list.get(2), (Long) list.get(3), (String) list.get(4), (Map) list.get(5), (String) list.get(6));
        }

        private Companion() {
        }
    }

    public InternalIdTokenResult(String str, Long l, Long l2, Long l3, String str2, Map<String, ? extends Object> map, String str3) {
        this.token = str;
        this.expirationTimestamp = l;
        this.authTimestamp = l2;
        this.issuedAtTimestamp = l3;
        this.signInProvider = str2;
        this.claims = map;
        this.signInSecondFactor = str3;
    }

    public InternalIdTokenResult() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
