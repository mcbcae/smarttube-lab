package com.liskovsoft.smartyoutubetv2.common.lyrics;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class LyricsPolicyTest {
    @Test
    public void fetchesOnlyWhenEnabledAndCaptionsAreAbsent() {
        assertFalse(LyricsPolicy.shouldFetch(false, false));
        assertFalse(LyricsPolicy.shouldFetch(true, true)); // manual or ASR
        assertTrue(LyricsPolicy.shouldFetch(true, false));
    }

    @Test
    public void acceptsOnlyTheCurrentVideoResult() {
        assertTrue(LyricsPolicy.acceptsResult(true, "current", "current"));
        assertFalse(LyricsPolicy.acceptsResult(true, "previous", "current"));
        assertFalse(LyricsPolicy.acceptsResult(false, "current", "current"));
    }
}
