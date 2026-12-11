package p000;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface qm5 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(tm5 tm5Var);

    void getAppInstanceId(tm5 tm5Var);

    void getCachedAppInstanceId(tm5 tm5Var);

    void getConditionalUserProperties(String str, String str2, tm5 tm5Var);

    void getCurrentScreenClass(tm5 tm5Var);

    void getCurrentScreenName(tm5 tm5Var);

    void getGmpAppId(tm5 tm5Var);

    void getMaxUserProperties(String str, tm5 tm5Var);

    void getSessionId(tm5 tm5Var);

    void getTestFlag(tm5 tm5Var, int i);

    void getUserProperties(String str, String str2, boolean z, tm5 tm5Var);

    void initForTests(Map map);

    void initialize(yn1 yn1Var, qn5 qn5Var, long j);

    void initializeWithElapsedTime(yn1 yn1Var, qn5 qn5Var, long j, long j2);

    void isDataCollectionEnabled(tm5 tm5Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, tm5 tm5Var, long j);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2);

    void logHealthData(int i, String str, yn1 yn1Var, yn1 yn1Var2, yn1 yn1Var3);

    void onActivityCreated(yn1 yn1Var, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(tn5 tn5Var, Bundle bundle, long j);

    void onActivityDestroyed(yn1 yn1Var, long j);

    void onActivityDestroyedByScionActivityInfo(tn5 tn5Var, long j);

    void onActivityPaused(yn1 yn1Var, long j);

    void onActivityPausedByScionActivityInfo(tn5 tn5Var, long j);

    void onActivityResumed(yn1 yn1Var, long j);

    void onActivityResumedByScionActivityInfo(tn5 tn5Var, long j);

    void onActivitySaveInstanceState(yn1 yn1Var, tm5 tm5Var, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(tn5 tn5Var, tm5 tm5Var, long j);

    void onActivityStarted(yn1 yn1Var, long j);

    void onActivityStartedByScionActivityInfo(tn5 tn5Var, long j);

    void onActivityStopped(yn1 yn1Var, long j);

    void onActivityStoppedByScionActivityInfo(tn5 tn5Var, long j);

    void performAction(Bundle bundle, tm5 tm5Var, long j);

    void registerOnMeasurementEventListener(an5 an5Var);

    void resetAnalyticsData(long j);

    void resetAnalyticsDataWithElapsedTime(long j, long j2);

    void retrieveAndUploadBatches(wm5 wm5Var);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(yn1 yn1Var, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(tn5 tn5Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(an5 an5Var);

    void setInstanceIdProvider(pn5 pn5Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, yn1 yn1Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(an5 an5Var);
}
