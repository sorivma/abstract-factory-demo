package codec.products.vp9

import codec.products.Encoder
import codec.products.vp9.const.VP9

internal class VP9Encoder : Encoder {
    override fun encode(frame: ByteArray): ByteArray {
        val body = frame.map { ((it.toInt() + 1) and 0xFF).toByte() }.toByteArray()
        return VP9.PREFIX + body
    }
}