package p000;

import android.os.Bundle;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.Label;
import androidx.media3.common.MediaItem;
import androidx.media3.common.StreamKey;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.MediaExtractorCompatInternal;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.BundledExtractorsAdapter;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.mp4.Track;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: lt */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2486lt implements x91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10162a;

    public /* synthetic */ C2486lt(int i) {
        this.f10162a = i;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    @Override // p000.x91
    public final Object apply(Object obj) {
        StringBuilder sb;
        char cCharAt;
        boolean z = true;
        switch (this.f10162a) {
            case 0:
                return BundledExtractorsAdapter.lambda$init$0((Extractor) obj);
            case 1:
                return ((Cue) obj).toSerializableBundle();
            case 2:
                return CueGroup.lambda$static$0((Cue) obj);
            case 3:
                return Cue.fromBundle((Bundle) obj);
            case 4:
                return ((Cue) obj).toBinderBasedBundle();
            case 5:
                return DefaultGainProvider.Builder.lambda$new$0((Pair) obj);
            case 6:
                return ((TrackGroupArray) obj).toBundle();
            case 7:
                return ((DefaultTrackSelector.SelectionOverride) obj).toBundle();
            case 8:
                return TrackGroupArray.fromBundle((Bundle) obj);
            case 9:
                return DefaultTrackSelector.SelectionOverride.fromBundle((Bundle) obj);
            case 10:
                return new DefaultAnalyticsCollector((Clock) obj);
            case 11:
                return ((Label) obj).toBundle();
            case 12:
                return Label.fromBundle((Bundle) obj);
            case 13:
                return Format.lambda$toLogString$0((Label) obj);
            case 14:
                return MediaExtractorCompatInternal.lambda$selectExtractor$0((Extractor) obj);
            case 15:
                return ((StreamKey) obj).toBundle();
            case 16:
                return ((MediaItem.SubtitleConfiguration) obj).toBundle();
            case 17:
                return StreamKey.fromBundle((Bundle) obj);
            case 18:
                return MediaItem.SubtitleConfiguration.fromBundle((Bundle) obj);
            case 19:
                String str = (String) obj;
                C2768rx c2768rx = qi2.f14169g;
                c2768rx.getClass();
                for (int length = str.length() - 1; length >= 0; length--) {
                    if (!c2768rx.mo1288c(str.charAt(length))) {
                        z = false;
                        if (!z && !str.isEmpty()) {
                            return str;
                        }
                        sb = new StringBuilder(str.length() + 16);
                        sb.append('\"');
                        for (int i = 0; i < str.length(); i++) {
                            cCharAt = str.charAt(i);
                            if (cCharAt != '\r' || cCharAt == '\\' || cCharAt == '\"') {
                                sb.append('\\');
                            }
                            sb.append(cCharAt);
                        }
                        sb.append('\"');
                        return sb.toString();
                    }
                }
                if (!z) {
                }
                sb = new StringBuilder(str.length() + 16);
                sb.append('\"');
                while (i < str.length()) {
                    cCharAt = str.charAt(i);
                    if (cCharAt != '\r') {
                        sb.append('\\');
                    } else {
                        sb.append('\\');
                    }
                    sb.append(cCharAt);
                }
                sb.append('\"');
                return sb.toString();
            case 20:
                Collection collection = (Collection) obj;
                int i2 = vr1.f17837d;
                if (collection instanceof vr1) {
                    return (vr1) collection;
                }
                boolean z2 = collection instanceof vr1;
                int size = z2 ? ((ur1) ((an3) ((vr1) collection)).mo426h()).size() : 11;
                tr1 tr1Var = new tr1();
                tr1Var.f16461b = false;
                l13 l13Var = new l13();
                l13Var.m7039d(size);
                tr1Var.f16460a = l13Var;
                if (z2) {
                    vr1 vr1Var = (vr1) collection;
                    l13 l13Var2 = vr1Var instanceof an3 ? ((an3) vr1Var).f443e : null;
                    if (l13Var2 != null) {
                        l13Var.m7036a(Math.max(l13Var.f9608c, l13Var2.f9608c));
                        i = l13Var2.f9608c == 0 ? -1 : 0;
                        while (i >= 0) {
                            jd1.m6446r(i, l13Var2.f9608c);
                            Object obj2 = l13Var2.f9606a[i];
                            jd1.m6446r(i, l13Var2.f9608c);
                            tr1Var.m10121c(l13Var2.f9607b[i], obj2);
                            i++;
                            if (i >= l13Var2.f9608c) {
                                i = -1;
                            }
                        }
                    } else {
                        xr1 xr1VarM10713i = vr1Var.m10713i();
                        l13 l13Var3 = tr1Var.f16460a;
                        l13Var3.m7036a(Math.max(l13Var3.f9608c, xr1VarM10713i.size()));
                        for (k13 k13Var : vr1Var.m10713i()) {
                            tr1Var.m10121c(k13Var.m6652a(), k13Var.f8848a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        tr1Var.mo1211a(it.next());
                    }
                }
                Objects.requireNonNull(tr1Var.f16460a);
                if (tr1Var.f16460a.f9608c == 0) {
                    return an3.f442w;
                }
                tr1Var.f16461b = true;
                return new an3(tr1Var.f16460a);
            case 21:
                return Mp4Extractor.lambda$processMoovAtom$2((Track) obj);
            case 22:
                return Timeline.Window.fromBundle((Bundle) obj);
            case 23:
                return Timeline.Period.fromBundle((Bundle) obj);
            case 24:
                return Format.fromBundle((Bundle) obj);
            case 25:
                return TrackGroupArray.lambda$getTrackTypes$0((TrackGroup) obj);
            case 26:
                return ((TrackGroup) obj).toBundle();
            case 27:
                return TrackGroup.fromBundle((Bundle) obj);
            case 28:
                return ((TrackSelectionOverride) obj).toBundle();
            default:
                return TrackSelectionOverride.fromBundle((Bundle) obj);
        }
    }
}
