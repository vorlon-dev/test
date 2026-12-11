package io.flutter.plugins.firebase.auth;

import java.util.List;
import java.util.Map;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalAdditionalUserInfo {
    public static final Companion Companion = new Companion(null);
    private final String authorizationCode;
    private final boolean isNewUser;
    private final Map<String, Object> profile;
    private final String providerId;
    private final String username;

    public /* synthetic */ InternalAdditionalUserInfo(boolean z, String str, String str2, String str3, Map map, int i, si0 si0Var) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InternalAdditionalUserInfo copy$default(InternalAdditionalUserInfo internalAdditionalUserInfo, boolean z, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            z = internalAdditionalUserInfo.isNewUser;
        }
        if ((i & 2) != 0) {
            str = internalAdditionalUserInfo.providerId;
        }
        if ((i & 4) != 0) {
            str2 = internalAdditionalUserInfo.username;
        }
        if ((i & 8) != 0) {
            str3 = internalAdditionalUserInfo.authorizationCode;
        }
        if ((i & 16) != 0) {
            map = internalAdditionalUserInfo.profile;
        }
        Map map2 = map;
        String str4 = str2;
        return internalAdditionalUserInfo.copy(z, str, str4, str3, map2);
    }

    public final boolean component1() {
        return this.isNewUser;
    }

    public final String component2() {
        return this.providerId;
    }

    public final String component3() {
        return this.username;
    }

    public final String component4() {
        return this.authorizationCode;
    }

    public final Map<String, Object> component5() {
        return this.profile;
    }

    public final InternalAdditionalUserInfo copy(boolean z, String str, String str2, String str3, Map<String, ? extends Object> map) {
        return new InternalAdditionalUserInfo(z, str, str2, str3, map);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalAdditionalUserInfo.class)) {
            if (this == obj) {
                return true;
            }
            InternalAdditionalUserInfo internalAdditionalUserInfo = (InternalAdditionalUserInfo) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.isNewUser), Boolean.valueOf(internalAdditionalUserInfo.isNewUser)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.providerId, internalAdditionalUserInfo.providerId) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.username, internalAdditionalUserInfo.username) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.authorizationCode, internalAdditionalUserInfo.authorizationCode) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.profile, internalAdditionalUserInfo.profile)) {
                return true;
            }
        }
        return false;
    }

    public final String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public final Map<String, Object> getProfile() {
        return this.profile;
    }

    public final String getProviderId() {
        return this.providerId;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        int iHashCode = InternalAdditionalUserInfo.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.isNewUser))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.providerId)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.username)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.authorizationCode)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.profile);
    }

    public final boolean isNewUser() {
        return this.isNewUser;
    }

    public final List<Object> toList() {
        return i10.m4763p0(Boolean.valueOf(this.isNewUser), this.providerId, this.username, this.authorizationCode, this.profile);
    }

    public String toString() {
        boolean z = this.isNewUser;
        String str = this.providerId;
        String str2 = this.username;
        String str3 = this.authorizationCode;
        Map<String, Object> map = this.profile;
        StringBuilder sb = new StringBuilder("InternalAdditionalUserInfo(isNewUser=");
        sb.append(z);
        sb.append(", providerId=");
        sb.append(str);
        sb.append(", username=");
        ba0.m1356B(sb, str2, ", authorizationCode=", str3, ", profile=");
        sb.append(map);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalAdditionalUserInfo fromList(List<? extends Object> list) {
            return new InternalAdditionalUserInfo(((Boolean) ba0.m1368g(0, list)).booleanValue(), (String) list.get(1), (String) list.get(2), (String) list.get(3), (Map) list.get(4));
        }

        private Companion() {
        }
    }

    public InternalAdditionalUserInfo(boolean z, String str, String str2, String str3, Map<String, ? extends Object> map) {
        this.isNewUser = z;
        this.providerId = str;
        this.username = str2;
        this.authorizationCode = str3;
        this.profile = map;
    }
}
