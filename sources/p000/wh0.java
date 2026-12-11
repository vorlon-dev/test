package p000;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wh0 implements ListenerSet.Event, OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18329a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18330b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f18331c;

    public /* synthetic */ wh0(int i, Object obj, boolean z) {
        this.f18329a = i;
        this.f18330b = obj;
        this.f18331c = z;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f18329a) {
            case 0:
                DefaultAnalyticsCollector.lambda$onIsLoadingChanged$35((AnalyticsListener.EventTime) this.f18330b, this.f18331c, (AnalyticsListener) obj);
                break;
            case 1:
                ((AnalyticsListener) obj).onSkipSilenceEnabledChanged((AnalyticsListener.EventTime) this.f18330b, this.f18331c);
                break;
            case 2:
                ((AnalyticsListener) obj).onIsPlayingChanged((AnalyticsListener.EventTime) this.f18330b, this.f18331c);
                break;
            default:
                ((AnalyticsListener) obj).onShuffleModeChanged((AnalyticsListener.EventTime) this.f18330b, this.f18331c);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        SharedPreferences.Editor editorEdit = oq4.m8608r((Context) this.f18330b).edit();
        editorEdit.putBoolean("proxy_retention", this.f18331c);
        editorEdit.apply();
    }
}
