/*
 * jardiff
 *
 * Copyright (c) 2026 - Brice Dutheil
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package io.github.bric3.jardiff

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.util.Optional

class LoggerTest {
    @Test
    fun `should not throw when process arguments are unavailable`() {
        assertThat(Logger.isDebuggingArguments(Optional.empty())).isFalse()
    }

    @Test
    fun `should detect jdwp agent argument`() {
        assertThat(
            Logger.isDebuggingArguments(
                Optional.of(arrayOf("java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n"))
            )
        ).isTrue()
    }

    @Test
    fun `should report not debugging without jdwp agent argument`() {
        assertThat(Logger.isDebuggingArguments(Optional.of(arrayOf("java", "-Xmx1g")))).isFalse()
    }
}
