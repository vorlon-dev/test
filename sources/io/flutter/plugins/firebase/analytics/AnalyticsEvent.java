package io.flutter.plugins.firebase.analytics;

import java.util.List;
import java.util.Map;
import p000.ba0;
import p000.i10;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AnalyticsEvent {
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final Map<String, Object> parameters;

    public AnalyticsEvent(String str, Map<String, ? extends Object> map) {
        str.getClass();
        this.name = str;
        this.parameters = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsEvent copy$default(AnalyticsEvent analyticsEvent, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = analyticsEvent.name;
        }
        if ((i & 2) != 0) {
            map = analyticsEvent.parameters;
        }
        return analyticsEvent.copy(str, map);
    }

    public final String component1() {
        return this.name;
    }

    public final Map<String, Object> component2() {
        return this.parameters;
    }

    public final AnalyticsEvent copy(String str, Map<String, ? extends Object> map) {
        str.getClass();
        return new AnalyticsEvent(str, map);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(AnalyticsEvent.class)) {
            if (this == obj) {
                return true;
            }
            AnalyticsEvent analyticsEvent = (AnalyticsEvent) obj;
            GeneratedAndroidFirebaseAnalyticsPigeonUtils generatedAndroidFirebaseAnalyticsPigeonUtils = GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE;
            if (generatedAndroidFirebaseAnalyticsPigeonUtils.deepEquals(this.name, analyticsEvent.name) && generatedAndroidFirebaseAnalyticsPigeonUtils.deepEquals(this.parameters, analyticsEvent.parameters)) {
                return true;
            }
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Object> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        int iHashCode = AnalyticsEvent.class.hashCode() * 31;
        GeneratedAndroidFirebaseAnalyticsPigeonUtils generatedAndroidFirebaseAnalyticsPigeonUtils = GeneratedAndroidFirebaseAnalyticsPigeonUtils.INSTANCE;
        return ((iHashCode + generatedAndroidFirebaseAnalyticsPigeonUtils.deepHash(this.name)) * 31) + generatedAndroidFirebaseAnalyticsPigeonUtils.deepHash(this.parameters);
    }

    public final List<Object> toList() {
        return i10.m4763p0(this.name, this.parameters);
    }

    public String toString() {
        return "AnalyticsEvent(name=" + this.name + ", parameters=" + this.parameters + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AnalyticsEvent fromList(List<? extends Object> list) {
            return new AnalyticsEvent((String) ba0.m1368g(0, list), (Map) list.get(1));
        }

        private Companion() {
        }
    }

    public /* synthetic */ AnalyticsEvent(String str, Map map, int i, si0 si0Var) {
        this(str, (i & 2) != 0 ? null : map);
    }
}
