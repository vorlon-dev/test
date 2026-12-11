package p000;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nm5 extends l15 implements qm5 {
    @Override // p000.qm5
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 23);
    }

    @Override // p000.qm5
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        zk5.m12012b(parcelM7045S, bundle);
        m7046T(parcelM7045S, 9);
    }

    @Override // p000.qm5
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 24);
    }

    @Override // p000.qm5
    public final void generateEventId(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 22);
    }

    @Override // p000.qm5
    public final void getAppInstanceId(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 20);
    }

    @Override // p000.qm5
    public final void getCachedAppInstanceId(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 19);
    }

    @Override // p000.qm5
    public final void getConditionalUserProperties(String str, String str2, tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 10);
    }

    @Override // p000.qm5
    public final void getCurrentScreenClass(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 17);
    }

    @Override // p000.qm5
    public final void getCurrentScreenName(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 16);
    }

    @Override // p000.qm5
    public final void getGmpAppId(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 21);
    }

    @Override // p000.qm5
    public final void getMaxUserProperties(String str, tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 6);
    }

    @Override // p000.qm5
    public final void getSessionId(tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 46);
    }

    @Override // p000.qm5
    public final void getUserProperties(String str, String str2, boolean z, tm5 tm5Var) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        ClassLoader classLoader = zk5.f20603a;
        parcelM7045S.writeInt(z ? 1 : 0);
        zk5.m12013c(parcelM7045S, tm5Var);
        m7046T(parcelM7045S, 5);
    }

    @Override // p000.qm5
    public final void initialize(yn1 yn1Var, qn5 qn5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, yn1Var);
        zk5.m12012b(parcelM7045S, qn5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 1);
    }

    @Override // p000.qm5
    public final void initializeWithElapsedTime(yn1 yn1Var, qn5 qn5Var, long j, long j2) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, yn1Var);
        zk5.m12012b(parcelM7045S, qn5Var);
        parcelM7045S.writeLong(j);
        parcelM7045S.writeLong(j2);
        m7046T(parcelM7045S, 60);
    }

    @Override // p000.qm5
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        zk5.m12012b(parcelM7045S, bundle);
        parcelM7045S.writeInt(z ? 1 : 0);
        parcelM7045S.writeInt(1);
        parcelM7045S.writeLong(j);
        parcelM7045S.writeLong(j2);
        m7046T(parcelM7045S, 59);
    }

    @Override // p000.qm5
    public final void logHealthData(int i, String str, yn1 yn1Var, yn1 yn1Var2, yn1 yn1Var3) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeInt(5);
        parcelM7045S.writeString(str);
        zk5.m12013c(parcelM7045S, yn1Var);
        zk5.m12013c(parcelM7045S, yn1Var2);
        zk5.m12013c(parcelM7045S, yn1Var3);
        m7046T(parcelM7045S, 33);
    }

    @Override // p000.qm5
    public final void onActivityCreatedByScionActivityInfo(tn5 tn5Var, Bundle bundle, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        zk5.m12012b(parcelM7045S, bundle);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 53);
    }

    @Override // p000.qm5
    public final void onActivityDestroyedByScionActivityInfo(tn5 tn5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 54);
    }

    @Override // p000.qm5
    public final void onActivityPausedByScionActivityInfo(tn5 tn5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 55);
    }

    @Override // p000.qm5
    public final void onActivityResumedByScionActivityInfo(tn5 tn5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 56);
    }

    @Override // p000.qm5
    public final void onActivitySaveInstanceStateByScionActivityInfo(tn5 tn5Var, tm5 tm5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        zk5.m12013c(parcelM7045S, tm5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 57);
    }

    @Override // p000.qm5
    public final void onActivityStartedByScionActivityInfo(tn5 tn5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 51);
    }

    @Override // p000.qm5
    public final void onActivityStoppedByScionActivityInfo(tn5 tn5Var, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 52);
    }

    @Override // p000.qm5
    public final void registerOnMeasurementEventListener(an5 an5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, an5Var);
        m7046T(parcelM7045S, 35);
    }

    @Override // p000.qm5
    public final void resetAnalyticsData(long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 12);
    }

    @Override // p000.qm5
    public final void resetAnalyticsDataWithElapsedTime(long j, long j2) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeLong(j);
        parcelM7045S.writeLong(j2);
        m7046T(parcelM7045S, 61);
    }

    @Override // p000.qm5
    public final void retrieveAndUploadBatches(wm5 wm5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12013c(parcelM7045S, wm5Var);
        m7046T(parcelM7045S, 58);
    }

    @Override // p000.qm5
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, bundle);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 8);
    }

    @Override // p000.qm5
    public final void setConsentThirdParty(Bundle bundle, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, bundle);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 45);
    }

    @Override // p000.qm5
    public final void setCurrentScreenByScionActivityInfo(tn5 tn5Var, String str, String str2, long j) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, tn5Var);
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 50);
    }

    @Override // p000.qm5
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelM7045S = m7045S();
        ClassLoader classLoader = zk5.f20603a;
        parcelM7045S.writeInt(z ? 1 : 0);
        m7046T(parcelM7045S, 39);
    }

    @Override // p000.qm5
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, bundle);
        m7046T(parcelM7045S, 42);
    }

    @Override // p000.qm5
    public final void setMeasurementEnabled(boolean z, long j) {
        Parcel parcelM7045S = m7045S();
        ClassLoader classLoader = zk5.f20603a;
        parcelM7045S.writeInt(z ? 1 : 0);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 11);
    }

    @Override // p000.qm5
    public final void setSessionTimeoutDuration(long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 14);
    }

    @Override // p000.qm5
    public final void setUserId(String str, long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 7);
    }

    @Override // p000.qm5
    public final void setUserProperty(String str, String str2, yn1 yn1Var, boolean z, long j) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        zk5.m12013c(parcelM7045S, yn1Var);
        parcelM7045S.writeInt(z ? 1 : 0);
        parcelM7045S.writeLong(j);
        m7046T(parcelM7045S, 4);
    }
}
