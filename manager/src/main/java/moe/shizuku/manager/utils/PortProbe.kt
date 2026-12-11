package moe.shizuku.manager.utils

import java.net.InetSocketAddress
import java.net.Socket
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

// Returns whether something accepts connections on the local port, retrying for up to waitMs.
suspend fun isPortListening(port: Int, waitMs: Long = 0): Boolean = withContext(Dispatchers.IO) {
    fun probe() = runCatching {
        Socket().use { it.connect(InetSocketAddress("127.0.0.1", port), 1000) }
    }.isSuccess

    val deadline = System.nanoTime() + waitMs * 1_000_000
    var open = probe()
    while (!open && System.nanoTime() < deadline) {
        delay(250)
        open = probe()
    }
    open
}
