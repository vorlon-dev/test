package io.flutter.plugins.firebase.auth;

import java.util.List;
import p000.i10;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InternalUserProfile {
    public static final Companion Companion = new Companion(null);
    private final String displayName;
    private final boolean displayNameChanged;
    private final String photoUrl;
    private final boolean photoUrlChanged;

    public /* synthetic */ InternalUserProfile(String str, String str2, boolean z, boolean z2, int i, si0 si0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, z, z2);
    }

    public static /* synthetic */ InternalUserProfile copy$default(InternalUserProfile internalUserProfile, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = internalUserProfile.displayName;
        }
        if ((i & 2) != 0) {
            str2 = internalUserProfile.photoUrl;
        }
        if ((i & 4) != 0) {
            z = internalUserProfile.displayNameChanged;
        }
        if ((i & 8) != 0) {
            z2 = internalUserProfile.photoUrlChanged;
        }
        return internalUserProfile.copy(str, str2, z, z2);
    }

    public final String component1() {
        return this.displayName;
    }

    public final String component2() {
        return this.photoUrl;
    }

    public final boolean component3() {
        return this.displayNameChanged;
    }

    public final boolean component4() {
        return this.photoUrlChanged;
    }

    public final InternalUserProfile copy(String str, String str2, boolean z, boolean z2) {
        return new InternalUserProfile(str, str2, z, z2);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InternalUserProfile.class)) {
            if (this == obj) {
                return true;
            }
            InternalUserProfile internalUserProfile = (InternalUserProfile) obj;
            GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.displayName, internalUserProfile.displayName) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(this.photoUrl, internalUserProfile.photoUrl) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.displayNameChanged), Boolean.valueOf(internalUserProfile.displayNameChanged)) && generatedAndroidFirebaseAuthPigeonUtils.deepEquals(Boolean.valueOf(this.photoUrlChanged), Boolean.valueOf(internalUserProfile.photoUrlChanged))) {
                return true;
            }
        }
        return false;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final boolean getDisplayNameChanged() {
        return this.displayNameChanged;
    }

    public final String getPhotoUrl() {
        return this.photoUrl;
    }

    public final boolean getPhotoUrlChanged() {
        return this.photoUrlChanged;
    }

    public int hashCode() {
        int iHashCode = InternalUserProfile.class.hashCode() * 31;
        GeneratedAndroidFirebaseAuthPigeonUtils generatedAndroidFirebaseAuthPigeonUtils = GeneratedAndroidFirebaseAuthPigeonUtils.INSTANCE;
        return ((((((iHashCode + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.displayName)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(this.photoUrl)) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.displayNameChanged))) * 31) + generatedAndroidFirebaseAuthPigeonUtils.deepHash(Boolean.valueOf(this.photoUrlChanged));
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.displayName, this.photoUrl, Boolean.valueOf(this.displayNameChanged), Boolean.valueOf(this.photoUrlChanged));
    }

    public String toString() {
        String str = this.displayName;
        String str2 = this.photoUrl;
        boolean z = this.displayNameChanged;
        boolean z2 = this.photoUrlChanged;
        StringBuilder sbM10666s = vc4.m10666s("InternalUserProfile(displayName=", str, ", photoUrl=", str2, ", displayNameChanged=");
        sbM10666s.append(z);
        sbM10666s.append(", photoUrlChanged=");
        sbM10666s.append(z2);
        sbM10666s.append(")");
        return sbM10666s.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InternalUserProfile fromList(List<? extends Object> list) {
            list.getClass();
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            obj.getClass();
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Object obj2 = list.get(3);
            obj2.getClass();
            return new InternalUserProfile(str, str2, zBooleanValue, ((Boolean) obj2).booleanValue());
        }

        private Companion() {
        }
    }

    public InternalUserProfile(String str, String str2, boolean z, boolean z2) {
        this.displayName = str;
        this.photoUrl = str2;
        this.displayNameChanged = z;
        this.photoUrlChanged = z2;
    }
}
