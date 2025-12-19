package cn.nanosecond.learninglangchain.util

import kotlin.time.Clock
import kotlin.time.ExperimentalTime

object TimeUtil {
    @OptIn(ExperimentalTime::class)
    fun nowMills() = Clock.System.now().toEpochMilliseconds()
}