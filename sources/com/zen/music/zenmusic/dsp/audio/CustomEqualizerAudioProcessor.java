package com.zen.music.zenmusic.dsp.audio;

import androidx.media3.common.audio.AudioProcessor;
import com.zen.music.zenmusic.dsp.core.BiquadFilter;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQ;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQBand;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p000.c93;
import p000.j10;
import p000.mr0;
import p000.oe4;
import p000.qe4;
import p000.si0;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CustomEqualizerAudioProcessor implements AudioProcessor {
    public static final Companion Companion = new Companion(null);
    private static final ByteBuffer EMPTY_BUFFER;
    private static final String TAG = "CustomEqualizerAudioProcessor";
    private int channelCount;
    private int encoding;
    private boolean equalizerEnabled;
    private List<BiquadFilter> filters;
    private ByteBuffer inputBuffer;
    private boolean inputEnded;
    private boolean isActive;
    private ByteBuffer outputBuffer;
    private ParametricEQ pendingProfile;
    private double preampGain;
    private int sampleRate;

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        byteBufferOrder.getClass();
        EMPTY_BUFFER = byteBufferOrder;
    }

    public CustomEqualizerAudioProcessor() {
        ByteBuffer byteBuffer = EMPTY_BUFFER;
        this.inputBuffer = byteBuffer;
        this.outputBuffer = byteBuffer;
        this.filters = mr0.f10746a;
        this.preampGain = 1.0d;
    }

    private final void createFilters(List<ParametricEQBand> list) {
        if (this.sampleRate == 0) {
            oe4 oe4Var = qe4.f14116a;
            oe4Var.m8116g(TAG);
            oe4Var.mo8115f("Cannot create filters: sample rate not set", new Object[0]);
            return;
        }
        ArrayList<ParametricEQBand> arrayList = new ArrayList();
        for (Object obj : list) {
            ParametricEQBand parametricEQBand = (ParametricEQBand) obj;
            if (parametricEQBand.getEnabled() && parametricEQBand.getFrequency() < ((double) this.sampleRate) / 2.0d) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        for (ParametricEQBand parametricEQBand2 : arrayList) {
            arrayList2.add(new BiquadFilter(this.sampleRate, parametricEQBand2.getFrequency(), parametricEQBand2.getGain(), parametricEQBand2.getQ(), parametricEQBand2.getFilterType()));
        }
        this.filters = arrayList2;
        oe4 oe4Var2 = qe4.f14116a;
        oe4Var2.m8116g(TAG);
        oe4Var2.mo8113a("Created " + this.filters.size() + " biquad filters from " + list.size() + " bands (PK/LSC/HSC)", new Object[0]);
    }

    private final void processAudioBuffer16Bit(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = (byteBuffer.remaining() / 2) / this.channelCount;
        for (int i = 0; i < iRemaining; i++) {
            int i2 = this.channelCount;
            if (i2 == 1) {
                double dProcessSample = ((double) byteBuffer.getShort()) / 32768.0d;
                Iterator<BiquadFilter> it = this.filters.iterator();
                while (it.hasNext()) {
                    dProcessSample = it.next().processSample(dProcessSample);
                }
                byteBuffer2.putShort((short) w95.m10938d(dProcessSample * this.preampGain * 32768.0d, -32768.0d, 32767.0d));
            } else if (i2 != 2) {
                for (int i3 = 0; i3 < i2; i3++) {
                    byteBuffer2.putShort(byteBuffer.getShort());
                }
                Unit unit = Unit.INSTANCE;
            } else {
                double d = ((double) byteBuffer.getShort()) / 32768.0d;
                double dDoubleValue = ((double) byteBuffer.getShort()) / 32768.0d;
                Iterator<BiquadFilter> it2 = this.filters.iterator();
                while (it2.hasNext()) {
                    c93 c93VarProcessStereo = it2.next().processStereo(d, dDoubleValue);
                    double dDoubleValue2 = ((Number) c93VarProcessStereo.f2126a).doubleValue();
                    dDoubleValue = ((Number) c93VarProcessStereo.f2127b).doubleValue();
                    d = dDoubleValue2;
                }
                double d2 = this.preampGain;
                short sM10938d = (short) w95.m10938d(d * d2 * 32768.0d, -32768.0d, 32767.0d);
                short sM10938d2 = (short) w95.m10938d(dDoubleValue * d2 * 32768.0d, -32768.0d, 32767.0d);
                byteBuffer2.putShort(sM10938d);
                byteBuffer2.putShort(sM10938d2);
            }
        }
    }

    public final synchronized void applyProfile(ParametricEQ parametricEQ) {
        parametricEQ.getClass();
        if (this.sampleRate == 0) {
            oe4 oe4Var = qe4.f14116a;
            oe4Var.m8116g(TAG);
            oe4Var.mo8113a("Audio processor not configured yet. Storing profile as pending with " + parametricEQ.getBands().size() + " bands", new Object[0]);
            this.pendingProfile = parametricEQ;
            return;
        }
        this.preampGain = Math.pow(10.0d, parametricEQ.getPreamp() / 20.0d);
        createFilters(parametricEQ.getBands());
        this.equalizerEnabled = true;
        Iterator<T> it = this.filters.iterator();
        while (it.hasNext()) {
            ((BiquadFilter) it.next()).reset();
        }
        oe4 oe4Var2 = qe4.f14116a;
        oe4Var2.m8116g(TAG);
        oe4Var2.mo8113a("Applied EQ profile with " + this.filters.size() + " bands and " + parametricEQ.getPreamp() + " dB preamp", new Object[0]);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        audioFormat.getClass();
        this.sampleRate = audioFormat.sampleRate;
        this.channelCount = audioFormat.channelCount;
        this.encoding = audioFormat.encoding;
        oe4 oe4Var = qe4.f14116a;
        oe4Var.m8116g(TAG);
        oe4Var.mo8113a("Configured: sampleRate=" + this.sampleRate + ", channels=" + this.channelCount + ", encoding=" + this.encoding, new Object[0]);
        ParametricEQ parametricEQ = this.pendingProfile;
        if (parametricEQ != null) {
            this.preampGain = Math.pow(10.0d, parametricEQ.getPreamp() / 20.0d);
            createFilters(parametricEQ.getBands());
            this.equalizerEnabled = true;
            this.pendingProfile = null;
            oe4Var.m8116g(TAG);
            oe4Var.mo8113a("Applied pending profile with " + this.filters.size() + " bands and " + parametricEQ.getPreamp() + " dB preamp", new Object[0]);
        }
        if (this.encoding != 2 || this.channelCount > 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
        }
        this.isActive = true;
        return audioFormat;
    }

    public final synchronized void disable() {
        this.equalizerEnabled = false;
        this.filters = mr0.f10746a;
        this.preampGain = 1.0d;
        this.pendingProfile = null;
        oe4 oe4Var = qe4.f14116a;
        oe4Var.m8116g(TAG);
        oe4Var.mo8113a("Equalizer disabled", new Object[0]);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void flush() {
        this.outputBuffer = EMPTY_BUFFER;
        this.inputEnded = false;
        Iterator<T> it = this.filters.iterator();
        while (it.hasNext()) {
            ((BiquadFilter) it.next()).reset();
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.outputBuffer;
        this.outputBuffer = EMPTY_BUFFER;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return this.isActive;
    }

    public final boolean isEnabled() {
        return this.equalizerEnabled;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return this.inputEnded && this.outputBuffer.remaining() == 0;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueEndOfStream() {
        this.inputEnded = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.equalizerEnabled || (this.filters.isEmpty() && this.preampGain == 1.0d)) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining == 0) {
                return;
            }
            if (this.outputBuffer.capacity() < iRemaining) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iRemaining).order(ByteOrder.nativeOrder());
                byteBufferOrder.getClass();
                this.outputBuffer = byteBufferOrder;
            } else {
                this.outputBuffer.clear();
            }
            this.outputBuffer.put(byteBuffer);
            this.outputBuffer.flip();
            return;
        }
        int iRemaining2 = byteBuffer.remaining();
        if (iRemaining2 == 0) {
            return;
        }
        ByteBuffer byteBuffer2 = this.outputBuffer;
        if (byteBuffer2 == EMPTY_BUFFER || byteBuffer2 == byteBuffer) {
            ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(iRemaining2).order(ByteOrder.nativeOrder());
            byteBufferOrder2.getClass();
            this.outputBuffer = byteBufferOrder2;
        } else if (byteBuffer2.capacity() < iRemaining2) {
            ByteBuffer byteBufferOrder3 = ByteBuffer.allocateDirect(iRemaining2).order(ByteOrder.nativeOrder());
            byteBufferOrder3.getClass();
            this.outputBuffer = byteBufferOrder3;
        } else {
            this.outputBuffer.clear();
        }
        int i = this.encoding;
        ByteBuffer byteBuffer3 = this.outputBuffer;
        if (i == 2) {
            processAudioBuffer16Bit(byteBuffer, byteBuffer3);
        } else {
            byteBuffer3.put(byteBuffer);
        }
        this.outputBuffer.flip();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        flush();
        this.inputBuffer = EMPTY_BUFFER;
        this.sampleRate = 0;
        this.channelCount = 0;
        this.encoding = 0;
        this.isActive = false;
        Iterator<T> it = this.filters.iterator();
        while (it.hasNext()) {
            ((BiquadFilter) it.next()).reset();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }
}
