package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p000.bk5;
import p000.by5;
import p000.gu5;
import p000.lh0;
import p000.qn5;
import p000.tl5;
import p000.w95;
import p000.z55;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b */
    public static volatile AppMeasurement f2450b;

    /* JADX INFO: renamed from: a */
    public final tl5 f2451a;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;
    }

    public AppMeasurement(gu5 gu5Var) {
        this.f2451a = new z55(gu5Var);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f2450b == null) {
            synchronized (AppMeasurement.class) {
                if (f2450b == null) {
                    by5 by5Var = (by5) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (by5Var != null) {
                        f2450b = new AppMeasurement(by5Var);
                    } else {
                        f2450b = new AppMeasurement(gu5.m4324s(context, new qn5(0L, 0L, true, null, null), null, null));
                    }
                }
            }
        }
        return f2450b;
    }

    public void beginAdUnitExposure(String str) {
        this.f2451a.mo1506d(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f2451a.mo1509g(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.f2451a.mo1504b(str);
    }

    public long generateEventId() {
        return this.f2451a.zzl();
    }

    public String getAppInstanceId() {
        return this.f2451a.zzj();
    }

    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> listMo1510h = this.f2451a.mo1510h(str, str2);
        ArrayList arrayList = new ArrayList(listMo1510h == null ? 0 : listMo1510h.size());
        for (Bundle bundle : listMo1510h) {
            ConditionalUserProperty conditionalUserProperty = new ConditionalUserProperty();
            lh0.m7228k(bundle);
            conditionalUserProperty.mAppId = (String) w95.m10916K(bundle, "app_id", String.class, null);
            conditionalUserProperty.mOrigin = (String) w95.m10916K(bundle, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
            conditionalUserProperty.mName = (String) w95.m10916K(bundle, "name", String.class, null);
            conditionalUserProperty.mValue = w95.m10916K(bundle, "value", Object.class, null);
            conditionalUserProperty.mTriggerEventName = (String) w95.m10916K(bundle, "trigger_event_name", String.class, null);
            conditionalUserProperty.mTriggerTimeout = ((Long) w95.m10916K(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            conditionalUserProperty.mTimedOutEventName = (String) w95.m10916K(bundle, "timed_out_event_name", String.class, null);
            conditionalUserProperty.mTimedOutEventParams = (Bundle) w95.m10916K(bundle, "timed_out_event_params", Bundle.class, null);
            conditionalUserProperty.mTriggeredEventName = (String) w95.m10916K(bundle, "triggered_event_name", String.class, null);
            conditionalUserProperty.mTriggeredEventParams = (Bundle) w95.m10916K(bundle, "triggered_event_params", Bundle.class, null);
            conditionalUserProperty.mTimeToLive = ((Long) w95.m10916K(bundle, "time_to_live", Long.class, 0L)).longValue();
            conditionalUserProperty.mExpiredEventName = (String) w95.m10916K(bundle, "expired_event_name", String.class, null);
            conditionalUserProperty.mExpiredEventParams = (Bundle) w95.m10916K(bundle, "expired_event_params", Bundle.class, null);
            conditionalUserProperty.mActive = ((Boolean) w95.m10916K(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            conditionalUserProperty.mCreationTimestamp = ((Long) w95.m10916K(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            conditionalUserProperty.mTriggeredTimestamp = ((Long) w95.m10916K(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(conditionalUserProperty);
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.f2451a.zzi();
    }

    public String getCurrentScreenName() {
        return this.f2451a.zzh();
    }

    public String getGmpAppId() {
        return this.f2451a.zzk();
    }

    public int getMaxUserProperties(String str) {
        return this.f2451a.mo1507e(str);
    }

    public Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.f2451a.mo1508f(str, str2, z);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f2451a.mo1505c(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        lh0.m7228k(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            w95.m10910E(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        this.f2451a.mo1503a(bundle);
    }

    public AppMeasurement(by5 by5Var) {
        this.f2451a = new bk5(by5Var);
    }
}
