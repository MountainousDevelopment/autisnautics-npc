package dev.autisnautics.npc.llm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReplyTest {
    @Test void shortRepliesAreWholeMessages() {
        assertTrue(WorkJournal.acknowledgement(" OK! "));
        assertTrue(WorkJournal.acknowledgement("thanks"));
        assertTrue(WorkJournal.cancelReply("never mind."));
        assertFalse(WorkJournal.acknowledgement("ok, gather iron"));
        assertFalse(WorkJournal.cancelReply("don't use oak"));
    }
}
