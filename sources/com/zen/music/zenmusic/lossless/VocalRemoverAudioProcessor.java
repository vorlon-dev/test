package com.zen.music.zenmusic.lossless;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import java.nio.ByteBuffer;
import p000.n32;
import p000.w95;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class VocalRemoverAudioProcessor extends BaseAudioProcessor {
    private float alpha;
    private float current;
    private int encoding;

    /* JADX INFO: renamed from: lp */
    private float f3197lp;
    private float step = 0.001f;

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat audioFormat) {
        int i;
        audioFormat.getClass();
        if (audioFormat.channelCount != 2 || ((i = audioFormat.encoding) != 2 && i != 4)) {
            AudioProcessor.AudioFormat audioFormat2 = AudioProcessor.AudioFormat.NOT_SET;
            audioFormat2.getClass();
            return audioFormat2;
        }
        this.encoding = i;
        float f = audioFormat.sampleRate;
        this.alpha = 1.0f - ((float) Math.exp((-942.4777960769379d) / ((double) f)));
        this.step = 1.0f / (f * 0.05f);
        return audioFormat;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    public void onFlush() {
        this.f3197lp = 0.0f;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(iRemaining);
        byteBufferReplaceOutputBuffer.getClass();
        float fM10940e = w95.m10940e(VocalRemovalState.INSTANCE.getAmount(), 0.0f, 1.0f);
        if (fM10940e < 0.001f && this.current < 0.001f) {
            byteBufferReplaceOutputBuffer.put(byteBuffer);
        } else if (this.encoding == 2) {
            while (byteBuffer.remaining() >= 4) {
                float f = this.current;
                float f2 = this.step;
                this.current = w95.m10940e(fM10940e - f, -f2, f2) + f;
                float f3 = byteBuffer.getShort();
                float f4 = byteBuffer.getShort();
                float f5 = (f3 + f4) * 0.5f;
                float f6 = this.f3197lp;
                float fM7625a = n32.m7625a(f5, f6, this.alpha, f6);
                this.f3197lp = fM7625a;
                float f7 = f5 - fM7625a;
                byteBufferReplaceOutputBuffer.putShort((short) w95.m10940e(f3 - (this.current * f7), -32768.0f, 32767.0f));
                byteBufferReplaceOutputBuffer.putShort((short) w95.m10940e(f4 - (this.current * f7), -32768.0f, 32767.0f));
            }
        } else {
            while (byteBuffer.remaining() >= 8) {
                float f8 = this.current;
                float f9 = this.step;
                this.current = w95.m10940e(fM10940e - f8, -f9, f9) + f8;
                float f10 = byteBuffer.getFloat();
                float f11 = byteBuffer.getFloat();
                float f12 = (f10 + f11) * 0.5f;
                float f13 = this.f3197lp;
                float fM7625a2 = n32.m7625a(f12, f13, this.alpha, f13);
                this.f3197lp = fM7625a2;
                float f14 = f12 - fM7625a2;
                byteBufferReplaceOutputBuffer.putFloat(w95.m10940e(f10 - (this.current * f14), -1.0f, 1.0f));
                byteBufferReplaceOutputBuffer.putFloat(w95.m10940e(f11 - (this.current * f14), -1.0f, 1.0f));
            }
        }
        byteBufferReplaceOutputBuffer.flip();
    }
}
