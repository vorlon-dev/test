package androidx.media3.common.audio;

import android.util.Pair;
import androidx.media3.common.C0104C;
import androidx.media3.common.audio.DefaultGainProvider;
import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.Map;
import p000.C1504h1;
import p000.C2486lt;
import p000.ff0;
import p000.fl4;
import p000.ih2;
import p000.jd1;
import p000.sk3;
import p000.we0;
import p000.x91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultGainProvider implements GainProcessor.GainProvider {
    private static final float GAIN_UNSET = -3.4028235E38f;
    private final float defaultGain;
    private final fl4 gainMap;
    public static final FadeProvider FADE_IN_LINEAR = new ff0(7);
    public static final FadeProvider FADE_OUT_LINEAR = new ff0(8);
    public static final FadeProvider FADE_IN_EQUAL_POWER = new ff0(9);
    public static final FadeProvider FADE_OUT_EQUAL_POWER = new ff0(10);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Builder {
        private final float defaultGain;
        private final fl4 gainMap;

        public Builder(float f) {
            fl4 fl4Var = new fl4();
            this.gainMap = fl4Var;
            this.defaultGain = f;
            fl4Var.m3671c(sk3.f15504c, new C2486lt(5));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$addFadeAt$1(long j, FadeProvider fadeProvider, long j2, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(fadeProvider.getGainFactorAt(((Long) pair.first).longValue() - Util.durationUsToSampleCount(j, iIntValue), Util.durationUsToSampleCount(j2, iIntValue)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$new$0(Pair pair) {
            return Float.valueOf(-3.4028235E38f);
        }

        public Builder addFadeAt(final long j, final long j2, final FadeProvider fadeProvider) {
            jd1.m6441n(j >= 0);
            jd1.m6441n(j2 > 1);
            this.gainMap.m3671c(new sk3(new we0(Long.valueOf(j), 2), new we0(Long.valueOf(j + j2), 2)), new x91() { // from class: wi0
                @Override // p000.x91
                public final Object apply(Object obj) {
                    return DefaultGainProvider.Builder.lambda$addFadeAt$1(j, fadeProvider, j2, (Pair) obj);
                }
            });
            return this;
        }

        public DefaultGainProvider build() {
            return new DefaultGainProvider(this.gainMap, this.defaultGain);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface FadeProvider {
        float getGainFactorAt(long j, long j2);
    }

    private DefaultGainProvider(fl4 fl4Var, float f) {
        fl4 fl4Var2 = new fl4();
        this.gainMap = fl4Var2;
        ih2 ih2Var = (ih2) fl4Var.m3669a();
        new C1504h1(ih2Var, 1);
        Iterator itM4942b = ih2Var.m4942b();
        while (itM4942b.hasNext()) {
            Map.Entry entry = (Map.Entry) itM4942b.next();
            fl4Var2.m3671c((sk3) entry.getKey(), entry.getValue());
        }
        this.defaultGain = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$0(long j, long j2) {
        return j / j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$1(long j, long j2) {
        return (j2 - j) / j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$2(long j, long j2) {
        return (float) Math.sin((j * 1.5707963267948966d) / j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$3(long j, long j2) {
        return (float) Math.cos((j * 1.5707963267948966d) / j2);
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public float getGainFactorAtSamplePosition(long j, int i) {
        jd1.m6454z(i > 0);
        jd1.m6441n(j >= 0);
        Map.Entry entryM3670b = this.gainMap.m3670b(Long.valueOf(Util.sampleCountToDurationUs(j, i)));
        x91 x91Var = (x91) (entryM3670b == null ? null : entryM3670b.getValue());
        x91Var.getClass();
        float fFloatValue = ((Float) x91Var.apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.defaultGain : fFloatValue;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public long isUnityUntil(long j, int i) {
        jd1.m6454z(i > 0);
        jd1.m6441n(j >= 0);
        Map.Entry entryM3670b = this.gainMap.m3670b(Long.valueOf(Util.sampleCountToDurationUs(j, i)));
        entryM3670b.getClass();
        float fFloatValue = ((Float) ((x91) entryM3670b.getValue()).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j + 1;
        }
        if (this.defaultGain != 1.0f || fFloatValue != -3.4028235E38f) {
            return C0104C.TIME_UNSET;
        }
        if (((sk3) entryM3670b.getKey()).f15506b == we0.f18257c) {
            return Long.MIN_VALUE;
        }
        we0 we0Var = ((sk3) entryM3670b.getKey()).f15506b;
        switch (we0Var.f18260b) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return Util.durationUsToSampleCount(((Long) we0Var.f18259a).longValue(), i);
        }
    }
}
