package com.loolc.shower_app;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CodeRequestTest {
    @Test public void onlyManualRefreshForcesRenewingExistingCode() {
        assertFalse(MainActivity.CodeRequest.RESTORE.renewsCode(true, true));
        assertFalse(MainActivity.CodeRequest.READ.renewsCode(true, true));
        assertFalse(MainActivity.CodeRequest.SIGN_IN.renewsCode(true, true));

        assertTrue(MainActivity.CodeRequest.REFRESH.renewsCode(true, false));
        assertTrue(MainActivity.CodeRequest.REFRESH.renewsCode(false, true));
        assertFalse(MainActivity.CodeRequest.REFRESH.renewsCode(false, false));
    }

    @Test public void noSeparateConfirmationReauthorizeRequestExists() {
        assertEquals(4, MainActivity.CodeRequest.values().length);
    }
}
