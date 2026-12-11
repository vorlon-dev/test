package com.zen.music.zenmusic.dsp.core.models;

import java.util.List;
import java.util.Map;
import p000.C0020ae;
import p000.ba0;
import p000.dx3;
import p000.ep3;
import p000.ex3;
import p000.i62;
import p000.mr0;
import p000.n32;
import p000.nz1;
import p000.q50;
import p000.r42;
import p000.si0;
import p000.tx3;
import p000.u30;
import p000.vc4;
import p000.w52;
import p000.ww3;
import p000.y64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@dx3
public final class SavedEQProfile {
    private final long addedTimestamp;
    private final List<ParametricEQBand> bands;
    private final String deviceModel;

    /* JADX INFO: renamed from: id */
    private final String f3183id;
    private final boolean isActive;
    private final boolean isCustom;
    private final String name;
    private final double preamp;
    public static final Companion Companion = new Companion(null);
    private static final w52[] $childSerializers = {null, null, null, tx3.m10190r(i62.f6985a, new ep3(2)), null, null, null, null};

    public /* synthetic */ SavedEQProfile(int i, String str, String str2, String str3, List list, double d, boolean z, boolean z2, long j, ex3 ex3Var) {
        if (3 != (i & 3)) {
            u30.m10260U(i, 3, SavedEQProfile$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f3183id = str;
        this.name = str2;
        if ((i & 4) == 0) {
            this.deviceModel = "";
        } else {
            this.deviceModel = str3;
        }
        if ((i & 8) == 0) {
            this.bands = mr0.f10746a;
        } else {
            this.bands = list;
        }
        if ((i & 16) == 0) {
            this.preamp = 0.0d;
        } else {
            this.preamp = d;
        }
        if ((i & 32) == 0) {
            this.isCustom = false;
        } else {
            this.isCustom = z;
        }
        if ((i & 64) == 0) {
            this.isActive = false;
        } else {
            this.isActive = z2;
        }
        if ((i & 128) == 0) {
            this.addedTimestamp = System.currentTimeMillis();
        } else {
            this.addedTimestamp = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ r42 _childSerializers$_anonymous_() {
        return new C0020ae(ParametricEQBand$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SavedEQProfile copy$default(SavedEQProfile savedEQProfile, String str, String str2, String str3, List list, double d, boolean z, boolean z2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = savedEQProfile.f3183id;
        }
        if ((i & 2) != 0) {
            str2 = savedEQProfile.name;
        }
        if ((i & 4) != 0) {
            str3 = savedEQProfile.deviceModel;
        }
        if ((i & 8) != 0) {
            list = savedEQProfile.bands;
        }
        if ((i & 16) != 0) {
            d = savedEQProfile.preamp;
        }
        if ((i & 32) != 0) {
            z = savedEQProfile.isCustom;
        }
        if ((i & 64) != 0) {
            z2 = savedEQProfile.isActive;
        }
        if ((i & 128) != 0) {
            j = savedEQProfile.addedTimestamp;
        }
        double d2 = d;
        String str4 = str3;
        List list2 = list;
        return savedEQProfile.copy(str, str2, str4, list2, d2, z, z2, j);
    }

    public static final /* synthetic */ void write$Self$android_dsp_core(SavedEQProfile savedEQProfile, q50 q50Var, ww3 ww3Var) {
        w52[] w52VarArr = $childSerializers;
        y64 y64Var = (y64) q50Var;
        y64Var.m11502z(ww3Var, 0, savedEQProfile.f3183id);
        y64Var.m11502z(ww3Var, 1, savedEQProfile.name);
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(savedEQProfile.deviceModel, "")) {
            y64Var.m11502z(ww3Var, 2, savedEQProfile.deviceModel);
        }
        if (y64Var.mo9037d(ww3Var) || !nz1.m7903b(savedEQProfile.bands, mr0.f10746a)) {
            y64Var.m11501y(ww3Var, 3, (r42) w52VarArr[3].getValue(), savedEQProfile.bands);
        }
        if (y64Var.mo9037d(ww3Var) || Double.compare(savedEQProfile.preamp, 0.0d) != 0) {
            y64Var.m11496t(ww3Var, 4, savedEQProfile.preamp);
        }
        if (y64Var.mo9037d(ww3Var) || savedEQProfile.isCustom) {
            y64Var.m11495s(ww3Var, 5, savedEQProfile.isCustom);
        }
        if (y64Var.mo9037d(ww3Var) || savedEQProfile.isActive) {
            y64Var.m11495s(ww3Var, 6, savedEQProfile.isActive);
        }
        if (!y64Var.mo9037d(ww3Var) && savedEQProfile.addedTimestamp == System.currentTimeMillis()) {
            return;
        }
        y64Var.m11500x(ww3Var, 7, savedEQProfile.addedTimestamp);
    }

    public final String component1() {
        return this.f3183id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.deviceModel;
    }

    public final List<ParametricEQBand> component4() {
        return this.bands;
    }

    public final double component5() {
        return this.preamp;
    }

    public final boolean component6() {
        return this.isCustom;
    }

    public final boolean component7() {
        return this.isActive;
    }

    public final long component8() {
        return this.addedTimestamp;
    }

    public final SavedEQProfile copy(String str, String str2, String str3, List<ParametricEQBand> list, double d, boolean z, boolean z2, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new SavedEQProfile(str, str2, str3, list, d, z, z2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SavedEQProfile)) {
            return false;
        }
        SavedEQProfile savedEQProfile = (SavedEQProfile) obj;
        return nz1.m7903b(this.f3183id, savedEQProfile.f3183id) && nz1.m7903b(this.name, savedEQProfile.name) && nz1.m7903b(this.deviceModel, savedEQProfile.deviceModel) && nz1.m7903b(this.bands, savedEQProfile.bands) && Double.compare(this.preamp, savedEQProfile.preamp) == 0 && this.isCustom == savedEQProfile.isCustom && this.isActive == savedEQProfile.isActive && this.addedTimestamp == savedEQProfile.addedTimestamp;
    }

    public final long getAddedTimestamp() {
        return this.addedTimestamp;
    }

    public final List<ParametricEQBand> getBands() {
        return this.bands;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getId() {
        return this.f3183id;
    }

    public final String getName() {
        return this.name;
    }

    public final ParametricEQ getParametricEQ() {
        return new ParametricEQ(this.preamp, this.bands, (Map) null, 4, (si0) null);
    }

    public final double getPreamp() {
        return this.preamp;
    }

    public int hashCode() {
        return Long.hashCode(this.addedTimestamp) + n32.m7626b(n32.m7626b((Double.hashCode(this.preamp) + n32.m7627c(this.bands, ba0.m1367f(ba0.m1367f(this.f3183id.hashCode() * 31, 31, this.name), 31, this.deviceModel), 31)) * 31, 31, this.isCustom), 31, this.isActive);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public String toString() {
        String str = this.f3183id;
        String str2 = this.name;
        String str3 = this.deviceModel;
        List<ParametricEQBand> list = this.bands;
        double d = this.preamp;
        boolean z = this.isCustom;
        boolean z2 = this.isActive;
        long j = this.addedTimestamp;
        StringBuilder sbM10666s = vc4.m10666s("SavedEQProfile(id=", str, ", name=", str2, ", deviceModel=");
        sbM10666s.append(str3);
        sbM10666s.append(", bands=");
        sbM10666s.append(list);
        sbM10666s.append(", preamp=");
        sbM10666s.append(d);
        sbM10666s.append(", isCustom=");
        sbM10666s.append(z);
        sbM10666s.append(", isActive=");
        sbM10666s.append(z2);
        sbM10666s.append(", addedTimestamp=");
        return n32.m7635k(sbM10666s, j, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final r42 serializer() {
            return SavedEQProfile$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public SavedEQProfile(String str, String str2, String str3, List<ParametricEQBand> list, double d, boolean z, boolean z2, long j) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.f3183id = str;
        this.name = str2;
        this.deviceModel = str3;
        this.bands = list;
        this.preamp = d;
        this.isCustom = z;
        this.isActive = z2;
        this.addedTimestamp = j;
    }

    public /* synthetic */ SavedEQProfile(String str, String str2, String str3, List list, double d, boolean z, boolean z2, long j, int i, si0 si0Var) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? mr0.f10746a : list, (i & 16) != 0 ? 0.0d : d, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? System.currentTimeMillis() : j);
    }
}
