package io.flutter.plugins.firebase.auth;

import java.util.List;
import java.util.Map;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalSignInProvider {
    public static final Companion Companion = new Companion(null);
    private final Map<String, String> customParameters;
    private final String providerId;
    private final List<String> scopes;

    public /* synthetic */ InternalSignInProvider(String str, List list, Map map, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InternalSignInProvider copy$default(InternalSignInProvider internalSignInProvider, String str, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalSignInProvider.providerId;
        }
        if ((i & 2) != 0) {
            list = internalSignInProvider.scopes;
        }
        if ((i & 4) != 0) {
            map = internalSignInProvider.customParameters;
        }
        return internalSignInProvider.copy(str, list, map);
    }

    public final String component1() {
        return this.providerId;
    }

    public final List<String> component2() {
        return this.scopes;
    }

    public final Map<String, String> component3() {
        return this.customParameters;
    }

    public final InternalSignInProvider copy(String str, List<String> list, Map<String, String> map) {
        str.getClass();
        return new InternalSignInProvider(str, list, map);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalSignInProvider.class)) {
            if (this == obj) {
                return true;
            }
            InternalSignInProvider internalSignInProvider = (InternalSignInProvider) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.providerId, internalSignInProvider.providerId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.scopes, internalSignInProvider.scopes) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.customParameters, internalSignInProvider.customParameters)) {
                return true;
            }
        }
        return false;
    }

    public final Map<String, String> getCustomParameters() {
        return this.customParameters;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }

    public int hashCode() {
        int iHashCode = InternalSignInProvider.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.providerId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.scopes)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.customParameters);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.providerId, this.scopes, this.customParameters);
    }

    public String toString() {
        return "InternalSignInProvider(providerId=" + this.providerId + ", scopes=" + this.scopes + ", customParameters=" + this.customParameters + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalSignInProvider fromList(List<? extends Object> list) {
            return new InternalSignInProvider((String) ba0.m1368g(0, list), (List) list.get(1), (Map) list.get(2));
        }

        private Companion() {
        }
    }

    public InternalSignInProvider(String str, List<String> list, Map<String, String> map) {
        str.getClass();
        this.providerId = str;
        this.scopes = list;
        this.customParameters = map;
    }
}
