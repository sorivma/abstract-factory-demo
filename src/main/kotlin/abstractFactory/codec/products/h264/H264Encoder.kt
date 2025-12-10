package abstractFactory.codec.products.h264

import abstractFactory.codec.products.Encoder
import abstractFactory.codec.products.h264.const.H264
import kotlin.experimental.inv

internal class H264Encoder : Encoder {
    override fun encode(frame: ByteArray): ByteArray {
        val body = frame.map { it.inv() }.toByteArray()
        return H264.PREFIX + body
    }
}