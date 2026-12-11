package io.ktor.util;

import java.security.MessageDigest;
import kotlin.coroutines.Continuation;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class DigestImpl implements Digest {
    private final MessageDigest delegate;

    private /* synthetic */ DigestImpl(MessageDigest messageDigest) {
        this.delegate = messageDigest;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DigestImpl m12235boximpl(MessageDigest messageDigest) {
        return new DigestImpl(messageDigest);
    }

    /* JADX INFO: renamed from: build-impl, reason: not valid java name */
    public static Object m12236buildimpl(MessageDigest messageDigest, Continuation<? super byte[]> continuation) {
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return bArrDigest;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static MessageDigest m12237constructorimpl(MessageDigest messageDigest) {
        messageDigest.getClass();
        return messageDigest;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m12238equalsimpl(MessageDigest messageDigest, Object obj) {
        return (obj instanceof DigestImpl) && nz1.m7903b(messageDigest, ((DigestImpl) obj).m12244unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m12239equalsimpl0(MessageDigest messageDigest, MessageDigest messageDigest2) {
        return nz1.m7903b(messageDigest, messageDigest2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m12240hashCodeimpl(MessageDigest messageDigest) {
        return messageDigest.hashCode();
    }

    /* JADX INFO: renamed from: plusAssign-impl, reason: not valid java name */
    public static void m12241plusAssignimpl(MessageDigest messageDigest, byte[] bArr) {
        bArr.getClass();
        messageDigest.update(bArr);
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static void m12242resetimpl(MessageDigest messageDigest) {
        messageDigest.reset();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m12243toStringimpl(MessageDigest messageDigest) {
        return "DigestImpl(delegate=" + messageDigest + ')';
    }

    @Override // io.ktor.util.Digest
    public Object build(Continuation<? super byte[]> continuation) {
        return m12236buildimpl(this.delegate, continuation);
    }

    public boolean equals(Object obj) {
        return m12238equalsimpl(this.delegate, obj);
    }

    public final MessageDigest getDelegate() {
        return this.delegate;
    }

    public int hashCode() {
        return m12240hashCodeimpl(this.delegate);
    }

    @Override // io.ktor.util.Digest
    public void plusAssign(byte[] bArr) {
        bArr.getClass();
        m12241plusAssignimpl(this.delegate, bArr);
    }

    @Override // io.ktor.util.Digest
    public void reset() {
        m12242resetimpl(this.delegate);
    }

    public String toString() {
        return m12243toStringimpl(this.delegate);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MessageDigest m12244unboximpl() {
        return this.delegate;
    }
}
