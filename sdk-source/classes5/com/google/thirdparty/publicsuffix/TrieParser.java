package com.google.thirdparty.publicsuffix;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Queues;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Deque;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible
final class TrieParser {
    public static final Joiner a = Joiner.on(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);

    public static int a(Deque<CharSequence> deque, CharSequence charSequence, int i, ImmutableMap.Builder<String, PublicSuffixType> builder) {
        int length = charSequence.length();
        char cCharAt = 0;
        int i2 = i;
        while (i2 < length && (cCharAt = charSequence.charAt(i2)) != '&' && cCharAt != '?' && cCharAt != '!' && cCharAt != ':' && cCharAt != ',') {
            i2++;
        }
        deque.push(d(charSequence.subSequence(i, i2)));
        if (cCharAt == '!' || cCharAt == '?' || cCharAt == ':' || cCharAt == ',') {
            String strJoin = a.join(deque);
            if (strJoin.length() > 0) {
                builder.put(strJoin, PublicSuffixType.e(cCharAt));
            }
        }
        int iA = i2 + 1;
        if (cCharAt != '?' && cCharAt != ',') {
            while (iA < length) {
                iA += a(deque, charSequence, iA, builder);
                if (charSequence.charAt(iA) == '?' || charSequence.charAt(iA) == ',') {
                    iA++;
                    break;
                }
            }
        }
        deque.pop();
        return iA - i;
    }

    @VisibleForTesting
    public static ImmutableMap<String, PublicSuffixType> b(String str) {
        ImmutableMap.Builder builder = ImmutableMap.builder();
        int length = str.length();
        int iA = 0;
        while (iA < length) {
            iA += a(Queues.newArrayDeque(), str, iA, builder);
        }
        return builder.buildOrThrow();
    }

    public static ImmutableMap<String, PublicSuffixType> c(CharSequence... charSequenceArr) {
        return b(a.join(charSequenceArr));
    }

    public static CharSequence d(CharSequence charSequence) {
        return new StringBuilder(charSequence).reverse();
    }
}
