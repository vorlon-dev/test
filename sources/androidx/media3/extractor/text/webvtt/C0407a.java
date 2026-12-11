package androidx.media3.extractor.text.webvtt;

import java.util.Comparator;

/* JADX INFO: renamed from: androidx.media3.extractor.text.webvtt.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0407a implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f952a;

    public /* synthetic */ C0407a(int i) {
        this.f952a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f952a) {
            case 0:
                return WebvttCueParser.Element.lambda$static$0((WebvttCueParser.Element) obj, (WebvttCueParser.Element) obj2);
            default:
                return WebvttSubtitle.lambda$getCues$0((WebvttCueInfo) obj, (WebvttCueInfo) obj2);
        }
    }
}
