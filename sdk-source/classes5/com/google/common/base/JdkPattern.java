package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class JdkPattern extends CommonPattern implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern pattern;

    public static final class JdkMatcher extends CommonMatcher {
        public final Matcher a;

        public JdkMatcher(Matcher matcher) {
            this.a = (Matcher) Preconditions.checkNotNull(matcher);
        }

        @Override // com.google.common.base.CommonMatcher
        public int a() {
            return this.a.end();
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean b() {
            return this.a.find();
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean c(int i) {
            return this.a.find(i);
        }

        @Override // com.google.common.base.CommonMatcher
        public boolean d() {
            return this.a.matches();
        }

        @Override // com.google.common.base.CommonMatcher
        public int e() {
            return this.a.start();
        }
    }

    public JdkPattern(Pattern pattern) {
        this.pattern = (Pattern) Preconditions.checkNotNull(pattern);
    }

    @Override // com.google.common.base.CommonPattern
    public int d() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.CommonPattern
    public CommonMatcher e(CharSequence charSequence) {
        return new JdkMatcher(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.CommonPattern
    public String g() {
        return this.pattern.pattern();
    }

    public String toString() {
        return this.pattern.toString();
    }
}
