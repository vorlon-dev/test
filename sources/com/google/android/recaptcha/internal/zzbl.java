package com.google.android.recaptcha.internal;

import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbl {
    public static final zzbl zza = new zzbl(9999);
    public static final zzbl zzb = new zzbl(1004);
    public static final zzbl zzc = new zzbl(AnalyticsListener.EVENT_UPSTREAM_DISCARDED);
    public static final zzbl zzd = new zzbl(AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE);
    public static final zzbl zze = new zzbl(AnalyticsListener.EVENT_AUDIO_ENABLED);
    public static final zzbl zzf = new zzbl(AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED);
    public static final zzbl zzg = new zzbl(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED);
    public static final zzbl zzh = new zzbl(AnalyticsListener.EVENT_AUDIO_POSITION_ADVANCING);
    private final int zzi;

    private zzbl(int i) {
        this.zzi = i;
    }

    public final int zza() {
        return this.zzi;
    }
}
